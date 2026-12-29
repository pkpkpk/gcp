(ns gcp.dev.toolchain.emit.facade
  "Full generated facade emitter with agent-first docstrings, :gcp.dev/facade-hash
   staleness tracking, and compile-time Preferred:/Examples: verification."
  (:require
    [clojure.edn :as edn]
    [clojure.java.io :as io]
    [clojure.string :as string]
    [gcp.dev.doc.clean :as doc-clean]
    [gcp.dev.doc.translate :as doc-tr]
    [gcp.dev.pkg :as p]
    [gcp.dev.util :as u]
    [gcp.dwim :as dwim]
    [gcp.global :as g]
    [gcp.global.discovery :as disc])
  (:import
    (java.io File)))

(def emitter-version "v2")

(defn clean-method [m]
  (-> (dissoc m :static? :private? :abstract? :beta? :parameter-mappings)
      (update :parameters (fn [ps] (mapv #(dissoc % :varArgs?) ps)))))

(defn client-methods
  "{methodName -> {parameters -> {:returnType, :doc, :parameters, :name}}"
  [client-fqcn]
  (let [{:keys [methods category]} (p/lookup-class client-fqcn)
        _ (assert (= :client category))
        _ (assert (not-empty methods))
        methods (map clean-method methods)]
    (reduce
      (fn [acc {:keys [name parameters] :as meth}]
        (assoc-in acc [name parameters] meth))
      (sorted-map)
      methods)))

(defn dwim-commands
  [ns-sym]
  (->> (ns-interns ns-sym)
       vals
       (filter #(-> % meta :gcp.dwim/command))
       (map deref)
       (sort-by (comp str :facade))))

(defn collect-facade-commands
  "Loads core namespace(s) for `facade-entry` (supporting both single :core-ns and
   multi-core :core-namespaces) and returns sorted defdwim command maps.
   For :core-namespaces entries, attaches ::core-alias and default :group (if absent)."
  ;; Single-core facades (e.g. gcp.storage) declare :core-ns -> aliased as `core`.
  ;; Multi-core facades (e.g. gcp.pubsub: TopicAdmin, SubscriptionAdmin, SchemaService)
  ;; declare :core-namespaces so each defdwim var dispatches through its own core alias
  ;; and exposes its own client var (topic-admin-client, etc.).
  [{:keys [core-ns core-namespaces]}]
  (cond
    (seq core-namespaces)
    (->> core-namespaces
         (mapcat (fn [{:keys [ns alias group]}]
                   (require ns)
                   (map (fn [cmd]
                          (cond-> (assoc cmd ::core-alias (or alias ns))
                            (and group (nil? (:group cmd))) (assoc :group group)))
                        (dwim-commands ns))))
         (sort-by (comp str :facade))
         vec)

    core-ns
    (do
      (require core-ns)
      (vec (dwim-commands core-ns)))

    :else []))

(defn facade-hash
  "Computes a deterministic hash over emitter version, facade namespace,
   command structural metadata/arities, and discovery metadata."
  [{:keys [facade-ns commands disc-meta]}]
  (u/hasch
    {:emitter-version emitter-version
     :facade-ns       (str facade-ns)
     :commands        (mapv (fn [cmd]
                              (select-keys cmd [:cmd :facade :impl :arities
                                                :returns :semantics :group
                                                :return-tag :aliases :java/method]))
                            (sort-by (comp str :facade) commands))
     :disc-meta       disc-meta}))

(defn facade-stale?
  "Returns true when the facade namespace cannot be loaded or its :gcp.dev/facade-hash
   differs from `expected-hash`. Auto-requires unloaded facade namespaces."
  [facade-ns expected-hash]
  (let [sym    (if (symbol? facade-ns) facade-ns (symbol (str facade-ns)))
        _      (when-not (find-ns sym)
                 (try (require sym) (catch Throwable _ nil)))
        ns-obj (find-ns sym)]
    (not= expected-hash (:gcp.dev/facade-hash (some-> ns-obj meta)))))

#!----------------------------------------------------------------------------------------------------------------------
#! Schema / Arity Helpers

(defn- schema->label [t]
  (cond
    (#{:string 'string?} t) ":string"
    (#{:int 'int? 'integer?} t) ":int"
    (#{:boolean 'boolean?} t) ":boolean"
    (#{:double 'double?} t) ":double"
    (#{:float 'float?} t) ":float"
    (#{:long 'long?} t) ":long"
    (#{:any 'any?} t) ":any"
    (#{:nil 'nil?} t) "nil"
    (vector? t)
    (case (first t)
      :or         (string/join " | " (map schema->label (rest t)))
      :and        (string/join " & " (map schema->label (rest t)))
      :maybe      (if (second t)
                    (schema->label (second t))
                    ":any")
      :sequential (let [elem (if (and (<= 3 (count t)) (map? (second t)))
                               (nth t 2)
                               (second t))]
                    (if elem
                      (str "[" (schema->label elem) " ...]")
                      "[]"))
      :vector     (let [elem (if (and (<= 3 (count t)) (map? (second t)))
                               (nth t 2)
                               (second t))]
                    (if elem
                      (str "[" (schema->label elem) " ...]")
                      "[]"))
      :set        (let [elem (if (and (<= 3 (count t)) (map? (second t)))
                               (nth t 2)
                               (second t))]
                    (if elem
                      (str "#{" (schema->label elem) "}")
                      "#{}"))
      :map        ":map"
      :map-of     (if (<= 4 (count t))
                    (str "{" (schema->label (nth t 2))
                         " " (schema->label (nth t 3)) "}")
                    ":map")
      :tuple      (str "[" (string/join ", " (map schema->label (rest t))) "]")
      :ref        (if (second t)
                    (schema->label (second t))
                    "[:ref]")
      :enum       (string/join " | " (map pr-str (rest t)))
      (if (and (= 2 (count t)) (map? (second t)))
        (schema->label (first t))
        (pr-str t)))
    (keyword? t) (pr-str t)
    (symbol? t)  (str t)
    :else        (pr-str t)))

(defn- short-type-tag
  [schema-label]
  (cond
    (string/includes? schema-label "string") "string"
    (string/starts-with? schema-label ":")   (let [raw (subs schema-label 1)
                                                   slash (string/index-of raw "/")]
                                               (if slash (subs raw (inc slash)) raw))
    :else                                    "alt"))

(defn- parse-catn-entries
  [x]
  (when (and (vector? x) (= :catn (first x)))
    (mapv (fn [entry]
            (when (and (vector? entry)
                       (= 2 (count entry))
                       (keyword? (first entry)))
              {:param  (name (first entry))
               :raw    (second entry)
               :schema (schema->label (second entry))}))
          (rest x))))

(defn- extract-arity-branches
  "Returns a vector of branch param vectors for a single arity schema."
  [schema]
  (cond
    (and (vector? schema) (= :altn (first schema)))
    (->> (rest schema)
         (mapcat (fn [child]
                   (let [branch (if (and (vector? child)
                                         (= 2 (count child))
                                         (keyword? (first child)))
                                  (second child)
                                  child)]
                     (extract-arity-branches branch))))
         vec)

    (and (vector? schema) (= :catn (first schema)))
    [(vec (remove nil? (parse-catn-entries schema)))]

    (and (vector? schema) (= :cat (first schema)) (= 1 (count schema)))
    [[]]

    (nil? schema)
    [[]]

    :else
    [[]]))

(defn- analyze-param-schemas
  "Collects parameter -> frequency map of schema labels across all arity branches.
   Identifies the primary (most frequent) schema per param and any conflicting schemas."
  [all-branches]
  (let [counts (reduce (fn [acc branch]
                         (reduce (fn [m {:keys [param schema raw]}]
                                   (update-in m [param schema] (fnil (fn [e] (update e :count inc))
                                                                     {:count 0 :raw raw})))
                                 acc
                                 branch))
                       (sorted-map)
                       all-branches)]
    (into (sorted-map)
          (map (fn [[param by-schema]]
                 (let [sorted   (sort-by (comp - :count val) by-schema)
                       [primary-label primary-info] (first sorted)
                       conflicts (mapv (fn [[lbl info]]
                                         {:schema lbl
                                          :raw    (:raw info)
                                          :tag    (short-type-tag lbl)})
                                       (rest sorted))]
                   [param {:primary   primary-label
                           :raw       (:raw primary-info)
                           :conflicts conflicts}])))
          counts)))

(defn- compact-expanded-type
  [t]
  (cond
    (map? t)
    (cond
      (:enum t) (str "enum " (string/join " | " (map pr-str (:enum t))))
      (:ref t)  (pr-str (:ref t))
      :else     (pr-str t))

    (vector? t)
    (case (first t)
      :or  (string/join " | " (map compact-expanded-type (rest t)))
      :and (string/join " & " (map compact-expanded-type (rest t)))
      (:vector :sequential) (str "[" (first t) " " (compact-expanded-type (second t)) "]")
      :set (str "#{" (compact-expanded-type (second t)) "}")
      :map-of (str "{map-of " (compact-expanded-type (second t)) " " (compact-expanded-type (nth t 2)) "}")
      (pr-str t))

    :else (pr-str t)))

(defn- schema-doc-line
  [raw-schema]
  (when (keyword? raw-schema)
    (when-let [props (try (g/properties raw-schema) (catch Exception _ nil))]
      (some-> (or (:doc props) (:getter-doc props))
              doc-clean/clean-javadoc
              :text
              (string/replace #"^```\s*" "")
              (string/replace #"\s*```$" "")
              string/trim
              doc-clean/first-sentence))))

(defn- option-schema?
  [param raw-schema]
  (and (keyword? raw-schema)
       (or (= param "opts")
           (string/ends-with? (name raw-schema) "Option")
           (string/ends-with? (name raw-schema) "Options"))))

(defn- format-opts-expansion
  [raw-schema indent]
  (when-let [expanded (try (disc/expand-schema raw-schema {:depth 1}) (catch Exception _ nil))]
    (when (and (map? expanded) (not (:ref expanded)) (not (:enum expanded)) (seq expanded))
      (let [max-k (apply max (map (comp count pr-str key) expanded))]
        (mapv (fn [[k {:keys [type required doc]}]]
                (let [ks   (pr-str k)
                      pad  (apply str (repeat (- max-k (count ks)) \space))
                      req  (if required "(req)" "(opt)")
                      ts   (compact-expanded-type type)
                      dstr (when-let [s (some-> doc doc-clean/clean-javadoc :text doc-clean/first-sentence)]
                             (str " — " s))]
                  (str indent ks pad " " ts " " req dstr)))
              expanded)))))

(defn- format-cmd-inline-keys
  [cmd-kw]
  (when-let [expanded (try (disc/expand-schema cmd-kw {:depth 1}) (catch Exception _ nil))]
    (when (and (map? expanded) (not (:ref expanded)) (not (:enum expanded)) (seq expanded))
      (str "{"
           (string/join ", "
                        (map (fn [[k {:keys [type required]}]]
                               (str (pr-str k) " " (compact-expanded-type type)
                                    (if required " (req)" " (opt)")))
                             expanded))
           "}"))))

(defn- format-semantics
  [semantics]
  (when (seq semantics)
    (let [label {:sync        "Sync/Blocking"
                 :blocking    "Sync/Blocking"
                 :lazy        "Lazy seq"
                 :async       "Async"
                 :streaming   "Streaming"
                 :pure-local  "Pure local"
                 :read-only   "Read-only"
                 :write       "Create/Write"
                 :create      "Create/Write"
                 :update      "Update/Mutate"
                 :destructive "Destructive"
                 :admin-iam   "Admin/IAM"}
          ordered [:sync :blocking :lazy :async :streaming :pure-local
                   :read-only :create :write :update :destructive :admin-iam]
          picked  (->> ordered
                       (filter semantics)
                       (map label)
                       distinct)]
      (when (seq picked)
        (string/join " · " picked)))))

(defn- format-returns
  [ret]
  (let [c (g/normalize-return-contract ret)]
    (cond
      (nil? c) nil
      (map? c)
      (let [{:keys [schema nullable? collection future metadata handle class doc]} c
            base (cond
                   (= :operation-future future)
                   (str "wrapped OperationFuture (@fut -> "
                        (if (= :nil schema) "nil" (pr-str schema))
                        (when metadata
                          (str "; g/operation-metadata -> " (pr-str metadata)))
                        ")")

                   (= :completable-future future)
                   (str "CompletableFuture of " (pr-str schema))

                   handle
                   (str "handle " (or class "Object"))

                   collection
                   (str (name collection) " of " (pr-str schema))

                   (= :nil schema)
                   "nil"

                   schema
                   (pr-str schema)

                   :else
                   "any")]
        (str base
             (when nullable? " or nil")
             (when doc (str " — " doc))
             "."))
      :else (pr-str ret))))

(defn- collect-schema-keys-from-cmd
  [cmd]
  (let [ar-keys (->> (:arities cmd)
                     vals
                     (mapcat extract-arity-branches)
                     (mapcat identity)
                     (keep (fn [{:keys [raw]}]
                             (when (and (keyword? raw) (namespace raw))
                               raw))))
        r       (some-> (:returns cmd) g/normalize-return-contract)
        ret-ks  (when (map? r)
                  (cond-> []
                    (and (keyword? (:schema r)) (namespace (:schema r))) (conj (:schema r))
                    (and (keyword? (:metadata r)) (namespace (:metadata r))) (conj (:metadata r))))]
    (into (sorted-set)
          (cond-> (into (set ar-keys) ret-ks)
            (and (keyword? (:cmd cmd)) (namespace (:cmd cmd))) (conj (:cmd cmd))))))

(defn- extract-preferred-lines
  [facade op-meta cmd-kw]
  (let [raw (:preferred op-meta)]
    (cond
      (seq raw)
      (mapv #(if (string? %) % (pr-str %)) raw)

      (keyword? cmd-kw)
      (when-let [tmpl (try (disc/schema-template cmd-kw) (catch Exception _ nil))]
        (when (and (map? tmpl)
                   (:ok (try (disc/check facade [tmpl]) (catch Exception _ nil))))
          [(str "(" facade " " (pr-str tmpl) ")")]))

      :else nil)))

;; Prefixes every non-blank line with `prefix` so multi-line Preferred:/Examples:
;; blocks remain strictly indented under their section heading and cannot prematurely
;; terminate `extract-section-body` during docstring verification.
(defn- indent-block
  [prefix s]
  (->> (string/split-lines (str s))
       (map #(if (string/blank? %) "" (str prefix %)))
       (string/join "\n")))

(defn compose-docstring
  "Composes the canonical agent-first docstring (§3.2) for a defdwim command.
   Optional sections are omitted when absent."
  [cmd op-meta disc-meta]
  (let [facade      (:facade cmd)
        facade-ns   (namespace facade)
        op-name     (name facade)
        cmd-kw      (:cmd cmd)
        summary     (or (:summary op-meta)
                        (str "Invokes " facade "."))
        semantics   (format-semantics (or (:semantics op-meta) (:semantics cmd)))
        preferred   (extract-preferred-lines facade op-meta cmd-kw)
        pitfalls    (:pitfalls op-meta)
        arities     (:arities cmd)
        sorted-ar   (sort-by key arities)
        all-br      (mapcat (comp extract-arity-branches val) sorted-ar)
        param-info  (analyze-param-schemas all-br)
        returns-str (format-returns (or (:returns op-meta) (:returns cmd)))
        examples    (:examples-code op-meta)
        schema-kws  (collect-schema-keys-from-cmd cmd)
        guides      (:guides op-meta)
        ex-ids      (:examples op-meta)
        related     (:related-ops op-meta)
        dk-q        (:dk-query op-meta)
        dk-filter   (:dk-filter disc-meta)
        dk-kws      (:dk-keywords op-meta)
        urls        (:urls op-meta)

        arity-lines
        (when (seq sorted-ar)
          (into ["Arities:"]
                (mapcat (fn [[cnt schema]]
                          (let [header (case cnt
                                         0 "  0 args:"
                                         1 "  1 arg:"
                                         (str "  " cnt " args:"))
                                branches (extract-arity-branches schema)]
                            (cons header
                                  (map (fn [params]
                                         (if (empty? params)
                                           (str "    (" facade ")")
                                           (let [tokens (map (fn [{:keys [param schema]}]
                                                               (let [{:keys [primary]} (get param-info param)]
                                                                 (if (= schema primary)
                                                                   (str "<" param ">")
                                                                   (str "<" param ":" (short-type-tag schema) ">"))))
                                                             params)]
                                             (str "    (" facade " " (string/join " " tokens) ")"))))
                                       branches))))
                        sorted-ar)))

        param-lines
        (when (seq param-info)
          (let [labels   (mapv #(str "<" % ">") (keys param-info))
                max-lbl  (apply max (map count labels))
                body     (mapcat (fn [[param {:keys [primary raw conflicts]}]]
                                   (let [lbl    (str "<" param ">")
                                         pad    (apply str (repeat (- max-lbl (count lbl)) \space))
                                         is-cmd (and (= param "cmd") (keyword? raw))
                                         inline (when is-cmd (format-cmd-inline-keys raw))
                                         doc-s  (when-not is-cmd (schema-doc-line raw))
                                         main   (str "  " lbl pad " " primary
                                                     (cond
                                                       inline (str " — " inline)
                                                       doc-s  (str " — " doc-s)
                                                       :else  ""))
                                         conf-l (map (fn [{:keys [schema raw tag]}]
                                                       (let [cdoc (schema-doc-line raw)]
                                                         (str "  " (apply str (repeat (+ max-lbl 1) \space))
                                                              "(in branches marked <" param ":" tag ">: "
                                                              schema (when cdoc (str " — " cdoc)) ")")))
                                                     conflicts)
                                         opt-l  (when (and (not is-cmd) (option-schema? param raw))
                                                  (when-let [lines (format-opts-expansion raw
                                                                                          (str "  " (apply str (repeat (+ max-lbl 3) \space))))]
                                                    lines))]
                                     (concat [main] conf-l opt-l)))
                                 param-info)]
            (into ["Parameters:"] body)))

        see-lines
        (cond-> ["See Also:"
                 (str "  Validate:     (" facade-ns "/discover :validate '" op-name " [...])")]
          (seq schema-kws)
          (into (cons (str "  Schemas:      (" facade-ns "/discover :schema " (pr-str (first schema-kws)) " {:depth 2})")
                      (concat
                        (map #(str "                (" facade-ns "/discover :schema " (pr-str %) " {:depth 2})")
                             (rest schema-kws))
                        (when (keyword? cmd-kw)
                          [(str "                (gcp.global/get-schema " (pr-str cmd-kw) ")")
                           (str "                (gcp.global/explain " (pr-str cmd-kw) " <args>)")]))))
          (seq guides)
          (into (map #(str "  Guide:        (" facade-ns "/discover :guide " (pr-str %) ")") guides))
          (seq ex-ids)
          (conj (str "  Examples:     (" facade-ns "/discover :examples '" op-name ")"))
          (seq related)
          (conj (str "  Related ops:  " (string/join ", " (map #(if (symbol? %) (name %) (str %)) related))))
          (and (or dk-q dk-filter) (not= facade-ns "gcp.developer-knowledge"))
          (into ["  Dev Knowledge API (if gcp/developer-knowledge is on classpath):"
                 (str "                (gcp.developer-knowledge/search-document-chunks"
                      "\n                  {:query " (pr-str (or dk-q (str op-name)))
                      (when dk-filter (str "\n                   :filter " (pr-str dk-filter)))
                      "})")])
          (seq dk-kws)
          (conj (str "  Keywords:     " (string/join ", " (map pr-str dk-kws))))
          (seq urls)
          (into (cons (str "  Docs:         " (first urls))
                      (map #(str "                " %) (rest urls)))))

        sections
        (cond-> [summary]
          semantics      (conj (str "Semantics: " semantics))
          (seq preferred) (conj (string/join "\n" (cons "Preferred:" (map #(indent-block "  " %) preferred))))
          (seq pitfalls) (conj (string/join "\n" (cons "Pitfalls:" (map #(str "  - " %) pitfalls))))
          (seq arity-lines) (conj (string/join "\n" arity-lines))
          (seq param-lines) (conj (string/join "\n" param-lines))
          returns-str    (conj (str "Returns:\n  " returns-str))
          (seq examples) (conj (string/join "\n" (cons "Examples:" (map #(indent-block "  " %) examples))))
          true           (conj (string/join "\n" see-lines)))]
    (string/join "\n\n" sections)))

#!----------------------------------------------------------------------------------------------------------------------
#! Docstring Verification

(defn- extract-section-body
  [docstring heading]
  (let [pat (re-pattern (str "(?s)(?:^|\\n)" heading ":\\n(.*?)(?=\\n[A-Z][A-Za-z ]*:\\n|\\z)"))]
    (some-> (re-find pat docstring) second)))

(defn extract-docstring-snippets
  "Extracts Clojure code snippets from the Preferred: and Examples: sections of a docstring."
  [docstring]
  (when (string? docstring)
    (->> ["Preferred" "Examples"]
         (keep #(extract-section-body docstring %))
         (string/join "\n\n"))))

(defn verify-docstring-examples!
  "Parses and verifies every Clojure expression in Preferred: and Examples: via
   gcp.dev.doc.translate/verify-clojure-snippet. Throws ex-info on failure."
  [facade-ns docstring]
  (let [snippet (extract-docstring-snippets docstring)]
    (when (and snippet (not (string/blank? snippet)))
      (let [res (doc-tr/verify-clojure-snippet {:code snippet :pkg-ns (str facade-ns)})]
        (when-not (:ok res)
          (throw (ex-info (str "Docstring verification failed for " facade-ns)
                          {:facade-ns facade-ns
                           :errors    (:errors res)
                           :snippet   snippet})))
        res))))

#!----------------------------------------------------------------------------------------------------------------------
#! Full Facade Renderer & Emitter

(defn- format-edn-string
  [s]
  (let [lines (string/split-lines s)]
    (if (= 1 (count lines))
      (pr-str s)
      (str "\""
           (->> lines
                (map (fn [line]
                       (-> line
                           (string/replace "\\" "\\\\")
                           (string/replace "\"" "\\\""))))
                (string/join "\n"))
           "\""))))

(defn- sanitize-param-sym
  [raw idx used]
  (let [base (-> (if (or (keyword? raw) (symbol? raw)) (name raw) (str raw))
                 (string/replace #"[^a-zA-Z0-9_-]" "")
                 (string/replace #"^-+" ""))
        cand (if (or (string/blank? base)
                     (Character/isDigit (.charAt ^String base 0))
                     (contains? used base))
               (str "arg" idx)
               base)]
    (if (contains? used cand)
      (recur (str cand "_" idx) (inc idx) used)
      cand)))

(defn- arity-param-syms
  [arity schema reserved]
  (if (zero? arity)
    []
    (let [first-branch (first (extract-arity-branches schema))]
      (loop [i 0 used reserved acc []]
        (if (= i arity)
          acc
          (let [raw (or (:param (nth first-branch i nil)) (str "arg" i))
                sym (sanitize-param-sym raw i used)]
            (recur (inc i) (conj used sym) (conj acc sym))))))))

(defn- render-defn
  [cmd op-meta disc-meta]
  (let [facade      (:facade cmd)
        op-name     (name facade)
        impl-name   (name (:impl cmd))
        cmd-kw      (:cmd cmd)
        cmd-var     (str (name cmd-kw) "-command")
        core-alias  (or (::core-alias cmd) 'core)
        ret-tag     (:return-tag cmd)
        aliases     (:aliases cmd)
        doc-str     (compose-docstring cmd op-meta disc-meta)
        sym-header  (if ret-tag
                      (str "^" ret-tag " " op-name)
                      op-name)
        reserved    (set ["g" "core" (str core-alias) "discovery" "manifest"])
        sorted-ar   (sort-by key (:arities cmd))
        arity-forms (for [[arity schema] sorted-ar
                          :let [psyms (arity-param-syms arity schema reserved)
                                pvec  (string/join " " psyms)]]
                      (str "  ([" pvec "]\n"
                           "   (g/check-return! (:returns " core-alias "/" cmd-var ")\n"
                           "                    (" core-alias "/execute! (" core-alias "/" impl-name " [" pvec "]))))"))
        alias-defs  (when (seq aliases)
                      (str "\n\n"
                           (string/join "\n"
                                        (map #(str "(def " % " " op-name ")")
                                             aliases))))]
    {:doc  doc-str
     :code (str "(defn " sym-header "\n"
                "  " (format-edn-string doc-str) "\n"
                "  {:gcp/cmd " (pr-str cmd-kw) "}\n"
                (string/join "\n" arity-forms) ")"
                alias-defs)}))

(defn render-facade-clj
  "Renders a complete generated facade Clojure namespace string from core.clj defdwim
   commands and optional discovery.edn metadata.

   Options:
     :facade-ns       — symbol (e.g. 'gcp.developer-knowledge)
     :core-ns         — symbol (e.g. 'gcp.developer-knowledge.core)
     :core-namespaces — optional vector of {:ns :alias :client-def :client-fqcn :group}
                        for multi-core facades (e.g. gcp.pubsub)
     :commands        — seq of defdwim command maps
     :disc-meta       — optional discovery.edn map
     :skip-verify?    — when true, skip edamame/arity docstring verification"
  [{:keys [facade-ns core-ns core-namespaces commands disc-meta skip-verify?]
    :or   {skip-verify? false}}]
  (let [cmds    (vec (sort-by (comp str :facade) commands))
        ops-m   (or (:ops disc-meta) {})
        h       (facade-hash {:facade-ns facade-ns
                              :commands  cmds
                              :disc-meta disc-meta})
        by-grp  (group-by (fn [cmd]
                            (or (get-in ops-m [(:facade cmd) :group])
                                (:group cmd)
                                :operations))
                          cmds)
        grp-ord (into []
                      (distinct)
                      (concat (map :id (:groups disc-meta))
                              (sort (keys by-grp))))
        rendered-groups
        (for [g-id grp-ord
              :let [g-cmds (get by-grp g-id)]
              :when (seq g-cmds)]
          (let [g-info (first (filter #(= g-id (:id %)) (:groups disc-meta)))
                header (str "#!----------------------------------------------------------------------------------------------------------------------\n"
                            "#! " (string/upper-case (name g-id))
                            (when-let [u (:url g-info)] (str " " u)))
                defs   (map (fn [cmd]
                              (let [op-meta (get ops-m (:facade cmd))
                                    {:keys [doc code]} (render-defn cmd op-meta disc-meta)]
                                (when-not skip-verify?
                                  (verify-docstring-examples! facade-ns doc))
                                code))
                            g-cmds)]
            (string/join "\n\n" (cons header defs))))
        core-pub   (set (keys (ns-publics 'clojure.core)))
        op-syms    (into #{}
                         (mapcat (fn [cmd]
                                   (cons (symbol (name (:facade cmd)))
                                         (or (:aliases cmd) []))))
                         cmds)
        excludes   (vec (sort (filter core-pub op-syms)))
        req-lines  (if (seq core-namespaces)
                     (sort (map (fn [{:keys [ns alias]}]
                                  (str "   [" ns " :as " (or alias ns) "]"))
                                core-namespaces))
                     [(str "   [" core-ns " :as core]")])
        client-defs (if (seq core-namespaces)
                      (keep (fn [{:keys [alias client-def ns]}]
                              (when client-def
                                (str "(def " client-def " " (or alias ns) "/client)")))
                            core-namespaces)
                      ["(def client core/client)"])
        code
        (str ";; THIS FILE IS GENERATED; DO NOT EDIT\n"
             "(ns " facade-ns "\n"
             "  {:gcp.dev/facade-hash " (pr-str h) "}\n"
             (when (seq excludes)
               (str "  (:refer-clojure :exclude [" (string/join " " excludes) "])\n"))
             "  (:require\n"
             (string/join "\n"
                          (concat req-lines
                                  ["   [gcp.global :as g]"
                                   "   [gcp.global.discovery :as discovery]"
                                   "   [gcp.global.manifest :as manifest]))"]))
             "\n\n"
             (when (seq client-defs)
               (str (string/join "\n\n" client-defs) "\n\n"))
             "(defn discover\n"
             "  \"Unified discovery & validation entry point for " facade-ns ".\"\n"
             "  ([] (discovery/discover '" facade-ns "))\n"
             "  ([action & args] (apply discovery/discover '" facade-ns " action args)))\n\n"
             "(defn build-info\n"
             "  \"Returns build and SDK version metadata for " facade-ns ".\"\n"
             "  []\n"
             "  (manifest/build-info '" facade-ns "))\n\n"
             (string/join "\n\n" rendered-groups)
             "\n")]
    {:code      code
     :hash      h
     :ops-count (count cmds)}))

(defn emit-facade!
  "Loads core namespace(s) (supporting :core-ns or :core-namespaces), collects defdwim
   commands, renders the full facade with agent-first docstrings, verifies
   Preferred:/Examples: blocks, and writes `target-file`."
  [{:keys [facade-ns core-ns core-namespaces target-file disc-meta skip-verify?] :as spec}]
  (let [cmds (collect-facade-commands spec)
        {:keys [code hash ops-count]} (render-facade-clj {:facade-ns       facade-ns
                                                          :core-ns         core-ns
                                                          :core-namespaces core-namespaces
                                                          :commands        cmds
                                                          :disc-meta       disc-meta
                                                          :skip-verify?    skip-verify?})
        ^File f (io/file target-file)]
    (io/make-parents f)
    (spit f code)
    {:file      f
     :hash      hash
     :ops-count ops-count}))

(defn ^File facade-target-file
  "Resolves the generated facade source file under (:package-root pkg)/src/main/."
  [pkg facade-ns]
  (io/file (:package-root pkg)
           "src/main"
           (str (string/replace (string/replace (name facade-ns) "-" "_") "." "/") ".clj")))

(defn ^File facade-discovery-file
  "Resolves the discovery.edn resource file under (:package-root pkg)/resources/."
  [pkg facade-ns]
  (io/file (:package-root pkg)
           "resources"
           (str (string/replace (name facade-ns) "." "/") "/discovery.edn")))

(defn- read-discovery-edn
  [^File f]
  (when (.exists f)
    (edn/read-string (slurp f))))

(defn emit-package-facades!
  "Iterates over (:facades (p/as-pkg pkg-key)), skipping entries with {:generated? false},
   loads each facade's discovery.edn if present, and emits the facade."
  [pkg-key & [{:keys [skip-verify?] :or {skip-verify? false}}]]
  (let [pkg     (p/as-pkg pkg-key)
        facades (:facades pkg)]
    (assert (seq facades) (str "No :facades declared on package " pkg-key))
    (vec
      (for [{:keys [facade-ns core-ns core-namespaces generated?] :or {generated? true}} facades
            :when generated?
            :let [disc-meta   (read-discovery-edn (facade-discovery-file pkg facade-ns))
                  target-file (facade-target-file pkg facade-ns)]]
        (emit-facade! {:facade-ns       facade-ns
                       :core-ns         core-ns
                       :core-namespaces core-namespaces
                       :target-file     target-file
                       :disc-meta       disc-meta
                       :skip-verify?    skip-verify?})))))

(defn package-facades-stale?
  "Returns a map of {facade-ns stale?} for every generated facade declared in (:facades pkg),
   or false when none are stale."
  [pkg-key]
  (let [pkg     (p/as-pkg pkg-key)
        facades (:facades pkg)
        checks  (into (sorted-map)
                      (for [{:keys [facade-ns generated?] :or {generated? true} :as entry} facades
                            :when generated?
                            :let [cmds      (collect-facade-commands entry)
                                  _         (try (require facade-ns :reload) (catch Throwable _ nil))
                                  disc-meta (read-discovery-edn (facade-discovery-file pkg facade-ns))
                                  expected  (facade-hash {:facade-ns facade-ns
                                                          :commands  cmds
                                                          :disc-meta disc-meta})]]
                        [facade-ns (facade-stale? facade-ns expected)]))]
    (if (some true? (vals checks))
      checks
      false)))

(def ^:private generated-header ";; THIS FILE IS GENERATED; DO NOT EDIT")

(defn- verify-cmd-contracts!
  [cmds client-fqcn fail!]
  (let [reg-map  (g/get-all-schemas)
        methods  (when client-fqcn
                   (try
                     (let [cls (Class/forName (str client-fqcn))]
                       (group-by #(.getName ^java.lang.reflect.Method %) (.getMethods cls)))
                     (catch Throwable _ nil)))]
    (doseq [cmd cmds
            :let [op-sym (symbol (name (:facade cmd)))
                  ret    (:returns cmd)]]
      (cond
        (nil? ret)
        (fail! :missing-returns {:op op-sym})

        (not (g/valid-return-contract? ret))
        (fail! :invalid-returns {:op op-sym :returns ret})

        :else
        (do
          ;; Verify every referenced namespaced schema keyword exists in g/*registry*
          (doseq [sk (collect-schema-keys-from-cmd cmd)]
            (when-not (contains? reg-map sk)
              (fail! :unresolved-contract-schema {:op op-sym :schema sk})))
          ;; Cross-check OperationFuture<Resp, Meta> generic return parameters when available
          (when (and (= :operation-future (:future ret)) methods)
            (let [jname (or (:java/method cmd)
                            (when-let [s (re-find #"^(.+)-async$" (name op-sym))]
                              (let [parts (string/split (second s) #"-")]
                                (str (first parts)
                                     (apply str (map string/capitalize (rest parts)))
                                     "Async"))))]
              (when-let [mths (when jname (get methods jname))]
                (when-let [pt (some (fn [^java.lang.reflect.Method m]
                                      (let [t (.getGenericReturnType m)]
                                        (when (and (instance? java.lang.reflect.ParameterizedType t)
                                                   (string/includes? (.getName ^Class (.getRawType ^java.lang.reflect.ParameterizedType t))
                                                                     "OperationFuture"))
                                          t)))
                                    mths)]
                  (let [targs     (.getActualTypeArguments ^java.lang.reflect.ParameterizedType pt)
                        resp-cls  (when (>= (count targs) 1) (str (aget targs 0)))
                        meta-cls  (when (>= (count targs) 2) (str (aget targs 1)))
                        empty-r?  (and resp-cls (string/includes? resp-cls "com.google.protobuf.Empty"))
                        meta-exp  (some-> meta-cls (string/split #"\.") last)]
                    (when (and empty-r? (not= :nil (:schema ret)))
                      (fail! :generic-param-mismatch {:op op-sym :expected :nil :actual (:schema ret) :java-resp resp-cls}))
                    (when (and (not empty-r?) (= :nil (:schema ret)))
                      (fail! :generic-param-mismatch {:op op-sym :expected-non-nil resp-cls :actual :nil}))
                    (when (and meta-exp (keyword? (:metadata ret))
                               (not= meta-exp (name (:metadata ret))))
                      (fail! :generic-param-mismatch {:op op-sym :expected-meta meta-exp :actual (:metadata ret)}))))))))))))

(defn- verify-single-generated-facade
  [pkg {:keys [facade-ns core-ns core-namespaces client-fqcn] :as entry} {:keys [delete-regen?]}]
  (let [fails       (atom [])
        fail!       (fn [check detail] (swap! fails conj {:facade facade-ns :check check :detail detail}))
        disc-file   (facade-discovery-file pkg facade-ns)
        target-file (facade-target-file pkg facade-ns)
        disc-meta   (when (.exists disc-file)
                      (try
                        (let [m (edn/read-string (slurp disc-file))]
                          (if (map? m) m (do (fail! :discovery-edn "not a map") nil)))
                        (catch Exception e
                          (fail! :discovery-edn (ex-message e))
                          nil)))]
    (when-not (.exists disc-file)
      (fail! :discovery-edn (str "missing " (.getPath disc-file))))
    (when delete-regen?
      (try
        (when (.exists target-file) (io/delete-file target-file))
        (let [e1 (emit-facade! {:facade-ns facade-ns :core-ns core-ns :core-namespaces core-namespaces :target-file target-file :disc-meta disc-meta})
              _  (io/delete-file target-file)
              e2 (emit-facade! {:facade-ns facade-ns :core-ns core-ns :core-namespaces core-namespaces :target-file target-file :disc-meta disc-meta})]
          (when (not= (:hash e1) (:hash e2))
            (fail! :delete-regen {:hash-1 (:hash e1) :hash-2 (:hash e2)})))
        (catch Exception e
          (fail! :delete-regen (ex-message e)))))
    (if-not (.exists target-file)
      (fail! :target-file (str "missing " (.getPath target-file)))
      (let [first-line (first (string/split-lines (slurp target-file)))]
        (when (not= generated-header first-line)
          (fail! :header {:expected generated-header :actual first-line}))))
    (let [cmds     (collect-facade-commands entry)
          expected (facade-hash {:facade-ns facade-ns :commands cmds :disc-meta disc-meta})]
      (require facade-ns :reload)
      (when-let [res-path (str (string/replace (name facade-ns) "." "/") "/discovery.edn")]
        (when (and disc-meta (nil? (io/resource res-path)))
          (disc/register-package! facade-ns disc-meta)
          (disc/clear-cache!)))
      (when (facade-stale? facade-ns expected)
        (fail! :facade-stale {:expected expected
                              :actual   (:gcp.dev/facade-hash (meta (find-ns facade-ns)))}))
      (let [pubs        (ns-publics (find-ns facade-ns))
            client-syms (if (seq core-namespaces)
                          (keep :client-def core-namespaces)
                          ['client])
            req-syms    (into (into (vec client-syms) ['discover 'build-info])
                              (mapcat (fn [cmd]
                                        (cons (symbol (name (:facade cmd)))
                                              (or (:aliases cmd) [])))
                                      cmds))
            missing     (remove #(contains? pubs %) req-syms)
            empty-docs  (for [cmd cmds
                              :let [sym (symbol (name (:facade cmd)))
                                    v   (get pubs sym)
                                    d   (:doc (meta v))]
                              :when (or (nil? v) (string/blank? d))]
                          sym)]
        (when (seq missing)
          (fail! :missing-publics (vec missing)))
        (when (seq empty-docs)
          (fail! :empty-docstrings (vec empty-docs)))
        (verify-cmd-contracts! cmds client-fqcn fail!)
        (doseq [cmd cmds
                :let [sym (symbol (name (:facade cmd)))
                      v   (get pubs sym)
                      d   (:doc (meta v))]
                :when (and v (not (string/blank? d)))]
          (try
            (verify-docstring-examples! facade-ns d)
            (catch Exception e
              (fail! :docstring-verify {:op sym :error (ex-message e) :errors (:errors (ex-data e))}))))
        (when-let [disc-fn (some-> (get pubs 'discover) deref)]
          (doseq [[label f] [[:summary    #(disc-fn)]
                             [:ops        #(disc-fn :ops)]
                             [:links      #(disc-fn :links)]
                             [:primer     #(disc-fn :primer)]
                             [:guides     #(disc-fn :guides)]
                             [:examples   #(disc-fn :examples)]
                             [:search     #(disc-fn :search "a" {:limit 3})]]]
            (try
              (let [res (f)
                    expected-ops (count (into (set (map :facade cmds))
                                              (keys (:ops-overrides entry))))]
                (when (and (= label :ops) (not= (count res) expected-ops))
                  (fail! :discover-ops-count {:expected expected-ops :actual (count res)})))
              (catch Exception e
                (fail! (keyword (str "discover-" (name label))) (ex-message e))))))
        {:facade-ns facade-ns
         :generated? true
         :ops-count (count cmds)
         :hash      expected
         :ok        (empty? @fails)
         :failures  @fails}))))

(defn- verify-single-manual-facade
  [{:keys [facade-ns]}]
  (let [fails (atom [])
        fail! (fn [check detail] (swap! fails conj {:facade facade-ns :check check :detail detail}))]
    (require facade-ns :reload)
    (let [pubs    (ns-publics (find-ns facade-ns))
          disc-v  (get pubs 'discover)]
      (if-not disc-v
        (fail! :missing-discover "manual facade missing discover var")
        (try
          (let [summary (@disc-v)]
            (when-not (map? summary)
              (fail! :discover-summary "0-arg discover did not return a map")))
          (catch Exception e
            (fail! :discover-summary (ex-message e)))))
      {:facade-ns  facade-ns
       :generated? false
       :ok         (empty? @fails)
       :failures   @fails})))

(defn verify-package-facades
  "Mechanical acceptance check for all :facades declared on `pkg-key`.
   Verifies deps.edn \"resources\" path, discovery.edn, optional delete-and-regenerate
   hash determinism, generated header, :gcp.dev/facade-hash freshness, public vars &
   aliases, non-empty docstrings, Preferred:/Examples: verification, and discover verbs.

   Options:
     :delete-regen? — when true, deletes and re-emits each generated facade twice to
                      verify deterministic hash output with 0 LLM calls."
  [pkg-key & [{:keys [delete-regen?] :or {delete-regen? false} :as opts}]]
  (let [pkg       (p/as-pkg pkg-key)
        facades   (:facades pkg)
        deps-file (io/file (:package-root pkg) "deps.edn")
        deps-data (when (.exists deps-file) (edn/read-string (slurp deps-file)))
        res-ok?   (boolean (some #{"resources"} (:paths deps-data)))
        top-fails (cond-> []
                    (empty? facades) (conj {:check :facades-declared :detail (str "no :facades on " pkg-key)})
                    (not res-ok?)    (conj {:check :resources-in-deps :detail (str "missing \"resources\" in " (.getPath deps-file))}))
        results   (mapv (fn [{:keys [generated?] :or {generated? true} :as entry}]
                          (if generated?
                            (verify-single-generated-facade pkg entry opts)
                            (verify-single-manual-facade entry)))
                        facades)
        all-fails (into top-fails (mapcat :failures results))]
    {:ok                 (empty? all-fails)
     :pkg                pkg-key
     :resources-in-deps? res-ok?
     :facades            (mapv #(dissoc % :failures) results)
     :failures           all-fails}))
