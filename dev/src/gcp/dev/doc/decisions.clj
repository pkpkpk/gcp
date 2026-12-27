(ns gcp.dev.doc.decisions
  "Cached GenAI Decisions API (/v1beta) helpers for Javadoc triage, translation QA,
   and Developer Knowledge chunk filtering."
  (:require
    [clojure.edn :as edn]
    [clojure.java.io :as io]
    [clojure.pprint :as pprint]
    [clojure.string :as string]
    [gcp.dev.doc.cache :as cache]
    [gcp.dev.pkg.layout :as layout]
    [gcp.genai.decisions :as decisions])
  (:import
    (java.io File PushbackReader)))

(def default-model "gemini-decision-1")
(def api-version "v1beta")
(def default-confidence-threshold 0.75)

(defn ^File review-file
  "Returns dev/state/<pkg>/doc-review.edn for quarantined low-confidence/failed items."
  [pkg-key]
  (io/file layout/state-root (name pkg-key) "doc-review.edn"))

(defn quarantine-review!
  "Upserts a review item in dev/state/<pkg>/doc-review.edn, deduplicating by
   [stage fqcn method facade]."
  [pkg-key item]
  (let [^File f (review-file pkg-key)
        item-key (fn [x] [(:stage x) (:fqcn x) (:method x) (:facade x)])
        k        (item-key item)
        existing (if (.exists f)
                   (with-open [r (PushbackReader. (io/reader f))]
                     (vec (or (edn/read r) [])))
                   [])
        deduped  (filterv #(not= k (item-key %)) existing)
        updated  (conj deduped (assoc item :recorded-at (str (java.time.Instant/now))))]
    (io/make-parents f)
    (with-open [w (io/writer f)]
      (binding [*print-namespace-maps* false]
        (pprint/pprint updated w)))
    {:file f :count (count updated)}))

(defn ask
  "Cached wrapper around gcp.genai.decisions/create (api-version v1beta).
   Note: CreateDecisionRequest carries :instructions inside each question map."
  [client {:keys [model prompt-version input questions pkg-key]
           :or   {model default-model prompt-version "v1"}}]
  (let [canonical {:op             :decisions
                   :prompt-version prompt-version
                   :model          model
                   :api-version    api-version
                   :questions      questions
                   :input          input}]
    (cache/with-cache
      canonical
      #(decisions/create client
                         {:model     model
                          :input     input
                          :questions questions}
                         {:api-version api-version})
      {:pkg-key pkg-key
       :valid?  (fn [resp]
                  (and (cache/success-response? resp)
                       (map? (:answers resp))))})))

(def triage-questions
  {:has_java_example
   {:type         "noul"
    :instructions "Does the input contain a runnable Java code snippet (not prose, SQL, AIP-160 filter grammar, JSON, or ASCII diagram)?"
    :criteria     {:trueDescription  "Contains actual Java syntax/calls such as builders, method invocations, variable assignments, or try-with-resources."
                   :falseDescription "Contains only prose, filter/query grammar, JSON/YAML examples, SQL, or no code block."}}

   :example_needs_prose
   {:type         "noul"
    :instructions "If there is a code snippet, does it require surrounding explanatory prose or caveats to understand correctly?"
    :criteria     {:trueDescription  "Snippet relies on non-obvious setup, ordering, or caveats explained in adjacent text."
                   :falseDescription "Snippet is self-explanatory or there is no code snippet."}}

   :has_java_only_caveats
   {:type         "noul"
    :instructions "Does the Javadoc describe Java-specific details (checked exceptions, try-with-resources, Builder, Optional, null returns, thread safety, AutoCloseable) that need Clojure reframing?"
    :criteria     {:trueDescription  "Contains Java-specific mechanics that could mislead a Clojure caller if copied verbatim."
                   :falseDescription "Describes only service/API concepts applicable identically across languages."}}

   :has_non_obvious_precondition
   {:type         "noul"
    :instructions "Does the Javadoc mention agent-breaking traps (required discriminator keys, mutually exclusive fields, IAM permissions, billing/quota limits, nil-on-404 vs throw, retention windows)?"
    :criteria     {:trueDescription  "Explicitly warns about a non-obvious precondition, trap, permission, or error behavior."
                   :falseDescription "Straightforward operation description with no special traps noted."}}

   :doc_quality
   {:type         "choice"
    :instructions "Rate the overall informational quality of this Javadoc for constructing a valid API call."
    :criteria     {:rich            "Clear intent, parameters, return behavior, edge cases, and examples."
                   :adequate        "Explains intent and key parameters clearly without major gaps."
                   :minimal         "Very brief description; lacks important details or parameter context."
                   :stub_or_missing "Empty, tautological, or 1-line stub repeating the method name."}}

   :execution_semantics
   {:type         "choice"
    :instructions "Classify the primary runtime execution semantics of this method."
    :criteria     {:sync_blocking     "Synchronous blocking RPC/call returning a value or nil."
                   :lazy_paged        "Returns a paged or lazily-fetched sequence/iterator."
                   :async_future      "Returns a Future/CompletableFuture/ApiFuture or starts async work."
                   :streaming_channel "Opens a bidirectional/read/write stream or channel."
                   :pure_local        "Pure in-memory/local helper with no network call."}}

   :side_effect_class
   {:type         "choice"
    :instructions "Classify the primary side-effect class of this method."
    :criteria     {:read_only        "Reads or lists data/metadata without mutating cloud state."
                   :create_or_write  "Creates resources or appends/writes data."
                   :update_or_mutate "Modifies existing resource configuration or state."
                   :destructive      "Deletes, purges, cancels, or irreversibly destroys data/resources."
                   :admin_iam        "Modifies IAM policies, permissions, ACLs, or billing/org settings."}}

   :requires_llm_rewrite
   {:type         "noul"
    :instructions "Is deterministic HTML/tag cleanup insufficient such that an LLM rewrite is needed to produce an accurate Clojure docstring?"
    :criteria     {:trueDescription  "Contains Java examples, heavy Javaisms, or complex caveats requiring LLM translation/rewriting."
                   :falseDescription "Deterministic Javadoc HTML/tag cleanup produces a clean, accurate Clojure docstring."}}})

(defn- answer-bool [answers k]
  (when-let [a (get answers k)]
    {:value      (>= (double (or (:noul a) 0.0)) 0.5)
     :noul       (:noul a)
     :confidence (:confidence a)}))

(defn triage-route
  "Applies confidence-gated routing over triage-javadoc answers.
   Returns :clean-only, :translate, or :review."
  [answers & [{:keys [confidence-threshold] :or {confidence-threshold default-confidence-threshold}}]]
  (let [gate-keys [:has_java_example
                   :has_java_only_caveats
                   :has_non_obvious_precondition
                   :requires_llm_rewrite]
        low-conf  (filterv (fn [k]
                             (let [c (get-in answers [k :confidence])]
                               (or (nil? c) (< (double c) confidence-threshold))))
                           gate-keys)
        any-high? (some (fn [k]
                          (>= (double (or (get-in answers [k :noul]) 0.0)) 0.5))
                        gate-keys)]
    (cond
      (seq low-conf) {:route :review :low-confidence low-conf}
      any-high?      {:route :translate}
      :else          {:route :clean-only})))

(defn triage-javadoc
  "Runs the 8-question Decisions API triage battery on a method's Javadoc."
  [client {:keys [fqcn method signature javadoc raw-pre-blocks pkg-key model confidence-threshold]
           :or   {model default-model confidence-threshold default-confidence-threshold}}]
  (let [input (str "fqcn/method: " fqcn "/" method "\n"
                   (when signature (str "signature: " signature "\n"))
                   "normalized_javadoc:\n" (or javadoc "") "\n"
                   (when (seq raw-pre-blocks)
                     (str "\nraw_pre_blocks:\n"
                          (string/join "\n---\n" raw-pre-blocks))))
        resp  (ask client {:model          model
                           :prompt-version "triage-v1"
                           :input          input
                           :questions      triage-questions
                           :pkg-key        pkg-key})
        ans   (:answers resp)
        route (triage-route ans {:confidence-threshold confidence-threshold})]
    (when (and pkg-key (= :review (:route route)))
      (quarantine-review! pkg-key {:stage          :triage
                                   :fqcn           fqcn
                                   :method         method
                                   :low-confidence (:low-confidence route)
                                   :answers        ans}))
    {:response resp
     :answers  ans
     :route    (:route route)
     :low-confidence (:low-confidence route)}))

(def grade-questions
  {:preserves_behavior
   {:type         "noul"
    :instructions "Does the translated Clojure snippet preserve all options, semantics, and behavior of the Java snippet?"
    :criteria     {:trueDescription  "Equivalent behavior and all meaningful options preserved."
                   :falseDescription "Drops options, changes behavior, or introduces semantic mismatch."}}

   :no_java_leakage
   {:type         "noul"
    :instructions "Is the Clojure snippet free of unnecessary Java interop, Builder calls, or try-with-resources leakage?"
    :criteria     {:trueDescription  "Idiomatic Clojure/EDN calls with no unnecessary Java interop."
                   :falseDescription "Leaks Java builders, setters, or interop where Clojure facade/EDN exists."}}

   :valid_edn_keys
   {:type         "noul"
    :instructions "Do all map keys and enum values in the Clojure snippet match the provided Malli schemas?"
    :criteria     {:trueDescription  "Exact key names, casing, and enum values match the schemas."
                   :falseDescription "Contains hallucinated, kebab-cased, or misspelled keys/enums."}}

   :idiomatic_clarity
   {:type         "score"
    :instructions "Rate the idiomatic Clojure clarity and readability of the snippet (0=poor to 4=exemplary)."
    :criteria     ["Broken or unidiomatic Clojure."
                   "Readable but awkward or overly verbose."
                   "Acceptable and mostly idiomatic."
                   "Clean, concise, and idiomatic Clojure."
                   "Exemplary copy-adapt ready Clojure with clear return shape."]}

   :first_try_agent_sufficiency
   {:type         "score"
    :instructions "Given only the rendered docstring and inline schemas, could a Clojure coding agent construct a valid call on its first attempt (0=impossible to 4=guaranteed)?"
    :criteria     ["Cannot determine required arguments or keys."
                   "Missing critical shape or discriminator details."
                   "Agent would likely need 1-2 retries to fix key names or arity."
                   "Agent can likely succeed on first try with minor care."
                   "Agent has exact arity, keys, enums, and return shape for first-try success."]}})

(defn grade-translation
  "Runs the 5-question QA gate over a translated Clojure snippet and rendered docstring."
  [client {:keys [java-snippet clojure-snippet schemas docstring pkg-key model]
           :or   {model default-model}}]
  (let [input (str "java_snippet:\n" (or java-snippet "") "\n\n"
                   "clojure_snippet:\n" (or clojure-snippet "") "\n\n"
                   "target_malli_schemas:\n" (pr-str schemas) "\n\n"
                   "rendered_docstring:\n" (or docstring ""))
        resp  (ask client {:model          model
                           :prompt-version "grade-v1"
                           :input          input
                           :questions      grade-questions
                           :pkg-key        pkg-key})]
    {:response resp
     :answers  (:answers resp)}))

(def dk-chunk-questions
  {:relevant
   {:type         "noul"
    :instructions "Is this documentation chunk directly relevant to the target GCP operation?"
    :criteria     {:trueDescription  "Explains usage, parameters, quotas, caveats, or examples for this operation."
                   :falseDescription "Unrelated product, release note noise, or wrong operation."}}

   :relevance_score
   {:type         "score"
    :instructions "Rate how useful this chunk is for docstring 'See Also' links and keyword curation (0=useless to 3=essential)."
    :criteria     ["Irrelevant or noisy."
                   "Tangentially related."
                   "Useful supplemental reference."
                   "Canonical/essential reference for this operation."]}

   :doc_type
   {:type         "choice"
    :instructions "Classify the documentation type of this chunk."
    :criteria     {:conceptual_guide "Conceptual overview or architecture guide."
                   :how_to           "Step-by-step how-to guide or tutorial."
                   :rest_reference   "REST/RPC/API reference documentation."
                   :quotas_limits    "Quotas, limits, pricing, or retention rules."
                   :troubleshooting  "Errors, debugging, or troubleshooting guide."
                   :release_notes    "Changelog or release notes."}}})

(defn filter-dk-chunks
  "Scores candidate Developer Knowledge chunks for relevance and doc type."
  [client {:keys [op-summary chunks pkg-key model]
           :or   {model default-model}}]
  (mapv (fn [chunk]
          (let [input (str "operation:\n" (or op-summary "") "\n\n"
                           "chunk:\n" (pr-str chunk))
                resp  (ask client {:model          model
                                   :prompt-version "dk-filter-v1"
                                   :input          input
                                   :questions      dk-chunk-questions
                                   :pkg-key        pkg-key})
                ans   (:answers resp)]
            {:chunk     chunk
             :relevant? (boolean (get (answer-bool ans :relevant) :value))
             :score     (get-in ans [:relevance_score :score])
             :doc-type  (get-in ans [:doc_type :choice])
             :answers   ans}))
        chunks))
