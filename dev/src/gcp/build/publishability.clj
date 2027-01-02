(ns gcp.build.publishability
  "Two-layer publishability gate for GCP wrapper packages:
   - Layer 1 (`lint-package` / `assert-lint-passed!`): deterministic $0 AST/text lint
     rejecting unfinished scaffold output, leaked internal GAPIC plumbing, unwrapped
     EDN-bound instance-schema calls, raw OperationFuture returns, unrequired
     clojure.string/* calls, and stray println statements in src/main/**.
   - Layer 2 (`judge-package`): cached gemini-decision-1 semantic publishability judge
     over core/custom/aux sources, CHANGELOG.md, and discovery metadata."
  (:require
    [clojure.edn :as edn]
    [clojure.java.io :as io]
    [clojure.string :as string]
    [clojure.walk :as walk]
    [edamame.core :as edamame]
    [gcp.dev.pkg.changelog :as changelog]
    [gcp.dev.pkg.layout :as layout]
    [gcp.dev.util :as u])
  (:import
    (java.io File)
    (java.time Instant)))

#!----------------------------------------------------------------------------------------------------------------------
#! Layer 1 — Deterministic Publishability Lint

(def ^:private leaked-java-methods
  #{"getOperationsClient" "getHttpJsonOperationsClient" "getStub" "getSettings"})

(def ^:private leaked-interop-syms
  #{'.getOperationsClient '.getHttpJsonOperationsClient '.getStub})

(def ^:private leaked-op-name-re
  #"(?i)(?:get-operations-client|get-http-json-operations-client|get-stub|get-settings)$")

(defn- opaque-to-edn-defn?
  [form]
  (and (seq? form)
       (= 'defn (first form))
       (symbol? (second form))
       (string/ends-with? (name (second form)) "-to-edn")
       (let [body (drop 3 form)]
         (and (= 1 (count body)) (nil? (first body))))))

(defn- foreign-edn-fqcns
  "Collects Java FQCN strings that already have EDN converters under packages/global/src/gcp/foreign,
   excluding opaque interface wrappers whose -to-edn returns literal nil."
  []
  (let [root (io/file layout/packages-root "global/src/gcp/foreign")]
    (if-not (.isDirectory root)
      #{}
      (->> (file-seq root)
           (filter #(and (.isFile ^File %) (string/ends-with? (.getName ^File %) ".clj")))
           (mapcat (fn [^File f]
                     (try
                       (let [forms   (edamame/parse-string-all
                                       (slurp f)
                                       {:all true :read-cond :allow :features #{:clj} :auto-resolve identity})
                             ns-form (first (filter #(and (seq? %) (= 'ns (first %))) forms))
                             ns-name (some-> ns-form second str)]
                         (when (and ns-name (string/starts-with? ns-name "gcp.foreign."))
                           (let [java-pkg (subs ns-name (count "gcp.foreign."))
                                 opaque   (into #{}
                                                (keep (fn [form]
                                                        (when (opaque-to-edn-defn? form)
                                                          (subs (name (second form))
                                                                0
                                                                (- (count (name (second form)))
                                                                   (count "-to-edn"))))))
                                                forms)]
                             (keep (fn [form]
                                     (when (and (seq? form) (= 'defn (first form)) (symbol? (second form)))
                                       (when-let [[_ type-name] (re-matches #"^(.+)-(?:from|to)-edn$"
                                                                            (name (second form)))]
                                         (when-not (contains? opaque type-name)
                                           (str java-pkg "." type-name)))))
                                   forms))))
                       (catch Exception _ nil))))
           set))))

(defn- binding-edn-fqcns
  "Collects Java FQCN strings with EDN bindings in packages/<pkg>/src/bindings."
  [pkg]
  (let [broot (layout/package-bindings-root pkg)]
    (if-not (and broot (.isDirectory broot))
      #{}
      (->> (file-seq broot)
           (filter #(and (.isFile ^File %) (string/ends-with? (.getName ^File %) ".clj")))
           (keep (fn [^File f]
                   (let [ns-meta (try (u/source-ns-meta (slurp f)) (catch Exception _ nil))
                         reason  (get-in ns-meta [:gcp.dev/certification :reason])]
                     (when (and (:fqcn ns-meta)
                                (not (contains? #{:client :write-only} reason)))
                       (str (:fqcn ns-meta))))))
           set))))

(defn- known-edn-fqcns
  [pkg]
  (into (foreign-edn-fqcns) (binding-edn-fqcns pkg)))

(defn- instance-schema-fqcn
  [form]
  (when (and (seq? form)
             (symbol? (first form))
             (= "instance-schema" (name (first form)))
             (contains? #{"g" "global" "gcp.global"} (namespace (first form))))
    (let [arg (last form)]
      (when (symbol? arg)
        (str arg)))))

(defn- or-union-with-edn-branch?
  [vec-form]
  (and (vector? vec-form)
       (= :or (first vec-form))
       (some (fn [branch] (nil? (instance-schema-fqcn branch)))
             (rest vec-form))))

(defn- ns-requires-clojure-string?
  [ns-form]
  (if-not (and (seq? ns-form) (= 'ns (first ns-form)))
    false
    (let [req-clauses (filter #(and (seq? %) (= :require (first %))) (rest ns-form))
          found?      (atom false)]
      (walk/postwalk
        (fn [x]
          (when (= x 'clojure.string)
            (reset! found? true))
          x)
        req-clauses)
      @found?)))

(defn- form-contains-symbol-named?
  [form names-set]
  (let [found? (atom false)]
    (walk/postwalk
      (fn [x]
        (when (and (symbol? x) (contains? names-set (name x)))
          (reset! found? true))
        x)
      form)
    @found?))

(defn- async-interop-call?
  [form]
  (let [found (atom nil)]
    (walk/postwalk
      (fn [x]
        (when (and (seq? x)
                   (symbol? (first x))
                   (let [nm (name (first x))]
                     (and (string/starts-with? nm ".")
                          (string/ends-with? nm "Async"))))
          (reset! found (first x)))
        x)
      form)
    @found))

(defn- scan-ast-violations
  [rel-path forms known-fqcns]
  (let [violations (atom [])
        add!       (fn [rule detail]
                     (swap! violations conj {:file rel-path :rule rule :detail detail}))
        ns-form    (first (filter #(and (seq? %) (= 'ns (first %))) forms))
        has-cstr?  (ns-requires-clojure-string? ns-form)]
    (letfn [(walk-form [form in-edn-or?]
              (cond
                (seq? form)
                (let [op (first form)]
                  (when (and (= 'map op) (= 'identity (second form)))
                    (add! :map-identity (pr-str form)))
                  (when (= 'println op)
                    (add! :stray-println (pr-str form)))
                  (when (and (symbol? op) (contains? leaked-interop-syms op))
                    (add! :leaked-internal-plumbing (pr-str op)))
                  (when (and (symbol? op) (= "clojure.string" (namespace op)) (not has-cstr?))
                    (add! :unrequired-clojure-string (pr-str op)))
                  (when-let [fqcn (instance-schema-fqcn form)]
                    (when (and (contains? known-fqcns fqcn) (not in-edn-or?))
                      (add! :unwrapped-instance-schema fqcn)))
                  ;; defdwim checks
                  (when (and (symbol? op) (= "defdwim" (name op)) (map? (nth form 2 nil)))
                    (let [spec     (nth form 2)
                          jm       (:java/method spec)
                          fac-sym  (:facade spec)
                          cmd-kw   (:cmd spec)
                          ret      (:returns spec)
                          ret-text (cond
                                     (string? ret) ret
                                     (map? ret)    (str (:doc ret))
                                     :else         nil)]
                      (when (and (string? jm) (contains? leaked-java-methods jm))
                        (add! :leaked-internal-plumbing (str "defdwim :java/method " jm)))
                      (when (and fac-sym (re-find leaked-op-name-re (name fac-sym)))
                        (add! :leaked-internal-plumbing (str "defdwim :facade " fac-sym)))
                      (when (and cmd-kw (re-find leaked-op-name-re (name cmd-kw)))
                        (add! :leaked-internal-plumbing (str "defdwim :cmd " cmd-kw)))
                      (when (and ret-text
                                 (string/includes? ret-text "OperationFuture")
                                 (not (string/includes? ret-text "wrapped OperationFuture")))
                        (add! :raw-operation-future (str (:facade spec) " :returns " ret-text)))))
                  ;; defmethod execute! async wrap check
                  (when (and (= 'defmethod op) (= 'execute! (second form)))
                    (let [body (drop 4 form)]
                      (when-let [async-call (some async-interop-call? body)]
                        (when-not (form-contains-symbol-named? body #{"wrap-operation-future" "then-edn"})
                          (add! :raw-operation-future
                                (str "defmethod execute! " (nth form 2 nil) " calls " async-call " without wrap-operation-future"))))))
                  ;; Walk children (skip ns form for clojure.string symbol check)
                  (when-not (= 'ns op)
                    (doseq [child form]
                      (walk-form child false))))

                (vector? form)
                (let [edn-or? (or-union-with-edn-branch? form)]
                  (doseq [child form]
                    (walk-form child edn-or?)))

                (map? form)
                (doseq [[k v] form]
                  (walk-form k false)
                  (walk-form v false))

                (set? form)
                (doseq [child form]
                  (walk-form child false))))]
      (doseq [form forms]
        (walk-form form false)))
    @violations))

(defn lint-package
  "Runs Layer 1 deterministic publishability lint over packages/<pkg>/src/main/**.
   Returns {:package ... :ok? bool :files int :violations [...]}."
  [pkg]
  (let [^File root    (:package-root pkg)
        ^File maindir (io/file root "src/main")
        files         (if (.isDirectory maindir)
                        (->> (file-seq maindir)
                             (filter #(and (.isFile ^File %) (string/ends-with? (.getName ^File %) ".clj")))
                             (sort-by #(.getPath ^File %))
                             vec)
                        [])
        known         (known-edn-fqcns pkg)
        violations    (vec
                        (mapcat (fn [^File f]
                                  (let [rel  (u/relative-path root f)
                                        src  (slurp f)
                                        text (when (string/includes? src "refine if unwrapping")
                                               [{:file   rel
                                                 :rule   :scaffold-placeholder
                                                 :detail "Contains unfinished 'refine if unwrapping' comment"}])
                                        ast  (try
                                               (let [forms (edamame/parse-string-all
                                                             src
                                                             {:all          true
                                                              :read-cond    :allow
                                                              :features     #{:clj}
                                                              :auto-resolve identity})]
                                                 (scan-ast-violations rel forms known))
                                               (catch Exception e
                                                 [{:file   rel
                                                   :rule   :parse-error
                                                   :detail (or (ex-message e) (str e))}]))]
                                    (concat text ast)))
                                files))]
    {:package    (:name pkg)
     :ok?        (empty? violations)
     :files      (count files)
     :violations violations}))

(defn assert-lint-passed!
  "Throws ex-info if Layer 1 publishability lint reports any violation."
  [pkg]
  (let [res (lint-package pkg)]
    (when-not (:ok? res)
      (throw (ex-info (str "Publishability lint failed for " (:name pkg)
                           " with " (count (:violations res)) " violation(s).")
                      (assoc res :reason :publishability-lint-failed))))
    res))

#!----------------------------------------------------------------------------------------------------------------------
#! Layer 2 — Cached gemini-decision-1 Publishability Judge

(def judge-prompt-version "publishability-v1")
(def judge-noul-min 0.5)
(def judge-min-score 3.0)

(def publishability-questions
  {:execute_matches_metadata
   {:type         "noul"
    :instructions "Do the defmethod execute! implementations match their defdwim :semantics and :returns metadata (e.g., wrapped EDN returns, async OperationFuture wrapping, nil-on-404 vs throw)?"
    :criteria     {:trueDescription  "execute! return shapes, error behavior, and async wrapping match the declared metadata."
                   :falseDescription "One or more execute! bodies contradict :semantics/:returns or leak raw Java objects."}}

   :no_lifecycle_or_semantic_defects
   {:type         "noul"
    :instructions "Are handwritten src/main (core/aux) and src/custom namespaces free of obvious lifecycle or semantic bugs (e.g., auto-acking before callback completes, stale counters on rotation, leaking resources)?"
    :criteria     {:trueDescription  "No clear semantic or lifecycle defects found in the inspected code."
                   :falseDescription "Contains a likely semantic, concurrency, or resource-lifecycle defect."}}

   :docs_and_changelog_coherent
   {:type         "noul"
    :instructions "Are CHANGELOG.md, discovery metadata, and public API surface coherent with each other?"
    :criteria     {:trueDescription  "Changelog and discovery metadata accurately reflect the package's public operations."
                   :falseDescription "Material mismatch between changelog/discovery prose and actual operations."}}

   :publishability_score
   {:type         "score"
    :instructions "Rate overall readiness to publish this Clojure GCP wrapper package to Clojars (0=broken to 4=production-ready)."
    :criteria     ["Broken or unfinished scaffold code."
                   "Major semantic or wrapping defects."
                   "Minor gaps or stale documentation needing fixes."
                   "Solid and publishable with clean EDN semantics."
                   "Exemplary production-ready wrapper package."]}})

(defn- bounded-slurp
  [^File f max-chars]
  (when (and f (.isFile f))
    (let [s (slurp f)]
      (if (<= (count s) max-chars)
        s
        (str (subs s 0 max-chars) "\n... [truncated] ...")))))

(defn- collect-judge-input
  [pkg]
  (let [^File root       (:package-root pkg)
        ^File main-dir   (io/file root "src/main")
        ^File custom-dir (io/file root "src/custom")
        ^File res-dir    (io/file root "resources")
        facade-set       (into #{}
                               (map (fn [{:keys [facade-ns]}]
                                      (-> (name facade-ns)
                                          (string/replace "." "/")
                                          (string/replace "-" "_")
                                          (str ".clj"))))
                               (:facades pkg))
        main-files       (when (.isDirectory main-dir)
                           (->> (file-seq main-dir)
                                (filter #(and (.isFile ^File %)
                                              (string/ends-with? (.getName ^File %) ".clj")
                                              (not (some (fn [fp] (string/ends-with? (.getPath ^File %) fp))
                                                         facade-set))))
                                (sort-by #(.getPath ^File %))
                                (take 6)))
        custom-files     (when (.isDirectory custom-dir)
                           (->> (file-seq custom-dir)
                                (filter #(and (.isFile ^File %)
                                              (string/ends-with? (.getName ^File %) ".clj")))
                                (sort-by #(.getPath ^File %))
                                (take 4)))
        disc-files       (when (.isDirectory res-dir)
                           (->> (file-seq res-dir)
                                (filter #(and (.isFile ^File %) (= "discovery.edn" (.getName ^File %))))
                                (sort-by #(.getPath ^File %))
                                (take 2)))
        cl-file          (changelog/changelog-file pkg)
        parts            (cond-> [(str "Package: " (:name pkg))]
                           (.isFile cl-file)
                           (conj (str "=== CHANGELOG.md ===\n" (bounded-slurp cl-file 2500)))

                           (seq main-files)
                           (into (map (fn [^File f]
                                        (str "=== " (u/relative-path root f) " ===\n"
                                             (bounded-slurp f 6000)))
                                      main-files))

                           (seq custom-files)
                           (into (map (fn [^File f]
                                        (str "=== " (u/relative-path root f) " ===\n"
                                             (bounded-slurp f 2500)))
                                      custom-files))

                           (seq disc-files)
                           (into (map (fn [^File f]
                                        (let [d (try (edn/read-string (slurp f)) (catch Exception _ nil))]
                                          (str "=== " (u/relative-path root f) " (summary) ===\n"
                                               "readme: " (pr-str (or (:readme d) (:primer d))) "\n"
                                               "ops-count: " (count (:ops d)) "\n"
                                               "ops-sample: " (pr-str (take 10 (keys (:ops d)))))))
                                      disc-files)))]
    (string/join "\n\n" parts)))

(defn judge-stamp-fresh?
  "Returns true when `stamp` contains a passing :publishability judge entry matching `expected-hash`."
  [stamp expected-hash]
  (let [entry (:publishability stamp)]
    (boolean (and (map? entry)
                  (:passed? entry)
                  (= expected-hash (:hash entry))))))

(defn judge-package
  "Runs the cached Layer 2 gemini-decision-1 publishability judge for `pkg`.
   Returns {:passed? bool :hash str :metrics {...} :prompt-version str :timestamp str}
   (with :errors included only when failed)."
  [pkg hash-info & [{:keys [client pkg-key]}]]
  (let [ask-fn    (requiring-resolve 'gcp.dev.doc.decisions/ask)
        client-fn (requiring-resolve 'gcp.genai/client)
        cli       (or client (client-fn))
        input     (collect-judge-input pkg)
        resp      (ask-fn cli {:prompt-version judge-prompt-version
                               :input          input
                               :questions      publishability-questions
                               :pkg-key        pkg-key})
        answers   (:answers resp)
        em        (double (or (get-in answers [:execute_matches_metadata :noul]) 0.0))
        nl        (double (or (get-in answers [:no_lifecycle_or_semantic_defects :noul]) 0.0))
        dc        (double (or (get-in answers [:docs_and_changelog_coherent :noul]) 0.0))
        sc        (double (or (get-in answers [:publishability_score :score]) 0.0))
        errs      (cond-> []
                    (< em judge-noul-min)  (conj {:metric :execute_matches_metadata :value em})
                    (< nl judge-noul-min)  (conj {:metric :no_lifecycle_or_semantic_defects :value nl})
                    (< dc judge-noul-min)  (conj {:metric :docs_and_changelog_coherent :value dc})
                    (< sc judge-min-score) (conj {:metric :publishability_score :value sc}))
        passed?   (empty? errs)]
    (cond-> {:passed?        passed?
             :hash           (:hash hash-info)
             :prompt-version judge-prompt-version
             :timestamp      (str (Instant/now))
             :metrics        {:execute_matches_metadata         em
                              :no_lifecycle_or_semantic_defects nl
                              :docs_and_changelog_coherent      dc
                              :publishability_score             sc}}
      (seq errs) (assoc :errors errs))))
