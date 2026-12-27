(ns gcp.dev.doc.translate
  "Java-to-Clojure snippet translation using the cheapest-model ladder
   (Gemma 4 prototype -> gemini-3.5-flash-lite batch -> gemini-2.5-flash escalation)
   with edamame parse, symbol resolution, and dwim/_match-arity verification."
  (:require
    [clojure.string :as string]
    [edamame.core :as edamame]
    [gcp.dev.doc.cache :as cache]
    [gcp.dwim :as dwim]
    [gcp.genai :as genai]
    [gcp.global.discovery :as disc]))

;; Verified 2026-12 GenAI model ladder:
;; - `prototype-model`  (gemma-4-26b-a4b-it): local/direct prototyping only; emits
;;   {:thought true} parts and does NOT support batchGenerateContent.
;; - `batch-model`      (gemini-3.5-flash-lite): bulk inline Batch API (50% discount).
;; - `escalation-model` (gemini-3.5-flash): single retry on parse/verify/QA failure.
;; Note: gemini-2.5-flash and gemini-2.5-flash-lite return 404 NOT_FOUND for new users
;; and must NOT be used.
(def prototype-model "gemma-4-26b-a4b-it")
(def batch-model "gemini-3.5-flash-lite")
(def escalation-model "gemini-3.5-flash")

(defn extract-response-text
  "Extracts non-thought answer text from a GenerateContentResponse EDN map."
  [resp]
  (when (map? resp)
    (let [parts (get-in resp [:candidates 0 :content :parts])]
      (or (when (seq parts)
            (let [non-thought (filter #(and (string? (:text %)) (not (:thought %))) parts)]
              (when (seq non-thought)
                (string/join "" (map :text non-thought)))))
          (get-in resp [:content :text])
          (:text resp)))))

(defn extract-clojure-code
  "Extracts code from the first fenced ```clojure / ```clj / ``` block, or trims raw text."
  [text]
  (when (string? text)
    (if-let [[_ code] (re-find #"(?s)```(?:clojure|clj)?\s*\r?\n(.*?)```" text)]
      (string/trim code)
      (string/trim text))))

(defn parse-clojure-forms
  "Parses all Clojure forms from `code-str` using edamame.
   Returns {:ok true :forms [...]} or {:ok false :error message}."
  [code-str]
  (try
    (let [forms (edamame/parse-string-all
                  (or code-str "")
                  {:all          true
                   :read-cond    :allow
                   :features     #{:clj}
                   :auto-resolve identity})]
      {:ok true :forms (vec forms)})
    (catch Exception e
      {:ok false :error (or (ex-message e) (str e))})))

(defn- literal-form?
  [x]
  (cond
    (or (string? x) (number? x) (boolean? x) (nil? x) (keyword? x) (char? x)) true
    (vector? x) (every? literal-form? x)
    (set? x)    (every? literal-form? x)
    (map? x)    (every? (fn [[k v]] (and (literal-form? k) (literal-form? v))) x)
    (and (seq? x) (= 'quote (first x)) (= 2 (count x))) true
    :else false))

(defn- eval-literal
  [x]
  (if (and (seq? x) (= 'quote (first x)) (= 2 (count x)))
    (second x)
    x))

(defn- symbol-exists?
  [sym]
  (let [ns-name-str (namespace sym)]
    (or (some? (dwim/command-by-facade sym))
        (when-let [ns-obj (find-ns (symbol ns-name-str))]
          (contains? (ns-publics ns-obj) (symbol (name sym))))
        false)))

(defn- collect-call-forms
  [forms]
  (let [acc (atom [])]
    (letfn [(walk [x]
              (cond
                (seq? x) (do
                           (when (symbol? (first x))
                             (swap! acc conj x))
                           (doseq [item (rest x)]
                             (walk item)))
                (coll? x) (doseq [item (if (map? x) (mapcat identity x) x)]
                            (walk item))))]
      (doseq [f forms]
        (walk f))
      @acc)))

(defn verify-clojure-snippet
  "Verifies a Clojure snippet via:
     1. edamame parse
     2. symbol existence for gcp.<pkg>/* calls (matches pkg-ns if provided)
     3. disc/check dry-run arity validation for literal dwim calls
   Returns {:ok bool :forms [...] :checked [...] :errors [...]}."
  [{:keys [code pkg-ns]}]
  (let [{:keys [ok forms error]} (parse-clojure-forms code)]
    (if-not ok
      {:ok false :errors [{:stage :parse :message error}]}
      (let [target-ns (when pkg-ns (str pkg-ns))
            calls     (collect-call-forms forms)
            errors    (atom [])
            checked   (atom [])]
        (doseq [form calls]
          (let [op (first form)]
            (when-let [op-ns (namespace op)]
              (when (if target-ns
                      (= op-ns target-ns)
                      (string/starts-with? op-ns "gcp."))
                (let [exists? (symbol-exists? op)]
                  (if-not exists?
                    (swap! errors conj {:stage   :symbol
                                        :symbol  op
                                        :message (str "Unresolved facade symbol: " op)})
                    (when (and (some? (dwim/command-by-facade op))
                               (every? literal-form? (rest form)))
                      (let [args (mapv eval-literal (rest form))
                            res  (disc/check op args)]
                        (swap! checked conj {:symbol op :args args :ok (:ok res)})
                        (when-not (:ok res)
                          (swap! errors conj {:stage   :arity
                                              :symbol  op
                                              :args    args
                                              :message (:error res)}))))))))))
        {:ok      (empty? @errors)
         :forms   forms
         :checked @checked
         :errors  @errors}))))

(defn- build-translation-prompt
  [{:keys [java-snippet facade-sig schemas pkg-ns feedback]}]
  (str "Translate the following Java GCP client snippet into idiomatic Clojure using the provided facade signature and Malli schemas.\n"
       "Rules:\n"
       "- Use exact camelCase EDN map keys and enum strings from the schemas.\n"
       "- Omit optional keys you do not set rather than passing nil.\n"
       "- Avoid Java builders, setters, and try-with-resources when EDN/facade forms exist.\n"
       "- Output ONLY a single fenced ```clojure code block.\n"
       (when pkg-ns (str "- Target namespace: " pkg-ns "\n"))
       (when facade-sig (str "\nFacade signature:\n" facade-sig "\n"))
       (when schemas (str "\nSchemas:\n" (pr-str schemas) "\n"))
       "\nJava snippet:\n```java\n" java-snippet "\n```\n"
       (when feedback
         (str "\nPrevious attempt failed verification. Fix these errors:\n" feedback "\n"))))

(defn- call-generate-cached
  [client {:keys [model prompt-version config prompt pkg-key]}]
  (let [canonical {:op             :translate
                   :prompt-version prompt-version
                   :model          model
                   :config         config
                   :input          prompt}]
    (cache/with-cache
      canonical
      #(genai/generate-content client model prompt config)
      {:pkg-key pkg-key
       :valid?  (fn [resp]
                  (and (cache/success-response? resp)
                       (not (string/blank? (extract-response-text resp)))))})))

(defn translate-snippet
  "Translates a Java snippet to Clojure using the cached cheapest-model ladder.
   Runs `verify-clojure-snippet` on the result; retries once on failure with concrete
   error feedback (escalating to `escalation-model` when `:escalate? true`)."
  [client {:keys [java-snippet facade-sig schemas pkg-ns model config prompt-version pkg-key escalate?]
           :or   {model          batch-model
                  prompt-version "translate-v1"
                  escalate?      false}}]
  (let [prompt1 (build-translation-prompt {:java-snippet java-snippet
                                           :facade-sig   facade-sig
                                           :schemas      schemas
                                           :pkg-ns       pkg-ns})
        resp1   (call-generate-cached client {:model          model
                                              :prompt-version prompt-version
                                              :config         config
                                              :prompt         prompt1
                                              :pkg-key        pkg-key})
        code1   (extract-clojure-code (extract-response-text resp1))
        ver1    (verify-clojure-snippet {:code code1 :pkg-ns pkg-ns})]
    (if (:ok ver1)
      {:ok           true
       :code         code1
       :model        model
       :attempts     1
       :verification ver1
       :response     resp1}
      (let [model2   (if escalate? escalation-model model)
            feedback (pr-str (:errors ver1))
            prompt2  (build-translation-prompt {:java-snippet java-snippet
                                                :facade-sig   facade-sig
                                                :schemas      schemas
                                                :pkg-ns       pkg-ns
                                                :feedback     feedback})
            resp2    (call-generate-cached client {:model          model2
                                                   :prompt-version prompt-version
                                                   :config         config
                                                   :prompt         prompt2
                                                   :pkg-key        pkg-key})
            code2    (extract-clojure-code (extract-response-text resp2))
            ver2     (verify-clojure-snippet {:code code2 :pkg-ns pkg-ns})]
        {:ok           (:ok ver2)
         :code         code2
         :model        model2
         :attempts     2
         :verification ver2
         :response     resp2
         :first-errors (:errors ver1)}))))
