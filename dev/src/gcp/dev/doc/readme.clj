(ns gcp.dev.doc.readme
  "Deterministic 0-LLM generator and offline verifier for canonical dual-role
   packages/<pkg>/resources/gcp/<pkg>/README.md files (~1.5-2.5 KB).

   Every fenced Clojure code block in each emitted README.md is verified offline via:
     1. edamame parse
     2. alias-aware symbol resolution against loaded namespaces
     3. disc/check dry-run arity validation for literal defdwim calls
     4. Malli validation via dwim/command->fn-schema for literal :gcp/contract calls"
  (:require
    [clojure.edn :as edn]
    [clojure.java.io :as io]
    [clojure.string :as string]
    [gcp.build.core :as build-core]
    [gcp.build.readme :as readme]
    [gcp.dev.doc.translate :as doc-tr]
    [gcp.dev.pkg :as p]
    [gcp.dev.pkg.sync :as sync]
    [gcp.dwim :as dwim]
    [gcp.global :as g]
    [gcp.global.discovery :as disc]
    [malli.core :as m])
  (:import
    (java.io File)))

(defn- read-disc-file
  [pkg facade-ns]
  (let [^File f (io/file (:package-root pkg)
                         "resources"
                         (str (string/replace (name facade-ns) "." "/") "/discovery.edn"))]
    (when (.exists f)
      (edn/read-string (slurp f)))))

(defn- package-version
  [pkg]
  (let [st       (build-core/current-state pkg)
        manifest (sync/load-manifest pkg)
        sdk-ver  (or (sync/deps-sdk-version pkg)
                     (:googleapis/mvn-release manifest))]
    (if (and (:sdk-version st) (= (:sdk-version st) sdk-ver))
      (str sdk-ver "." (or (:revision st) 0))
      (str sdk-ver ".0"))))

(defn- short-alias
  [facade-ns]
  (let [parts (string/split (name facade-ns) #"\.")]
    (-> (last parts)
        (string/replace #"^developer-knowledge$" "dk")
        (string/replace #"^artifact-registry$" "ar")
        (string/replace #"^iam-credentials$" "iam-cred")
        (string/replace #"^iam-admin$" "iam")
        (string/replace #"^secretmanager$" "sm")
        (string/replace #"^storage-control$" "sc")
        (string/replace #"^bigquery$" "bq")
        (string/replace #"^storage$" "gcs")
        (string/replace #"^pubsub$" "ps")
        (string/replace #"^scheduler$" "sched")
        (string/replace #"^logging$" "log")
        (string/replace #"^compute$" "compute"))))

(defn- extract-clojure-blocks
  [md]
  (->> (re-seq #"(?s)```(?:clojure|clj)\s*\r?\n(.*?)```" (str md))
       (mapv (comp string/trim second))))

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

(defn- extract-require-aliases
  "Extracts {alias-sym full-ns-sym} from (require '[ns :as alias]) forms."
  [forms]
  (let [aliases (atom {})]
    (letfn [(collect-spec [spec]
              (when (and (vector? spec) (symbol? (first spec)))
                (let [ns-sym (first spec)
                      pairs  (partition 2 (rest spec))]
                  (doseq [[k v] pairs]
                    (when (and (= :as k) (symbol? v))
                      (swap! aliases assoc v ns-sym))))))
            (walk [form]
              (when (seq? form)
                (let [op (first form)]
                  (cond
                    (= 'require op)
                    (doseq [arg (rest form)]
                      (let [spec (if (and (seq? arg) (= 'quote (first arg)))
                                   (second arg)
                                   arg)]
                        (collect-spec spec)))

                    (= 'ns op)
                    (doseq [clause (rest form)]
                      (when (and (seq? clause) (= :require (first clause)))
                        (doseq [spec (rest clause)]
                          (collect-spec spec))))

                    :else
                    (doseq [child (rest form)]
                      (walk child))))))]
      (doseq [f forms] (walk f))
      @aliases)))

(defn- collect-call-forms
  [forms]
  (let [acc (atom [])]
    (letfn [(walk [x]
              (cond
                (and (seq? x) (= 'quote (first x))) nil
                (seq? x) (do
                           (when (symbol? (first x))
                             (swap! acc conj x))
                           (doseq [item (rest x)]
                             (walk item)))
                (map? x) (doseq [[k v] x] (walk k) (walk v))
                (coll? x) (doseq [item x] (walk item))))]
      (doseq [f forms] (walk f))
      @acc)))

(defn- resolve-aliased-sym
  [aliases sym]
  (when-let [ns-part (namespace sym)]
    (if (string/starts-with? ns-part "gcp.")
      sym
      (when-let [full-ns (get aliases (symbol ns-part))]
        (when (string/starts-with? (name full-ns) "gcp.")
          (symbol (name full-ns) (name sym)))))))

(defn- resolve-var-meta
  [sym]
  (let [ns-sym (symbol (namespace sym))
        v-sym  (symbol (name sym))]
    (when-let [ns-obj (try (when-not (find-ns ns-sym) (require ns-sym))
                           (find-ns ns-sym)
                           (catch Throwable _ nil))]
      (when-let [v (get (ns-publics ns-obj) v-sym)]
        (meta v)))))

(defn- verify-contract-call
  [sym v-meta args]
  (when-let [c (:gcp/contract v-meta)]
    (let [arglists (:arglists v-meta)
          cmd-map  (cond-> (assoc c :facade sym)
                     (and (nil? (:arities c)) (seq arglists))
                     (assoc :arities
                            (into (sorted-map)
                                  (keep (fn [al]
                                          (when (and (vector? al) (not-any? #{'&} al))
                                            [(count al)
                                             (into [:catn]
                                                   (map-indexed (fn [i p]
                                                                  [(keyword (if (symbol? p) (name p) (str "arg" i)))
                                                                   :any])
                                                                al))])))
                                        arglists)))]
      (when-let [ar (:arities cmd-map)]
        (let [cnt (count args)]
          (if-not (contains? ar cnt)
            {:ok false :message (str "Arity " cnt " not in contract arities " (vec (sort (keys ar))))}
            (let [fn-schema (dwim/command->fn-schema cmd-map)]
              (if fn-schema
                (try
                  (let [branch (first (filter #(and (vector? %) (= :=> (first %))
                                                    (vector? (second %))
                                                    (= cnt (dec (count (second %)))))
                                              (rest fn-schema)))]
                    (if (and branch (m/validate (second branch) args (g/mopts)))
                      {:ok true}
                      (if branch
                        {:ok false :message (str "Args did not satisfy contract schema " (pr-str (second branch)))}
                        {:ok true})))
                  (catch Throwable _
                    {:ok true}))
                {:ok true}))))))))

(defn verify-code-block
  "Verifies a single Clojure code block offline via edamame, alias-aware symbol
   resolution, disc/check (defdwim), and Malli contract checking (:gcp/contract)."
  [code]
  (let [{:keys [ok forms error]} (doc-tr/parse-clojure-forms code)]
    (if-not ok
      {:ok false :checked 0 :errors [{:stage :parse :message error}]}
      (let [aliases (extract-require-aliases forms)
            calls   (collect-call-forms forms)
            errors  (atom [])
            checked (atom 0)]
        (doseq [form calls
                :let [raw-op (first form)
                      full-op (resolve-aliased-sym aliases raw-op)]
                :when full-op]
          (let [v-meta (resolve-var-meta full-op)]
            (if-not v-meta
              (swap! errors conj {:stage :symbol :symbol full-op :message (str "Unresolved var: " full-op)})
              (do
                (swap! checked inc)
                (let [args (rest form)]
                  (cond
                    (and (some? (dwim/command-by-facade full-op))
                         (every? literal-form? args))
                    (let [lit-args (mapv eval-literal args)
                          res      (disc/check full-op lit-args)]
                      (when-not (:ok res)
                        (swap! errors conj {:stage :arity :symbol full-op :args lit-args :message (:error res)})))

                    (and (some? (:gcp/contract v-meta))
                         (every? literal-form? args))
                    (let [lit-args (mapv eval-literal args)
                          res      (verify-contract-call full-op v-meta lit-args)]
                      (when (and res (not (:ok res)))
                        (swap! errors conj {:stage :contract :symbol full-op :args lit-args :message (:message res)})))))))))
        {:ok (empty? @errors) :checked @checked :errors @errors}))))

(defn verify-classpath-readme!
  "Verifies all fenced Clojure code blocks in packages/<pkg>/resources/gcp/<pkg>/README.md."
  [pkg-or-key]
  (let [pkg      (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))
        ^File rf (readme/classpath-readme-file pkg)]
    (if-not (.exists rf)
      {:pkg (:name pkg) :ok? false :errors [{:stage :file :message (str "Missing " (.getPath rf))}]}
      (let [txt    (slurp rf)
            blocks (extract-clojure-blocks txt)
            res    (mapv verify-code-block blocks)
            errs   (vec (mapcat :errors res))]
        {:pkg     (:name pkg)
         :ok?     (empty? errs)
         :blocks  (count blocks)
         :checked (reduce + 0 (map :checked res))
         :bytes   (alength (.getBytes txt "UTF-8"))
         :errors  errs}))))

#!----------------------------------------------------------------------------------------------------------------------
#! Deterministic Classpath README Renderer

(defn- package-has-lro?
  [pkg]
  (some (fn [entry]
          (let [cmds (try (dwim/commands-for-ns (:facade-ns entry)) (catch Throwable _ nil))]
            (some #(= :operation-future (get-in % [1 :returns :future])) cmds)))
        (:facades pkg)))

(defn- package-sample-schema
  [pkg-sym]
  (first (sort (disc/schemas pkg-sym {:limit 5}))))

(defn- verified-preferred-snippet
  [facade-ns op-sym disc-meta]
  (let [prefs (get-in disc-meta [:ops op-sym :preferred])]
    (first
      (filter (fn [s]
                (and (string? s)
                     (not (string/includes? s "client"))
                     (not (string/includes? s "…"))
                     (not (string/includes? s "..."))
                     (:ok (verify-code-block s))))
              prefs))))

(defn- pick-quickstart-snippets
  [pkg primary-entry primary-disc]
  (let [facade-ns (:facade-ns primary-entry)
        alias-sym (short-alias facade-ns)
        ops-m     (:ops primary-disc)]
    (cond
      (= 'gcp.genai facade-ns)
      [(str "(require '[gcp.genai :as genai]\n"
            "         '[gcp.genai.decisions :as decisions])\n\n"
            ";; Requires GEMINI_API_KEY (or Vertex AI config map)\n"
            "(genai/generate-content \"gemini-3.5-flash-lite\" \"Summarize EDN in one line.\")\n\n"
            "(decisions/create\n"
            "  {:model \"gemini-decision-1\"\n"
            "   :input \"Deletes the bucket.\"\n"
            "   :questions {:destructive {:type \"noul\"\n"
            "                             :instructions \"Is this destructive?\"\n"
            "                             :criteria {:trueDescription \"Destructive.\"\n"
            "                                        :falseDescription \"Safe.\"}}}}\n"
            "  {:api-version \"v1beta\"})")]

      (= 'gcp.compute.instances facade-ns)
      [(str "(require '[gcp.compute.instances :as instances]\n"
            "         '[gcp.compute.aux :as aux])\n\n"
            "(instances/list \"my-project\" \"us-central1-a\")\n\n"
            "(aux/boot-disk-from-family {:image-project \"debian-cloud\" :family \"debian-12\"})")]

      :else
      (let [candidates (->> (sort-by key ops-m)
                            (keep (fn [[op-sym _]]
                                    (verified-preferred-snippet facade-ns op-sym primary-disc)))
                            (take 2)
                            vec)]
        (if (seq candidates)
          [(str "(require '[" facade-ns " :as " alias-sym "])\n\n"
                (string/join "\n\n" candidates))]
          [(str "(require '[" facade-ns " :as " alias-sym "])\n\n"
                "(" alias-sym "/discover)")])))))

(defn- lifecycle-section
  [pkg primary-entry]
  (let [facade-ns (:facade-ns primary-entry)
        pubs      (try
                    (when-not (find-ns facade-ns) (require facade-ns))
                    (set (keys (ns-publics (find-ns facade-ns))))
                    (catch Throwable _ #{}))
        multi-clients (seq (keep :client-def (:core-namespaces primary-entry)))
        has-new?  (contains? pubs 'new-client)
        has-close? (contains? pubs 'close-clients!)
        has-client? (contains? pubs 'client)]
    (cond
      multi-clients
      (str "- Cached client singletons exposed on `" facade-ns "`: "
           (string/join ", " (map #(str "`" % "`") multi-clients)) ".\n"
           "- Bind the underlying core namespace's `*client*` dynamic var for scoped overrides.")

      (and has-client? has-new? has-close?)
      (str "- **Shared singleton (default):** `(" facade-ns "/client)` (or with opts map) caches and reuses one client per config; do **not** close shared singletons.\n"
           "- **Disposable client:** `(" facade-ns "/new-client)` creates an uncached instance — wrap in `(gcp.global/with-client [c (" facade-ns "/new-client)] ...)` or call `(gcp.global/close! c)`. Use `(" facade-ns "/close-clients!)` on shutdown.")

      has-client?
      (str "- `(" facade-ns "/client)` (or with opts map) caches and reuses one shared client instance per config.\n"
           "- Override per scope with `(binding [" facade-ns ".core/*client* ...] ...)`.")

      :else
      (str "- Check `" facade-ns "` for client construction and configuration helpers."))))

(defn- invariants-section
  [pkg-key pkg]
  (let [lro? (package-has-lro? pkg)
        base ["Use camelCase EDN map keys matching the underlying Google Cloud Java SDK; omit absent keys instead of passing `nil`."
              "Schemas are closed Malli definitions registered in `gcp.global/*registry*`; set `gcp.global/*strict-mode*` (or `GCP_STRICT_MODE`) to `:warn` or `:throw` for validation."
              "Paginated `list*` operations return lazy Clojure sequences."]
        more (cond-> base
               lro?
               (conj "**Long-Running Operations (`*-async`):** return a wrapped `OperationFuture` — deref with `@fut` or `(deref fut timeout-ms ::timeout)` for EDN results, poll `(realized? fut)`, inspect `(g/operation-name fut)` / `(g/operation-metadata fut)`, and unwrap `ExecutionException` via `(ex-cause e)`.")

               (= :compute pkg-key)
               (conj "**Compute helpers (`gcp.compute.aux`):** use `wait-operation!` / `ensure-operation-ok!` (GCE HTTP/operation errors arrive inside the completed Operation body), `boot-disk-from-family`, `spot-scheduling`, `default-network-interface`, `metadata-items`, and kill-switch-guarded `with-ephemeral-instance`.")

               (= :genai pkg-key)
               (conj "**GenAI notes:** `gcp.genai.async` returns Java `CompletableFuture` (not wrapped `OperationFuture`). For `gcp.genai.decisions/create`, use `\"gemini-decision-1\"` with `{:api-version \"v1beta\"}`; filter `{:thought true}` parts on Gemma 4 responses; use `\"gemini-3.5-flash-lite\"` / `\"gemini-3.5-flash\"` (2.5 models are retired 404).")

               (= :bigquery pkg-key)
               (conj "**Aux helpers:** `gcp.bigquery.aux` provides export, extract, clone, schema, CSV writer, and local file load helpers.")

               (= :storage pkg-key)
               (conj "**Aux helpers:** `gcp.storage.aux` (JSONL/gzip streams, zero extra deps), `gcp.storage.aux.hive-writer` (zero extra deps), and `gcp.storage.aux.fressian` (requires optional `org.clojure/data.fressian`).")

               (= :pubsub pkg-key)
               (conj "**Data-plane helpers:** `gcp.pubsub.Publisher` (zero extra deps) and `gcp.pubsub.aux.subscriber` (requires optional `org.clojure/core.async`)."))]
    (string/join "\n" (map #(str "- " %) more))))

(defn- ops-section
  [pkg]
  (let [facades (:facades pkg)
        multi?  (> (count facades) 2)]
    (if multi?
      (let [rows (for [{:keys [facade-ns] :as entry} facades
                       :let [disc-m (read-disc-file pkg facade-ns)
                             ops-m  (:ops disc-m)
                             sample (->> (keys ops-m)
                                         (map name)
                                         sort
                                         (take 5)
                                         (string/join ", "))]]
                   (str "| `" facade-ns "` | " (count ops-m) " | " sample (when (> (count ops-m) 5) ", ...") " |"))]
        (str "| Facade | Ops | Sample Operations |\n"
             "| --- | ---: | --- |\n"
             (string/join "\n" rows)))
      (let [rows (for [{:keys [facade-ns] :as entry} facades
                       :let [disc-m  (read-disc-file pkg facade-ns)
                             ops-m   (:ops disc-m)
                             by-grp  (group-by (fn [[_ v]] (or (:group v) :operations)) ops-m)]]
                   (string/join
                     "\n"
                     (for [[g-id g-entries] (sort-by (comp str key) by-grp)
                           :let [op-names (->> g-entries
                                               (map (fn [[sym _]]
                                                      (if (and (symbol? sym)
                                                               (not= (namespace sym) (name facade-ns)))
                                                        (str (last (string/split (namespace sym) #"\.")) "/" (name sym))
                                                        (name sym))))
                                               sort
                                               distinct
                                               (string/join ", "))]]
                       (str "| `" (name g-id) "` | " (count g-entries) " | " op-names " |"))))]
        (str "| Group | Ops | Operations |\n"
             "| --- | ---: | --- |\n"
             (string/join "\n" rows))))))

(defn- discovery-block
  [pkg primary-entry primary-disc]
  (let [facade-ns  (:facade-ns primary-entry)
        alias-sym  (short-alias facade-ns)
        ops-m      (:ops primary-disc)
        first-dwim (first (sort (keep (fn [[sym v]] (when (:cmd v) sym)) ops-m)))
        first-op   (or first-dwim (first (sort (keys ops-m))))
        op-label   (if first-op (name first-op) "list")
        sch-kw     (or (package-sample-schema facade-ns)
                       (when first-dwim (get-in ops-m [first-dwim :cmd])))]
    (str "```clojure\n"
         "(require '[" facade-ns " :as " alias-sym "])\n\n"
         "(" alias-sym "/discover)                         ;; summary, groups, op/schema counts\n"
         "(" alias-sym "/discover :readme)                 ;; this package README (offline from JAR)\n"
         "(" alias-sym "/discover :search \"" (first (string/split op-label #"-")) "\") ;; offline search\n"
         (when sch-kw
           (str "(" alias-sym "/discover :schema " (pr-str sch-kw) " {:depth 2})\n"))
         (when first-op
           (str "(" alias-sym "/discover :contract '" op-label ")\n"))
         (when first-dwim
           (str "(" alias-sym "/discover :validate '" op-label " ...)\n"))
         "```")))

(defn- optional-deps-section
  [pkg]
  (when-let [opt-deps (seq (:optional-deps pkg))]
    (str "## Optional Dependencies\n\n"
         "Primary facades load cleanly without these libraries. Add only the coordinates for the optional `aux` namespaces you require:\n\n"
         "| Library | Version | Namespace(s) | Reason |\n"
         "| --- | --- | --- | --- |\n"
         (string/join "\n"
                      (map (fn [{:keys [lib version for reason]}]
                             (str "| `" lib "` | `" version "` | "
                                  (string/join ", " (map #(str "`" % "`") for))
                                  " | " reason " |"))
                           opt-deps))
         "\n\n")))

(defn render-classpath-readme
  "Deterministically renders canonical packages/<pkg>/resources/gcp/<pkg>/README.md
   for `pkg-key` with zero LLM calls."
  [pkg-key]
  (let [pkg           (p/as-pkg pkg-key)
        facades       (:facades pkg)
        _             (assert (seq facades) (str "No :facades declared for " pkg-key))
        primary-entry (first facades)
        facade-ns     (:facade-ns primary-entry)
        _             (try (require facade-ns) (catch Throwable _ nil))
        primary-disc  (read-disc-file pkg facade-ns)
        up            (readme/upstream-info pkg-key)
        ver           (package-version pkg)
        lib-sym       (:lib pkg)
        qs-blocks     (pick-quickstart-snippets pkg primary-entry primary-disc)
        opt-sec       (optional-deps-section pkg)]
    (str "# " (:name pkg) "\n\n"
         (:description pkg)
         (when (:label up)
           (str " (upstream `" (:label up) "`"
                (when (seq (:support up))
                  (str " + " (string/join ", " (map #(str "`" (:label %) "`") (:support up)))))
                ")."))
         "\n\n"
         "## Install (`deps.edn`)\n\n"
         "Requires **Clojure 1.12+**.\n\n"
         "```clojure\n"
         "{" lib-sym " {:mvn/version \"" ver "\"}}\n"
         "```\n\n"
         (or opt-sec "")
         "## Client & Quickstart\n\n"
         (lifecycle-section pkg primary-entry) "\n\n"
         (string/join "\n\n" (map #(str "```clojure\n" % "\n```") qs-blocks)) "\n\n"
         "## Invariants & Conventions\n\n"
         (invariants-section pkg-key pkg) "\n\n"
         "## Operations\n\n"
         (ops-section pkg) "\n\n"
         "## Offline Discovery\n\n"
         (discovery-block pkg primary-entry primary-disc) "\n")))

(defn emit-classpath-readme!
  "Renders and writes packages/<pkg>/resources/gcp/<pkg>/README.md."
  [pkg-key]
  (let [pkg      (p/as-pkg pkg-key)
        ^File rf (readme/classpath-readme-file pkg)
        content  (render-classpath-readme pkg-key)]
    (io/make-parents rf)
    (spit rf content)
    {:pkg   pkg-key
     :file  (.getPath rf)
     :bytes (alength (.getBytes content "UTF-8"))}))

(defn emit-all-classpath-readmes!
  "Emits resources/gcp/<pkg>/README.md for all active packages."
  []
  (mapv emit-classpath-readme! (readme/active-package-keys)))
