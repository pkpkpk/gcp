(ns gcp.dev.doc.pipeline
  "End-to-end Javadoc -> Clojure docstring enrichment pipeline.

   Dataflow overview:

     defdwim commands + Java AST (*Client / *Request proto :doc)
       │
       ▼
     Stage A — Join & Disambiguate (`join-op-javadocs`)
       4-tier method matching, overload scoring, proto doc augmentation
       │
       ▼
     Stage B — Deterministic Stage 0 Floor (`stage0-clean-op`, $0 API cost)
       Clean prose summary + canonical @see/href URLs (zero \"Invokes ...\" stubs)
       │
       ▼
     Stage C — Cached Decisions Triage (`triage-op`, gemini-decision-1 / v1beta)
       Infers :semantics and routes :clean-only vs :translate vs :review
       │
       ▼
     Stage D — Single Inline Batch per Package (`run-inline-batch!`, gemini-3.5-flash-lite)
       EDN parse -> hard edamame/symbol/arity verify -> Decisions QA gate
       -> single escalation retry on gemini-3.5-flash -> partial-keep + quarantine
       │
       ▼
     Stage F — Emit & Seed Export (`enrich-and-emit!`)
       discovery.edn -> generated facade .clj -> dev/state/<pkg>/doc-cache.edn

   Key invariants:
     - Cache-first: every Decisions/GenAI call flows through `gcp.dev.doc.cache`.
     - Warm/fresh-clone reruns make 0 LLM calls once `doc-cache.edn` is exported.
     - Single inline batch per package (hoisted outside the per-facade loop).
     - Internal metadata maps omit nil/empty keys (`compact-map`).
     - Deterministic delete-and-regenerate produces identical `:gcp.dev/facade-hash`."
  (:require
    [clojure.edn :as edn]
    [clojure.java.io :as io]
    [clojure.pprint :as pprint]
    [clojure.string :as string]
    [edamame.core :as edamame]
    [gcp.dev.doc.batch :as doc-batch]
    [gcp.dev.doc.cache :as doc-cache]
    [gcp.dev.doc.clean :as doc-clean]
    [gcp.dev.doc.decisions :as doc-decisions]
    [gcp.dev.doc.translate :as doc-tr]
    [gcp.dev.pkg :as p]
    [gcp.dev.pkg.layout :as layout]
    [gcp.dev.toolchain.emit.discovery :as emit-disc]
    [gcp.dev.toolchain.emit.facade :as facade]
    [gcp.dev.util :as u]
    [gcp.genai :as genai]
    [gcp.global :as g]
    [gcp.global.discovery :as disc]))

#!----------------------------------------------------------------------------------------------------------------------
#! Structured Defaults & Provenance Snapshot

(def pipeline-version "v1")
(def enrich-prompt-version "enrich-v1")
(def min-sufficiency-score 3.0)
(def qa-noul-min 0.5)

(def pipeline-defaults
  "Canonical structured record of all models, prompt versions, thresholds, emitters,
   and cache coordinates used by the docstring enrichment pipeline.
   Designed to feed directly into artifact provenance / build-info manifests."
  {:pipeline/version pipeline-version
   :verified-at      "2026-12"
   :emitters         {:discovery {:ns      'gcp.dev.toolchain.emit.discovery
                                  :version emit-disc/emitter-version}
                      :facade    {:ns      'gcp.dev.toolchain.emit.facade
                                  :version facade/emitter-version}}
   :models           {:triage     {:model       doc-decisions/default-model
                                   :api-version doc-decisions/api-version}
                      :qa-grade   {:model       doc-decisions/default-model
                                   :api-version doc-decisions/api-version}
                      :batch      {:model doc-batch/default-model
                                   :mode  :inline-batch}
                      :escalation {:model doc-tr/escalation-model
                                   :mode  :generate-content}
                      :prototype  {:model doc-tr/prototype-model
                                   :notes "Direct generateContent only; emits {:thought true} parts; no batchGenerateContent."}
                      :retired    {"gemini-2.5-flash"      "404 NOT_FOUND for new users; replaced by gemini-3.5-flash."
                                   "gemini-2.5-flash-lite" "404 NOT_FOUND for new users; replaced by gemini-3.5-flash-lite."}}
   :prompts          {:triage    "triage-v1"
                      :qa-grade  "grade-v1"
                      :enrich    enrich-prompt-version
                      :dk-filter "dk-filter-v1"}
   :thresholds       {:triage-confidence           doc-decisions/default-confidence-threshold
                      :first-try-agent-sufficiency min-sufficiency-score
                      :qa-noul-min                 qa-noul-min}
   :cache            {:konserve-doc-store   doc-cache/doc-store-name
                      :konserve-batch-store doc-cache/batch-store-name
                      :seed-layout          "dev/state/<pkg>/doc-cache.edn"
                      :review-layout        "dev/state/<pkg>/doc-review.edn"}})

(defn provenance-snapshot
  "Returns `pipeline-defaults` annotated with a deterministic `:config-hash`."
  []
  (assoc pipeline-defaults :config-hash (u/hasch pipeline-defaults)))

(defn write-defaults-snapshot!
  "Writes the canonical EDN defaults snapshot to `dev/state/doc-pipeline-defaults.edn`
   (or `target-file`). Does not alter any package discovery.edn or facade-hash."
  ([]
   (write-defaults-snapshot! (io/file layout/state-root "doc-pipeline-defaults.edn")))
  ([target-file]
   (let [snap (provenance-snapshot)
         f    (io/file target-file)]
     (io/make-parents f)
     (spit f (str ";; THIS FILE IS GENERATED; DO NOT EDIT\n"
                  (with-out-str
                    (binding [*print-namespace-maps* false]
                      (pprint/pprint snap)))))
     {:file        f
      :config-hash (:config-hash snap)})))

#!----------------------------------------------------------------------------------------------------------------------
#! Stage A — Join defdwim Commands to Upstream Java Javadocs

(def known-method-renames
  "Explicit facade-sym -> [java-method-name ...] overrides for non-kebab->camel mappings."
  {'gcp.storage/compose-blobs            ["compose"]
   'gcp.storage/copy-blob                ["copy"]
   'gcp.storage/download-blob            ["downloadTo"]
   'gcp.storage/read-blob                ["readAllBytes"]
   'gcp.storage/restore-blob             ["restore"]
   'gcp.storage/sign-blob-url            ["signUrl"]
   'gcp.storage/sign-post-policy-v4      ["generateSignedPostPolicyV4"]
   'gcp.storage/update-hmac-key          ["updateHmacKeyState"]
   'gcp.storage/get-many-blobs           ["get"]
   'gcp.storage/delete-many-blobs        ["delete"]
   'gcp.storage/update-many-blobs        ["update"]
   'gcp.storage/create-blob              ["create" "createFrom"]
   'gcp.logging/list-MRDs                ["listMonitoredResourceDescriptors"]
   'gcp.pubsub/get-topic-iam-policy      ["getIamPolicy"]
   'gcp.pubsub/get-subscription-iam-policy ["getIamPolicy"]
   'gcp.pubsub/get-schema-iam-policy     ["getIamPolicy"]
   'gcp.pubsub/set-topic-iam-policy      ["setIamPolicy"]
   'gcp.pubsub/set-subscription-iam-policy ["setIamPolicy"]
   'gcp.pubsub/set-schema-iam-policy     ["setIamPolicy"]
   'gcp.pubsub/test-topic-iam-permissions ["testIamPermissions"]
   'gcp.pubsub/test-subscription-iam-permissions ["testIamPermissions"]
   'gcp.pubsub/test-schema-iam-permissions ["testIamPermissions"]})

(defn- compact-map
  [m]
  (reduce-kv (fn [acc k v]
               (cond
                 (nil? v) acc
                 (and (coll? v) (empty? v)) acc
                 :else (assoc acc k v)))
             {}
             m))

;; Intentionally omits `facade/client-methods`'s `(= :client category)` assert because
;; valid facade backing classes can be `:static-factory` (e.g. MultipartUploadClient)
;; or `:pojo` (e.g. com.google.genai.Models).
(defn class-methods
  "Returns {methodName -> {parameters -> clean-method-map}} for any parsed class
   (supports :client, :static-factory like MultipartUploadClient, and :pojo classes)."
  ([fqcn]
   (class-methods fqcn nil))
  ([fqcn cache-atom]
   (if-let [cached (when cache-atom (get @cache-atom fqcn))]
     cached
     (let [{:keys [methods]} (p/lookup-class fqcn)
           _ (assert (seq methods) (str "No methods found for class " fqcn))
           result (reduce (fn [acc {:keys [name parameters] :as meth}]
                            (assoc-in acc [name parameters] meth))
                          (sorted-map)
                          (map facade/clean-method methods))]
       (when cache-atom
         (swap! cache-atom assoc fqcn result))
       result))))

(defn- kebab->camel
  [s]
  (let [parts (string/split s #"-")]
    (if (= 1 (count parts))
      (first parts)
      (apply str (first parts)
             (map (fn [w]
                    (if (string/blank? w)
                      ""
                      (str (string/upper-case (subs w 0 1)) (subs w 1))))
                  (rest parts))))))

(defn- split-camel-words
  [s]
  (when s
    (->> (re-seq #"[A-Z]?[a-z0-9]+|[A-Z]+(?![a-z])" s)
         (map string/lower-case)
         vec)))

(defn- type-name-str
  [t]
  (cond
    (nil? t) ""
    (symbol? t) (name t)
    (string? t) t
    (vector? t) (string/join " " (map type-name-str t))
    :else (str t)))

(defn- simple-java-name
  [t]
  (let [s (type-name-str t)]
    (last (string/split s #"\."))))

(defn- method-type-corpus
  [meth]
  (string/lower-case
    (string/join " "
                 (cons (simple-java-name (:returnType meth))
                       (map (comp simple-java-name :type) (:parameters meth))))))

;; Distinguishes batch Blob overloads (`Iterable<BlobId>` / `BlobId[]` / `BlobInfo[]`)
;; from single-blob methods. Excludes `BlobSourceOption[]` varargs so single-blob
;; `delete(BlobId, BlobSourceOption...)` is never misclassified as `delete-many-blobs`.
(defn- iterable-or-batch-params?
  [meth]
  (some (fn [{:keys [type]}]
          (let [ts (type-name-str type)]
            (or (string/includes? ts "Iterable")
                (and (vector? type)
                     (= :array (first type))
                     (let [elem (simple-java-name (second type))]
                       (or (string/includes? elem "BlobId")
                           (string/includes? elem "BlobInfo")))))))
        (:parameters meth)))

(def ^:private verb-tokens
  #{"create" "get" "update" "delete" "list" "compose" "copy" "download"
    "read" "restore" "sign" "set" "test" "batch" "flush" "tail" "write"
    "populate" "lock" "move" "cancel" "wait" "done" "publish" "pull"
    "acknowledge" "modify" "detach" "seek" "commit" "rollback" "validate"
    "disable" "enable" "query" "insert" "answer" "search" "many" "blobs"
    "from" "is" "has"})

(defn- extract-resource-hints
  [cmd]
  (let [facade-sym (:facade cmd)
        op-name    (name facade-sym)
        cmd-name   (some-> (:cmd cmd) name)
        cmd-words  (split-camel-words cmd-name)
        name-words (string/split (string/lower-case op-name) #"-")
        ;; Filter out generic CRUD verbs to isolate the domain entity
        entity-cmd (remove verb-tokens cmd-words)
        entity-op  (remove verb-tokens name-words)
        hints      (vec (distinct (if (seq entity-cmd) entity-cmd entity-op)))
        many?      (boolean (re-find #"(?i)-many-" op-name))]
    {:hints hints
     :many? many?
     :raw-cmd (or cmd-name "")}))

(defn- score-overload
  [{:keys [hints many?]} meth]
  (let [corpus (method-type-corpus meth)
        batch? (iterable-or-batch-params? meth)
        hint-score (reduce (fn [acc h]
                             (+ acc (cond
                                      (and (= h "acl") (string/includes? corpus "defaultacl")) 0
                                      (string/includes? corpus h) 10
                                      :else 0)))
                           0
                           hints)
        batch-score (cond
                      (and many? batch?) 5
                      (and (not many?) (not batch?)) 2
                      :else -3)
        ;; Prefer overloads with non-blank javadoc
        doc-score (if (and (:doc meth) (not (string/blank? (:doc meth)))) 1 0)]
    (+ hint-score batch-score doc-score)))

(defn- disambiguate-overloads
  [cmd method-name overloads]
  (let [olist (vec (vals overloads))]
    (if (<= (count olist) 1)
      olist
      (let [{:keys [hints many?] :as hint-info} (extract-resource-hints cmd)
            ;; For verb-only methods (create/get/update/delete/list) or blob batching, filter strongly
            verb-only? (#{"create" "get" "update" "delete" "list" "createFrom"} method-name)
            batch-check? (and (= (namespace (:facade cmd)) "gcp.storage")
                              (#{"get" "delete" "update"} method-name))]
        (if (or verb-only? batch-check? many?)
          (let [scored    (map (fn [m] {:m m :score (score-overload hint-info m)}) olist)
                ;; Check if any overload actually matched a resource hint
                hint-hits (filter (fn [{:keys [m]}]
                                    (let [c (method-type-corpus m)]
                                      (some (fn [h]
                                              (and (not (and (= h "acl") (string/includes? c "defaultacl")))
                                                   (string/includes? c h)))
                                            hints)))
                                  scored)
                pool      (if (seq hint-hits) hint-hits scored)
                pool2     (if batch-check?
                            (let [bp (if many?
                                       (filter #(iterable-or-batch-params? (:m %)) pool)
                                       (remove #(iterable-or-batch-params? (:m %)) pool))]
                              (if (seq bp) bp pool))
                            pool)]
            (mapv :m (sort-by (comp - :score) pool2)))
          olist)))))

;; 4-tier Java method resolution hierarchy (stops at first non-empty match):
;;   1. Explicit `:java/method` metadata declared on `defdwim` (supports helper classes like `Job`).
;;   2. `known-method-renames` for non-kebab->camel facade names (e.g. `read-blob` -> `readAllBytes`).
;;   3. Exact kebab->camel name match against client methods (e.g. `create-folder` -> `createFolder`).
;;   4. Verb-only fallback (e.g. `create-bucket` -> `create`) disambiguated by `score-overload`.
(defn- match-command-methods
  [cmd client-fqcn methods-cache]
  (let [facade-sym (:facade cmd)
        op-name    (name facade-sym)
        explicit   (:java/method cmd)
        primary-ms (when client-fqcn
                     (try (class-methods client-fqcn methods-cache)
                          (catch Throwable _ {})))
        try-names  (fn [cls-fqcn m-names]
                     (when-let [ms (try (class-methods cls-fqcn methods-cache)
                                        (catch Throwable _ nil))]
                       (let [found (mapcat (fn [mn]
                                             (when-let [ov (get ms mn)]
                                               (map #(assoc % :class cls-fqcn)
                                                    (disambiguate-overloads cmd mn ov))))
                                           m-names)]
                         (when (seq found)
                           {:class   cls-fqcn
                            :method  (first (filter #(contains? ms %) m-names))
                            :methods (vec found)}))))]
    (or
      ;; 1. Explicit :java/method
      (when (and (map? explicit) (:class explicit) (:method explicit))
        (try-names (:class explicit) [(:method explicit)]))
      ;; 2. Known rename map
      (when-let [renames (get known-method-renames facade-sym)]
        (try-names client-fqcn renames))
      ;; 3. Exact kebab -> camel match
      (let [camel (kebab->camel op-name)]
        (try-names client-fqcn [camel]))
      ;; 4. Verb-only fallback (e.g. create-bucket -> create)
      (let [verb (first (string/split op-name #"-"))]
        (when (contains? primary-ms verb)
          (try-names client-fqcn [verb]))))))

(defn- consolidate-overloads
  [methods]
  (let [cleaned      (map (fn [m] {:raw (or (:doc m) "")
                                   :cln (doc-clean/clean-javadoc (:doc m))
                                   :m   m})
                          methods)
        non-trivial  (filter #(not (:trivial? (:cln %))) cleaned)
        chosen-pool  (if (seq non-trivial) non-trivial cleaned)
        distinct-txt (->> chosen-pool
                          (map (comp :text :cln))
                          (remove string/blank?)
                          distinct
                          vec)
        richest      (first (sort-by (comp - count :text :cln) chosen-pool))
        pre-blocks   (->> cleaned (mapcat (comp :raw-pre-blocks :cln)) distinct vec)
        see-tags     (->> cleaned (mapcat (comp :see :cln)) distinct vec)
        throws-tags  (->> cleaned (mapcat (comp :throws :cln)) distinct vec)
        ret-tag      (some (comp :return :cln) chosen-pool)
        all-raw      (->> cleaned
                          (map :raw)
                          (remove string/blank?)
                          distinct
                          vec)]
    (compact-map
      {:consolidated-doc (or (some-> richest :cln :text) "")
       :raw-doc          (when (seq all-raw) (string/join "\n\n---\n\n" all-raw))
       :distinct-texts   distinct-txt
       :raw-pre-blocks   pre-blocks
       :see              see-tags
       :throws           throws-tags
       :return           ret-tag})))

(defn- collect-cmd-schema-kws
  [cmd]
  (let [acc (atom #{})]
    (letfn [(walk [x]
              (cond
                (and (keyword? x) (namespace x)
                     (string/starts-with? (namespace x) "gcp."))
                (swap! acc conj x)

                (coll? x)
                (doseq [item (if (map? x) (mapcat identity x) x)]
                  (walk item))))]
      (walk (:cmd cmd))
      (walk (:arities cmd))
      ;; Also inspect 1-level fields of :cmd schema to find nested *Request / *Option keys
      (when (and (keyword? (:cmd cmd)) (namespace (:cmd cmd)))
        (try
          (walk (disc/expand-schema (:cmd cmd) {:depth 1}))
          (catch Exception _ nil)))
      (vec (sort @acc)))))

;; For GAPIC clients (storage-control, iam-admin, iam-credentials, developer-knowledge,
;; run, scheduler, pubsub), client method Javadocs are often boilerplate try-with-resources
;; snippets while the primary `*Request` protobuf holds the real semantics and field docs.
(defn- extract-request-schema-docs
  [cmd]
  (let [kws     (collect-cmd-schema-kws cmd)
        req-kws (filter #(string/ends-with? (name %) "Request") kws)
        docs    (keep (fn [rk]
                        (let [props    (try (g/properties rk) (catch Exception _ nil))
                              expanded (try (disc/expand-schema rk {:depth 1}) (catch Exception _ nil))
                              top-doc  (:doc props)
                              fdocs    (when (and (map? expanded) (not (:ref expanded)) (not (:enum expanded)))
                                         (into (sorted-map)
                                               (keep (fn [[fk fv]]
                                                       (when-let [d (:doc fv)]
                                                         [fk d])))
                                               expanded))]
                          (when (or top-doc (seq fdocs))
                            (compact-map {:schema rk
                                          :doc    top-doc
                                          :fields fdocs}))))
                      req-kws)]
    (when (seq docs)
      (vec docs))))

(defn- resolve-cmd-client-fqcn
  [facade-entry cmd]
  (let [core-nss (:core-namespaces facade-entry)]
    (if (seq core-nss)
      (let [calias (::facade/core-alias cmd)]
        (or (some (fn [{:keys [alias ns client-fqcn]}]
                    (when (or (= alias calias) (= ns calias))
                      client-fqcn))
                  core-nss)
            (:client-fqcn facade-entry)))
      (:client-fqcn facade-entry))))

(defn join-op-javadocs
  "Stage A: Joins every defdwim command in `pkg-key` to its upstream Java method
   Javadocs (handling overloads and *Request proto :doc augmentation).
   Returns {:pkg-key kw :facades {facade-ns {:matched [...] :unmatched [...]}}}."
  [pkg-key]
  (let [pkg           (p/as-pkg pkg-key)
        methods-cache (atom {})
        facades       (into (sorted-map)
                            (for [{:keys [facade-ns generated?] :or {generated? true} :as entry} (:facades pkg)
                                  :when generated?]
                              (let [cmds     (facade/collect-facade-commands entry)
                                    matched  (atom [])
                                    unmatch  (atom [])]
                                (doseq [cmd cmds]
                                  (let [cfqcn (resolve-cmd-client-fqcn entry cmd)
                                        hit   (match-command-methods cmd cfqcn methods-cache)
                                        reqs  (extract-request-schema-docs cmd)
                                        skws  (collect-cmd-schema-kws cmd)]
                                    (if hit
                                      (swap! matched conj
                                             (compact-map
                                               (merge
                                                 {:facade      (:facade cmd)
                                                  :cmd         cmd
                                                  :java/method {:class  (:class hit)
                                                                :method (:method hit)}
                                                  :overloads   (:methods hit)
                                                  :schema-kws  skws
                                                  :request-docs reqs}
                                                 (consolidate-overloads (:methods hit)))))
                                      (swap! unmatch conj
                                             (compact-map
                                               {:facade       (:facade cmd)
                                                :cmd          cmd
                                                :client-fqcn  cfqcn
                                                :schema-kws   skws
                                                :request-docs reqs})))))
                                [facade-ns {:matched   @matched
                                            :unmatched @unmatch}])))]
    {:pkg-key pkg-key
     :facades facades}))

#!----------------------------------------------------------------------------------------------------------------------
#! Stage B — Deterministic Stage 0 Floor ($0 API cost)

(defn- extract-urls
  [& strings]
  (let [url-re #"https?://[^\s\)\]>\"'`]+"
        urls   (->> strings
                    (remove nil?)
                    (mapcat #(re-seq url-re %))
                    (map #(string/replace % #"[.,;:]+$" ""))
                    (remove string/blank?)
                    distinct
                    sort
                    vec)]
    urls))

;; Strip fenced code blocks and trailing Java example intro sentences ("Sample code:",
;; "Example of deleting a sink.") before extracting the 1-2 sentence Stage 0 summary.
(defn- clean-prose-for-summary
  [text]
  (when (and text (not (string/blank? text)))
    (-> text
        ;; Drop fenced code blocks
        (string/replace #"(?s)```.*?```" " ")
        ;; Drop trailing Java example intro lines / sentences
        (string/replace #"(?is)\b(?:sample\s+code|example\s+of\s+[^.\n]+|usage\s+example)\s*[:.].*$" "")
        (string/replace #"(?is)\bexample\s*:.*$" "")
        ;; Collapse whitespace
        (string/replace #"\s+" " ")
        string/trim)))

(defn- take-sentences
  [text max-sentences max-chars]
  (when (and text (not (string/blank? text)))
    (let [sents (->> (string/split text #"(?<=[.!?])\s+(?=[A-Z`\(])")
                     (map string/trim)
                     (remove string/blank?))]
      (when (seq sents)
        (let [picked (loop [remaining (take max-sentences sents)
                            acc       []]
                       (if (empty? remaining)
                         acc
                         (let [nxt    (first remaining)
                               joined (string/join " " (conj acc nxt))]
                           (if (and (seq acc) (> (count joined) max-chars))
                             acc
                             (recur (rest remaining) (conj acc nxt))))))
              out    (string/join " " picked)]
          (if (> (count out) max-chars)
            (let [cut (subs out 0 (- max-chars 3))
                  sp  (or (string/last-index-of cut " ") (- max-chars 3))]
              (str (subs cut 0 sp) "..."))
            out))))))

(defn stage0-clean-op
  "Deterministically extracts a clean summary, canonical URLs, and :java/method
   from a joined op map ($0 API cost). Omits nil/empty optional keys."
  [joined-op]
  (let [client-prose (clean-prose-for-summary (:consolidated-doc joined-op))
        client-triv? (doc-clean/trivial-doc? client-prose)
        req-raw      (some :doc (:request-docs joined-op))
        req-clean    (when req-raw (:text (doc-clean/clean-javadoc req-raw)))
        req-prose    (clean-prose-for-summary req-clean)
        summary      (or (when (and client-prose (not client-triv?))
                           (take-sentences client-prose 2 240))
                         (when (and req-prose (not (doc-clean/trivial-doc? req-prose)))
                           (take-sentences req-prose 2 240))
                         (when (and client-prose (not (string/blank? client-prose)))
                           (take-sentences client-prose 1 240))
                         (when (and req-prose (not (string/blank? req-prose)))
                           (take-sentences req-prose 1 240)))
        urls         (apply extract-urls
                            (concat (:see joined-op)
                                    [(:raw-doc joined-op)
                                     (:consolidated-doc joined-op)
                                     req-raw]))]
    (compact-map
      {:summary     summary
       :urls        urls
       :java/method (:java/method joined-op)})))

#!----------------------------------------------------------------------------------------------------------------------
#! Audit Helpers

(defn- extract-section-present?
  [docstring heading]
  (boolean (and (string? docstring)
                (re-find (re-pattern (str "(?m)^" heading ":$")) docstring))))

(defn audit-package-docstrings
  "Reports docstring coverage and quality metrics for all generated facades in `pkg-key`."
  [pkg-key]
  (let [pkg    (p/as-pkg pkg-key)
        joined (try (join-op-javadocs pkg-key) (catch Exception _ {:facades {}}))
        facs   (for [{:keys [facade-ns generated?] :or {generated? true} :as entry} (:facades pkg)
                     :when generated?]
                 (let [cmds   (facade/collect-facade-commands entry)
                       _      (try (require facade-ns :reload) (catch Throwable _ nil))
                       ns-obj (find-ns facade-ns)
                       pubs   (when ns-obj (ns-publics ns-obj))
                       docs   (map (fn [cmd]
                                     (let [v (get pubs (symbol (name (:facade cmd))))]
                                       (or (:doc (meta v)) "")))
                                   cmds)
                       stubs  (count (filter #(string/starts-with? % "Invokes ") docs))
                       empty  (count (filter string/blank? docs))
                       pit    (count (filter #(extract-section-present? % "Pitfalls") docs))
                       pref   (count (filter #(extract-section-present? % "Preferred") docs))
                       ex     (count (filter #(extract-section-present? % "Examples") docs))
                       avg-l  (if (seq docs)
                                (int (/ (reduce + (map count docs)) (count docs)))
                                0)
                       j-info (get-in joined [:facades facade-ns])
                       unm    (mapv :facade (:unmatched j-info))]
                   {:facade-ns              facade-ns
                    :ops-count              (count cmds)
                    :stub-count             stubs
                    :empty-count            empty
                    :unmatched-java-methods unm
                    :with-pitfalls          pit
                    :with-preferred         pref
                    :with-examples          ex
                    :avg-doc-length         avg-l}))]
    {:pkg-key pkg-key
     :facades (vec facs)}))

(defn audit-all-packages
  "Runs `audit-package-docstrings` across all packages with generated facades (excluding :vertexai)."
  []
  (let [pkg-keys (->> (p/packages)
                      (filter (fn [[k pkg]]
                                (and (not= k :vertexai)
                                     (some #(get % :generated? true) (:facades pkg)))))
                      (map key)
                      sort)]
    (mapv audit-package-docstrings pkg-keys)))

#!----------------------------------------------------------------------------------------------------------------------
#! Stage C — Cached Decisions Triage

(defn semantics-from-triage
  "Maps Decisions API execution_semantics and side_effect_class answers to a
   Clojure :semantics keyword set (returns nil when neither yields a known tag)."
  [answers]
  (let [exec-map {"sync_blocking"     #{:sync :blocking}
                  "lazy_paged"        #{:lazy}
                  "async_future"      #{:async}
                  "streaming_channel" #{:streaming}
                  "pure_local"        #{:pure-local}}
        side-map {"read_only"        #{:read-only}
                  "create_or_write"  #{:create}
                  "update_or_mutate" #{:update}
                  "destructive"      #{:destructive}
                  "admin_iam"        #{:admin-iam}}
        es       (get exec-map (get-in answers [:execution_semantics :choice]))
        ss       (get side-map (get-in answers [:side_effect_class :choice]))
        merged   (into #{} (concat es ss))]
    (when (seq merged) merged)))

(defn triage-op
  "Runs cached Decisions triage on a joined op map."
  [client pkg-key joined-op]
  (let [jm     (:java/method joined-op)
        fqcn   (or (:class jm) (:client-fqcn joined-op) (namespace (:facade joined-op)))
        meth   (or (:method jm) (name (:facade joined-op)))
        req-s  (when (seq (:request-docs joined-op))
                 (str "\n\nrequest_proto_docs:\n"
                      (string/join "\n" (map (fn [{:keys [schema doc]}]
                                               (str schema ": " (or doc "")))
                                             (:request-docs joined-op)))))
        jdoc   (str (or (:consolidated-doc joined-op) "") req-s)
        res    (doc-decisions/triage-javadoc
                 client
                 {:fqcn           fqcn
                  :method         meth
                  :javadoc        jdoc
                  :raw-pre-blocks (:raw-pre-blocks joined-op)
                  :pkg-key        pkg-key})
        sems   (semantics-from-triage (:answers res))
        qual   (get-in res [:answers :doc_quality :choice])]
    (assoc res
           :semantics sems
           :doc-quality qual)))

#!----------------------------------------------------------------------------------------------------------------------
#! Stage D — Batch Rewrite, Verification, QA Gate & Escalation

(defn- bounded-pr-str
  [x max-chars]
  (let [s (pr-str x)]
    (if (<= (count s) max-chars)
      s
      (str (subs s 0 (- max-chars 3)) "..."))))

(defn- render-arities-text
  [cmd op-meta disc-meta]
  (let [d (facade/compose-docstring cmd (dissoc op-meta :preferred :examples-code) disc-meta)]
    (or (some->> (re-find #"(?s)(Arities:\n.*?)(?=\n\nReturns:|\n\nSee Also:|\z)" d)
                 second)
        "")))

(defn- expand-op-schemas
  [joined-op]
  (let [kws (take 8 (:schema-kws joined-op))]
    (into (sorted-map)
          (keep (fn [k]
                  (when-let [ex (try (disc/expand-schema k {:depth 2})
                                     (catch Exception _ nil))]
                    [k ex])))
          kws)))

(defn- build-enrich-prompt
  [{:keys [joined-op stage0-meta schemas-map arities-text feedback]}]
  (let [cmd       (:cmd joined-op)
        facade-s  (:facade cmd)
        facade-ns (namespace facade-s)
        async-op? (or (contains? (:semantics cmd) :async)
                      (string/ends-with? (name facade-s) "-async"))
        req-str   (when (seq (:request-docs joined-op))
                    (bounded-pr-str (:request-docs joined-op) 2500))
        pre-str   (when (seq (:raw-pre-blocks joined-op))
                    (string/join "\n---\n" (take 3 (:raw-pre-blocks joined-op))))
        jdoc-str  (let [t (or (:consolidated-doc joined-op) "")]
                    (if (> (count t) 3500) (str (subs t 0 3500) "...") t))]
    (str "You are generating concise, accurate, agent-ready Clojure docstring metadata for a GCP facade op.\n\n"
         "Target op: " facade-s "\n"
         "Target namespace: " facade-ns "\n"
         (when-let [jm (:java/method joined-op)]
           (str "Java method: " (:class jm) "#" (:method jm) "\n"))
         (when-let [s (:summary stage0-meta)]
           (str "Stage 0 summary: " s "\n"))
         (when (not (string/blank? arities-text))
           (str "\n" arities-text "\n"))
         (when (seq schemas-map)
           (str "\nMalli schemas (depth 2):\n" (bounded-pr-str schemas-map 4500) "\n"))
         (when (not (string/blank? jdoc-str))
           (str "\nCleaned Javadoc:\n" jdoc-str "\n"))
         (when req-str
           (str "\nRequest proto docs:\n" req-str "\n"))
         (when pre-str
           (str "\nJava <pre> examples:\n```java\n" pre-str "\n```\n"))
         "\nRules:\n"
         "- Output ONLY a single fenced ```clojure code block containing ONE EDN map literal.\n"
         "- Keys allowed in the map:\n"
         "  :summary       — string: crisp 1-2 sentence Clojure-idiomatic summary of intent (NEVER start with \"Invokes \").\n"
         "  :pitfalls      — vector of concise strings: agent-breaking caveats (nil-on-404 vs throw, camelCase keys, discriminators, IAM, quotas, lazy seq, destructive warnings). Omit if none.\n"
         "  :preferred     — vector of 1-2 strings, each a SINGLE-LINE valid literal Clojure call expression matching the exact Arities and camelCase keys above, e.g. \"(" facade-s " ...)\".\n"
         "  :examples-code — vector of 1-2 strings, each a short Clojure example with a ;; comment, valid literal call(s) using (" facade-s " ...), and optional ;; => return shape comment.\n"
         "- CRITICAL: Every call in :preferred and :examples-code MUST use ONLY literal values (strings, numbers, booleans, keywords, maps, vectors) matching the exact Arities and Malli schemas above — NO undefined symbols or placeholder vars like `client` or `my-bucket`.\n"
         "- Use exact camelCase EDN map keys and enum strings from the schemas.\n"
         "- Omit optional keys you do not set rather than passing nil.\n"
         "- Do NOT emit Java builders, setters, try-with-resources, or checked exceptions.\n"
         (when async-op?
           (str "- ASYNC LRO OP: Returns a wrapped OperationFuture (gcp.global/wrap-operation-future) "
                "implementing IDeref, IBlockingDeref, IPending, java.util.concurrent.Future, and gcp.global/IOperationFuture.\n"
                "  * Prefer @fut or (deref fut timeout-ms ::timeout) over .get; NEVER describe it as a raw Java/GAX OperationFuture or emit (.get fut) / (-> ... .get).\n"
                "  * @fut yields EDN (or nil for com.google.protobuf.Empty LROs such as delete-* / batch-delete-*).\n"
                "  * Access operation metadata/name via gcp.global/operation-metadata, gcp.global/peek-operation-metadata, and gcp.global/operation-name (raw Java handle via gcp.global/operation-future).\n"
                "  * Failures throw ExecutionException; unwrap the underlying ApiException with (ex-cause e).\n"))
         (when feedback
           (str "\nPrevious attempt failed verification/QA. Fix ALL of these issues:\n" feedback "\n")))))

(defn- parse-enrich-response
  [resp-text]
  (let [code (doc-tr/extract-clojure-code resp-text)]
    (try
      (let [form (edamame/parse-string
                   (or code "")
                   {:read-cond    :allow
                    :features     #{:clj}
                    :auto-resolve identity})]
        (if (map? form)
          {:ok true :data form :raw code}
          {:ok false :error (str "Expected EDN map, got " (type form)) :raw code}))
      (catch Exception e
        {:ok false :error (or (ex-message e) (str e)) :raw code}))))

(defn- coerce-snippet-str
  [x]
  (cond
    (string? x) (string/trim x)
    (nil? x)    nil
    :else       (pr-str x)))

(defn- verify-enrich-map
  [{:keys [facade-ns enrich-map]}]
  (let [summary    (:summary enrich-map)
        pref-raw   (->> (:preferred enrich-map) (keep coerce-snippet-str) (remove string/blank?) vec)
        ex-raw     (->> (:examples-code enrich-map) (keep coerce-snippet-str) (remove string/blank?) vec)
        pit-raw    (->> (:pitfalls enrich-map) (filter string?) (remove string/blank?) vec)
        errors     (atom [])
        valid-pref (atom [])
        valid-ex   (atom [])]
    (when (or (not (string? summary))
              (string/blank? summary)
              (string/starts-with? (string/trim summary) "Invokes "))
      (swap! errors conj {:stage :summary :message "Missing, blank, or stub :summary"}))
    (doseq [s pref-raw]
      (let [ver (doc-tr/verify-clojure-snippet {:code s :pkg-ns (str facade-ns)})]
        (if (:ok ver)
          (swap! valid-pref conj s)
          (swap! errors conj {:stage :preferred :snippet s :errors (:errors ver)}))))
    (doseq [s ex-raw]
      (let [ver (doc-tr/verify-clojure-snippet {:code s :pkg-ns (str facade-ns)})]
        (if (:ok ver)
          (swap! valid-ex conj s)
          (swap! errors conj {:stage :examples-code :snippet s :errors (:errors ver)}))))
    {:ok              (empty? @errors)
     :errors          @errors
     :summary         (when (and (string? summary)
                                 (not (string/blank? summary))
                                 (not (string/starts-with? (string/trim summary) "Invokes ")))
                        (string/trim summary))
     :pitfalls        pit-raw
     :valid-preferred @valid-pref
     :valid-examples  @valid-ex}))

;; Pass criteria for Stage D QA gate: all boolean noul metrics >= `qa-noul-min` (0.5)
;; and `first_try_agent_sufficiency` >= `min-sufficiency-score` (3.0 out of 4.0).
(defn- qa-gate-eval
  [answers]
  (let [pb   (double (or (get-in answers [:preserves_behavior :noul]) 0.0))
        njl  (double (or (get-in answers [:no_java_leakage :noul]) 0.0))
        vek  (double (or (get-in answers [:valid_edn_keys :noul]) 0.0))
        suff (double (or (get-in answers [:first_try_agent_sufficiency :score]) 0.0))
        errs (cond-> []
               (< pb qa-noul-min)   (conj {:metric :preserves_behavior :value pb})
               (< njl qa-noul-min)  (conj {:metric :no_java_leakage :value njl})
               (< vek qa-noul-min)  (conj {:metric :valid_edn_keys :value vek})
               (< suff min-sufficiency-score) (conj {:metric :first_try_agent_sufficiency :value suff}))]
    {:ok         (empty? errs)
     :errors     errs
     :metrics    {:preserves_behavior pb
                  :no_java_leakage    njl
                  :valid_edn_keys     vek
                  :first_try_agent_sufficiency suff}}))

(defn- merge-verified-meta
  [stage0-meta triage-res ver]
  (compact-map
    {:summary       (or (:summary ver) (:summary stage0-meta))
     :pitfalls      (:pitfalls ver)
     :preferred     (:valid-preferred ver)
     :examples-code (:valid-examples ver)
     :semantics     (:semantics triage-res)
     :urls          (:urls stage0-meta)
     :java/method   (:java/method stage0-meta)}))

(defn- run-qa-gate
  [client pkg-key {:keys [joined-op schemas-map disc-meta]} candidate-meta]
  (let [cmd  (:cmd joined-op)
        cljs (string/join "\n\n" (concat (:preferred candidate-meta)
                                         (:examples-code candidate-meta)))]
    (if (string/blank? cljs)
      {:ok true :skipped true :metrics {}}
      (let [doc-str   (facade/compose-docstring cmd candidate-meta disc-meta)
            java-snip (or (first (:raw-pre-blocks joined-op))
                          (:consolidated-doc joined-op)
                          "")
            res       (doc-decisions/grade-translation
                        client
                        {:java-snippet    java-snip
                         :clojure-snippet cljs
                         :schemas         schemas-map
                         :docstring       doc-str
                         :pkg-key         pkg-key})]
        (qa-gate-eval (:answers res))))))

;; Escalation uses `doc-tr/escalation-model` (gemini-3.5-flash) via direct generateContent
;; (gemini-2.5-flash returns 404 NOT_FOUND for new users). Cached through `doc-cache/with-cache`.
(defn- call-escalation-cached
  [client pkg-key prompt]
  (let [canonical {:op             :enrich-escalate
                   :prompt-version enrich-prompt-version
                   :model          doc-tr/escalation-model
                   :input          prompt}]
    (doc-cache/with-cache
      canonical
      #(genai/generate-content client doc-tr/escalation-model [{:role "user" :parts [{:text prompt}]}] nil)
      {:pkg-key pkg-key
       :valid?  (fn [resp]
                  (and (doc-cache/success-response? resp)
                       (not (string/blank? (doc-tr/extract-response-text resp)))))})))

;; Processes one batch response through: EDN parse -> hard deterministic verify -> Decisions QA gate.
;; On any failure, retries ONCE on `gemini-3.5-flash` with concrete error feedback.
;; If retry also fails, keeps any valid summary/pitfalls/verified snippets and records
;; the item in `dev/state/<pkg>/doc-review.edn` (deduplicated by `quarantine-review!`).
(defn- process-single-batch-result
  [client pkg-key item resp-map disc-meta]
  (let [{:keys [facade-ns joined-op stage0-meta triage-res schemas-map arities-text]} item
        cmd       (:cmd joined-op)
        resp-text (doc-tr/extract-response-text resp-map)
        parsed1   (parse-enrich-response resp-text)
        ver1      (when (:ok parsed1)
                    (verify-enrich-map {:facade-ns facade-ns :enrich-map (:data parsed1)}))
        cand1     (when ver1 (merge-verified-meta stage0-meta triage-res ver1))
        qa1       (when (and (:ok ver1) cand1)
                    (run-qa-gate client pkg-key (assoc item :disc-meta disc-meta) cand1))]
    (if (and (:ok parsed1) (:ok ver1) (:ok qa1))
      {:status  :ok
       :attempt 1
       :meta    cand1
       :qa      (:metrics qa1)}
      ;; Escalate once to gemini-2.5-flash with concrete feedback
      (let [fb      (pr-str (cond
                              (not (:ok parsed1)) {:stage :parse :error (:error parsed1)}
                              (not (:ok ver1))    {:stage :verify :errors (:errors ver1)}
                              :else               {:stage :qa :errors (:errors qa1)}))
            prompt2 (build-enrich-prompt {:joined-op    joined-op
                                          :stage0-meta  stage0-meta
                                          :schemas-map  schemas-map
                                          :arities-text arities-text
                                          :feedback     fb})
            resp2   (try (call-escalation-cached client pkg-key prompt2)
                         (catch Throwable e {:error (ex-message e)}))
            txt2    (doc-tr/extract-response-text resp2)
            parsed2 (if txt2 (parse-enrich-response txt2) {:ok false :error "empty escalation response"})
            ver2    (when (:ok parsed2)
                      (verify-enrich-map {:facade-ns facade-ns :enrich-map (:data parsed2)}))
            cand2   (when ver2 (merge-verified-meta stage0-meta triage-res ver2))
            qa2     (when (and ver2 cand2)
                      (run-qa-gate client pkg-key (assoc item :disc-meta disc-meta) cand2))]
        (if (and (:ok parsed2) (:ok ver2) (:ok qa2))
          {:status  :escalated-ok
           :attempt 2
           :meta    cand2
           :qa      (:metrics qa2)}
          (let [best-ver  (cond
                            (and ver2 (or (seq (:valid-examples ver2)) (seq (:valid-preferred ver2)))) ver2
                            ver1 ver1
                            ver2 ver2
                            :else nil)
                best-meta (if best-ver
                            (merge-verified-meta stage0-meta triage-res best-ver)
                            stage0-meta)]
            (doc-decisions/quarantine-review!
              pkg-key
              {:stage        :enrich
               :facade       (:facade cmd)
               :first-error  fb
               :second-error (when parsed2
                               (cond
                                 (not (:ok parsed2)) {:stage :parse :error (:error parsed2)}
                                 (not (:ok ver2))    {:stage :verify :errors (:errors ver2)}
                                 (not (:ok qa2))     {:stage :qa :errors (:errors qa2)}))})
            {:status :quarantined
             :attempt 2
             :meta   best-meta
             :qa     (:metrics qa2)}))))))

#!----------------------------------------------------------------------------------------------------------------------
#! Stage F — Top-Level Orchestrator

(defn enrich-and-emit!
  "Runs the Javadoc -> Clojure enrichment pipeline for `pkg-key`, emits discovery.edn
   and generated facade namespaces, and exports touched cache keys to dev/state/<pkg>/doc-cache.edn.

   Options:
     :mode              — :stage0 ($0 deterministic floor, default) or :full (Stages A–D)
     :prefer-enriched?  — true (default) replaces stubs/existing prose with enriched metadata;
                          false keeps existing hand-curated keys and fills missing keys (e.g. :examples-code)
     :translate-review? — when true (default), :review triage items are also sent to Stage 2 batch
     :skip-verify?      — passed to facade/emit-package-facades!
     :poll-opts         — passed to doc.batch/run-inline-batch!
     :client            — optional com.google.genai.Client"
  [pkg-key & [{:keys [mode prefer-enriched? translate-review? skip-verify? poll-opts client]
               :or   {mode              :stage0
                      prefer-enriched?  true
                      translate-review? true
                      skip-verify?      false}}]]
  (let [touched (atom #{})]
    (doc-cache/with-key-tracking touched
      (let [pkg     (p/as-pkg pkg-key)
            joined  (join-op-javadocs pkg-key)
            gen-fac (filter #(get % :generated? true) (:facades pkg))
            cli     (when (= mode :full) (or client (genai/client)))
            enriched-by-facade (atom {})
            disc-by-facade     (atom {})
            batch-items        (atom [])
            stats              (atom {:stage0 0 :clean-only 0 :translate 0 :review 0
                                      :ok 0 :escalated-ok 0 :quarantined 0
                                      :batch-state nil :unmatched []})]
        ;; Stages A–C per facade; collect Stage D batch items across all facades in pkg
        (doseq [{:keys [facade-ns] :as entry} gen-fac]
          (let [{:keys [matched unmatched]} (get-in joined [:facades facade-ns])
                all-ops (concat matched unmatched)
                _       (swap! stats update :unmatched into (map :facade unmatched))
                disc-f  (emit-disc/discovery-file pkg facade-ns)
                disc-m  (when (.exists disc-f)
                          (try (edn/read-string (slurp disc-f)) (catch Exception _ nil)))
                _       (swap! disc-by-facade assoc facade-ns disc-m)
                stage0s (into {} (map (fn [jop] [(:facade jop) (stage0-clean-op jop)]) all-ops))
                _       (swap! stats update :stage0 + (count stage0s))]
            (if (= mode :stage0)
              (swap! enriched-by-facade assoc facade-ns stage0s)
              ;; Stage C: triage every op
              (let [triaged (mapv (fn [jop]
                                    (let [tr (triage-op cli pkg-key jop)
                                          rt (:route tr)]
                                      (swap! stats update rt (fnil inc 0))
                                      {:jop jop
                                       :tr  tr
                                       :s0  (get stage0s (:facade jop))}))
                                  all-ops)
                    queue?  (fn [{:keys [tr]}]
                              (or (= :translate (:route tr))
                                  (= "stub_or_missing" (:doc-quality tr))
                                  (and translate-review? (= :review (:route tr)))))
                    clean-only (remove queue? triaged)
                    to-enrich  (filter queue? triaged)
                    ;; Clean-only ops get Stage 0 + triage :semantics directly
                    fac-meta   (into {}
                                     (map (fn [{:keys [jop tr s0]}]
                                            [(:facade jop)
                                             (compact-map (merge s0
                                                                 (when (:semantics tr)
                                                                   {:semantics (:semantics tr)})))]))
                                     clean-only)]
                (swap! enriched-by-facade assoc facade-ns fac-meta)
                (doseq [{:keys [jop tr s0]} to-enrich]
                  (let [schemas-map  (expand-op-schemas jop)
                        arities-text (render-arities-text (:cmd jop) s0 disc-m)
                        prompt       (build-enrich-prompt {:joined-op    jop
                                                           :stage0-meta  s0
                                                           :schemas-map  schemas-map
                                                           :arities-text arities-text})
                        canonical    {:op             :generate-content
                                      :prompt-version enrich-prompt-version
                                      :model          doc-batch/default-model
                                      :config         nil
                                      :input          prompt}
                        ck           (doc-cache/cache-key canonical)]
                    (swap! batch-items conj
                           {:facade-ns    facade-ns
                            :joined-op    jop
                            :stage0-meta  s0
                            :triage-res   tr
                            :schemas-map  schemas-map
                            :arities-text arities-text
                            :prompt       prompt
                            :cache-key    ck})))))))
        ;; Stage D: single inline batch across all queued ops in the package.
        ;; Hoisted outside the per-facade loop so multi-facade packages (storage, iam-policy, run)
        ;; submit ONE batch job instead of N sequential queue waits.
        ;; `:contents` is explicitly wrapped as a Content vector because InlinedRequest/from-edn
        ;; coerces a bare String as a sequence of Characters into empty Content objects.
        (when (and (= mode :full) (seq @batch-items))
          (let [items     @batch-items
                reqs      (mapv (fn [{:keys [prompt cache-key joined-op]}]
                                  {:op        :generate-content
                                   :contents  [{:role "user" :parts [{:text prompt}]}]
                                   :cache-key cache-key
                                   :metadata  {:facade (str (:facade joined-op))}})
                                items)
                batch-res (doc-batch/run-inline-batch!
                            cli
                            (compact-map {:model          doc-batch/default-model
                                          :prompt-version enrich-prompt-version
                                          :pkg-key        pkg-key
                                          :requests       reqs
                                          :poll-opts      poll-opts}))]
            (swap! stats assoc :batch-state (:state batch-res))
            (when (:timeout batch-res)
              (throw (ex-info (str "Batch timed out while still " (:state batch-res)
                                   " for " pkg-key)
                              {:pkg-key    pkg-key
                               :batch-name (get-in batch-res [:job :name])
                               :state      (:state batch-res)})))
            (doseq [item items]
              (let [ck        (:cache-key item)
                    facade-ns (:facade-ns item)
                    disc-m    (get @disc-by-facade facade-ns)
                    op-sym    (:facade (:joined-op item))
                    resp      (get-in batch-res [:results ck])]
                (if (nil? resp)
                  (do
                    (doc-decisions/quarantine-review!
                      pkg-key
                      {:stage  :batch-missing
                       :facade op-sym
                       :error  (filterv #(= ck (:cache-key %)) (:errors batch-res))})
                    (swap! stats update :quarantined inc)
                    (swap! enriched-by-facade assoc-in [facade-ns op-sym]
                           (compact-map (merge (:stage0-meta item)
                                               (when (:semantics (:triage-res item))
                                                 {:semantics (:semantics (:triage-res item))})))))
                  (let [out (process-single-batch-result cli pkg-key item resp disc-m)]
                    (swap! stats update (:status out) (fnil inc 0))
                    (swap! enriched-by-facade assoc-in [facade-ns op-sym] (:meta out))))))))
        ;; Stage F: emit discovery.edn + facades + seed export
        (let [disc-res (emit-disc/emit-discovery!
                         pkg-key
                         {:preserve-existing? true
                          :enriched-ops       @enriched-by-facade
                          :prefer-enriched?   prefer-enriched?})
              fac-res  (facade/emit-package-facades! pkg-key {:skip-verify? skip-verify?})
              seed-res (when (and (= mode :full) (seq @touched))
                         (doc-cache/export-seed! pkg-key @touched))]
          {:pkg-key   pkg-key
           :mode      mode
           :stats     @stats
           :discovery disc-res
           :facades   fac-res
           :seed      seed-res})))))
