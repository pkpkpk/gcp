(ns gcp.dev.suite
  "Suite-wide orchestration for clean/blowout regeneration, docstring enrichment,
   facade verification, and isolated Clojure 1.12.0 unit-test gates across GCP packages."
  (:require
   [clojure.java.io :as io]
   [clojure.string :as string]
   [gcp.build.gate :as gate]
   [gcp.build.readme :as readme]
   [gcp.dev.doc.pipeline :as doc-pipeline]
   [gcp.dev.packages.all]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]
   [gcp.dev.toolchain.emit.discovery :as emit-disc]
   [gcp.dev.toolchain.emit.facade :as facade]
   [taoensso.telemere :as tel]))

(def default-excluded-packages
  "Packages excluded from active suite operations by default."
  #{:vertexai :monitoring})

(def curated-prefer-existing-packages
  "Packages with hand-curated discovery metadata where existing prose wins over enriched drafts."
  #{:bigquery :developer-knowledge})

(defonce suite-state
  (atom {:running? false
         :results  (sorted-map)}))

(defn- compact-map
  [m]
  (reduce-kv (fn [acc k v]
               (if (nil? v) acc (assoc acc k v)))
             {}
             m))

(defn support-package-keys
  "Returns the set of support-package keys referenced by any registered package."
  []
  (into #{} (mapcat :support-packages (vals (p/packages)))))

(defn active-packages
  "Returns a sorted vector of releaseable package keys (excluding :vertexai, :monitoring,
   and support packages by default). Supports optional :only and :exclude collections."
  [& [{:keys [only exclude]}]]
  (let [excluded (into (into default-excluded-packages (support-package-keys))
                       exclude)
        only-set (when (some? only) (set only))]
    (->> (keys (p/packages))
         (remove excluded)
         (filter #(if only-set (contains? only-set %) true))
         sort
         vec)))

(defn- generated-facades?
  [pkg]
  (boolean (some #(get % :generated? true) (:facades pkg))))

(defn clean!
  "Deletes src/bindings via p/delete-bindings and (when :facades? true) deletes only
   generated facade files (:generated? true). Strictly preserves src/custom/,
   src/main/**/core.clj, dev/state/<pkg>/manifest.edn, dev/state/<pkg>/doc-cache.edn,
   and manual facades such as gcp.genai."
  [pkg-key & [{:keys [bindings? facades?]
               :or   {bindings? true facades? false}}]]
  (let [pkg (p/as-pkg pkg-key)
        deleted-facades (when facades?
                          (vec
                            (for [{:keys [facade-ns generated?] :or {generated? true}} (:facades pkg)
                                  :when generated?
                                  :let [f (facade/facade-target-file pkg facade-ns)]
                                  :when (.exists f)]
                              (do
                                (io/delete-file f)
                                {:facade-ns facade-ns
                                 :file      (.getPath f)}))))]
    (when bindings?
      (p/delete-bindings pkg-key))
    (compact-map
      {:pkg-key           pkg-key
       :deleted-bindings? (boolean bindings?)
       :deleted-facades   (when (seq deleted-facades) deleted-facades)})))

(defn- summarize-blowout-entry
  [entry]
  (compact-map
    {:pkg-key     (:pkg-key entry)
     :ok?         (:ok? entry)
     :duration-ms (:duration-ms entry)
     :regen       (get-in entry [:regenerate :status])
     :cert-count  (get-in entry [:regenerate :certified-count])
     :enrich-mode (get-in entry [:enrich :mode])
     :quarantined (get-in entry [:enrich :stats :quarantined])
     :unmatched   (let [u (get-in entry [:enrich :stats :unmatched])]
                    (when (seq u) (count u)))
     :verify      (get-in entry [:verify :status])
     :missing     (let [m (get-in entry [:verify :missing])]
                    (when (seq m) (count m)))
     :stale       (let [s (get-in entry [:verify :stale])]
                    (when (seq s) (count s)))
     :facades-ok? (get-in entry [:facades :ok])
     :unit-ok?    (get-in entry [:unit-tests :passed?])
     :error       (:error entry)}))

(defn blowout!
  "Runs the full clean/regenerate/enrich/verify/facade/unit-test gate for a single package:
   1. Assert runtime SDK alignment and worktree readiness.
   2. upd/regenerate! :full? true (wipes src/bindings, rebuilds & fuzz-certifies).
   3. For generated packages: doc-pipeline/enrich-and-emit! (defaults :prefer-enriched? false
      for :bigquery and :developer-knowledge). For manual packages: emit-disc/emit-discovery!.
   4. upd/verify!
   5. facade/verify-package-facades {:delete-regen? true}
   6. When :run-tests? true: gate/run-unit-tests!"
  [pkg-key & [{:keys [enrich-mode prefer-enriched? run-tests? force-regen?]
               :or   {enrich-mode      :full
                      prefer-enriched? nil
                      run-tests?       true
                      force-regen?     false}}]]
  (let [t0        (System/nanoTime)
        pkg       (p/as-pkg pkg-key)
        _         (p/assert-runtime-sdk! pkg-key)
        _         (sync/assert-worktree-ready! pkg)
        regen     (upd/regenerate! pkg-key :full? true :force? force-regen?)
        regen-sum (assoc (select-keys regen [:status :tier :full?])
                         :certified-count (count (:certified regen)))
        gen?      (generated-facades? pkg)
        enrich    (when gen?
                    (let [pref? (if (some? prefer-enriched?)
                                  prefer-enriched?
                                  (not (contains? curated-prefer-existing-packages pkg-key)))
                          er    (doc-pipeline/enrich-and-emit!
                                  pkg-key
                                  {:mode             enrich-mode
                                   :prefer-enriched? pref?})]
                      (compact-map
                        {:mode            (:mode er)
                         :prefer-enriched? pref?
                         :stats           (:stats er)
                         :discovery-count (count (:discovery er))
                         :facades-count   (count (:facades er))
                         :seed            (:seed er)})))
        disc      (when-not gen?
                    (mapv #(select-keys % [:facade-ns :hash :ops-count])
                          (emit-disc/emit-discovery! pkg-key)))
        ver       (upd/verify! pkg-key)
        ver-sum   (compact-map (select-keys ver [:status :total :verified-schemas :missing :stale :stale-facades]))
        fac       (facade/verify-package-facades pkg-key {:delete-regen? true})
        fac-sum   (compact-map (assoc (select-keys fac [:ok :resources-in-deps? :failures])
                                      :count (count (:facades fac))))
        ut        (when run-tests?
                    (let [res (gate/run-unit-tests! pkg-key)]
                      (compact-map
                        (select-keys res (if (:passed? res)
                                           [:passed? :exit :hash :timestamp :summary]
                                           [:passed? :exit :hash :timestamp :summary :out :err])))))
        dur-ms    (long (/ (- (System/nanoTime) t0) 1000000))
        ok?       (and (= :ok (:status regen))
                       (= :ok (:status ver))
                       (true? (:ok fac))
                       (if run-tests? (true? (:passed? ut)) true))]
    (compact-map
      {:pkg-key     pkg-key
       :ok?         ok?
       :duration-ms dur-ms
       :regenerate  regen-sum
       :enrich      enrich
       :discovery   disc
       :verify      ver-sum
       :facades     fac-sum
       :unit-tests  ut})))

(defn status
  "Returns a concise progress snapshot of @suite-state without bulky nested blobs."
  []
  (let [{:keys [running? op started-at finished-at current total results]} @suite-state
        vals-seq (vals results)
        passed   (count (filter :ok? vals-seq))
        failed   (count (remove :ok? vals-seq))]
    (compact-map
      {:running?    (boolean running?)
       :op          op
       :started-at  started-at
       :finished-at finished-at
       :current     current
       :completed   (count results)
       :total       total
       :passed      passed
       :failed      failed
       :summary     (into (sorted-map)
                          (map (fn [[k v]] [k (summarize-blowout-entry v)]))
                          results)})))

(defn cancel!
  "Cooperatively cancels the active async suite run (if any) and interrupts its future."
  []
  (let [fut (:future @suite-state)]
    (swap! suite-state assoc :cancel? true)
    (when fut
      (future-cancel fut))
    (status)))

(defn- run-sequential-suite!
  ([op pkg-keys runner-fn]
   (run-sequential-suite! op pkg-keys runner-fn (random-uuid)))
  ([op pkg-keys runner-fn run-id]
   (let [started (str (java.time.Instant/now))]
     (reset! suite-state
             {:running?   true
              :cancel?    false
              :run-id     run-id
              :op         op
              :started-at started
              :total      (count pkg-keys)
              :results    (sorted-map)})
     (try
       (binding [*ns* *ns*]
         (loop [remaining (seq pkg-keys)]
           (when (and remaining
                      (not (or (:cancel? @suite-state)
                               (not= run-id (:run-id @suite-state))
                               (Thread/interrupted))))
             (let [pk (first remaining)]
               (when (= run-id (:run-id @suite-state))
                 (swap! suite-state assoc :current pk))
               (tel/log! :info ["suite" op "starting" pk])
               (let [res (try
                           (runner-fn pk)
                           (catch Throwable t
                             (tel/log! :error ["suite" op "failed" pk (ex-message t)])
                             (compact-map
                               {:pkg-key pk
                                :ok?     false
                                :error   (or (ex-message t) (str t))
                                :ex-data (ex-data t)
                                :trace   (mapv str (take 15 (.getStackTrace t)))})))]
                 (when (= run-id (:run-id @suite-state))
                   (swap! suite-state update :results assoc pk res))
                 (tel/log! :info ["suite" op "finished" pk {:ok? (:ok? res)}]))
               (recur (next remaining))))))
       (finally
         (swap! suite-state
                (fn [s]
                  (if (= run-id (:run-id s))
                    (-> s
                        (assoc :running? false
                               :finished-at (str (java.time.Instant/now)))
                        (dissoc :current))
                    s)))))
     (status))))

(defn blowout-all!
  "Runs blowout! sequentially over (active-packages opts) without aborting on first failure.
   Supports :async? true to execute in a background future tracked by suite-state."
  [& [{:keys [async?] :or {async? false} :as opts}]]
  (let [pkg-keys  (active-packages opts)
        pass-opts (dissoc opts :only :exclude :async?)
        run-id    (random-uuid)
        run!      #(run-sequential-suite! :blowout pkg-keys (fn [pk] (blowout! pk pass-opts)) run-id)]
    (if async?
      (if (:running? @suite-state)
        (throw (ex-info "A suite operation is already running" (status)))
        (let [fut (future (run!))]
          (swap! suite-state
                 #(if (= run-id (:run-id %))
                    (assoc % :future fut)
                    %))
          {:started? true
           :run-id   run-id
           :op       :blowout
           :total    (count pkg-keys)
           :packages pkg-keys}))
      (run!))))

(defn verify-all!
  "Runs upd/verify!, facade/verify-package-facades, and package-readme-stale?
   (no deletion, no LLM calls) across (active-packages opts)."
  [& [opts]]
  (let [pkg-keys (active-packages opts)]
    (run-sequential-suite!
      :verify
      pkg-keys
      (fn [pk]
        (let [ver           (upd/verify! pk)
              fac           (facade/verify-package-facades pk {:delete-regen? false})
              readme-stale? (readme/package-readme-stale? pk)
              ok?           (and (= :ok (:status ver))
                                 (true? (:ok fac))
                                 (not readme-stale?))]
          {:pkg-key       pk
           :ok?           ok?
           :readme-stale? readme-stale?
           :verify        (compact-map (select-keys ver [:status :total :verified-schemas :missing :stale :stale-facades]))
           :facades       (compact-map (assoc (select-keys fac [:ok :resources-in-deps? :failures])
                                              :count (count (:facades fac))))})))))

(defn test-all!
  "Runs gate/run-unit-tests! across (active-packages opts).
   Supports :async? true to execute in a background future tracked by suite-state."
  [& [{:keys [async?] :or {async? false} :as opts}]]
  (let [pkg-keys (active-packages opts)
        run!     #(run-sequential-suite!
                    :test
                    pkg-keys
                    (fn [pk]
                      (let [res (gate/run-unit-tests! pk)]
                        {:pkg-key    pk
                         :ok?        (true? (:passed? res))
                         :unit-tests (compact-map
                                       (select-keys res (if (:passed? res)
                                                          [:passed? :exit :hash :timestamp :summary]
                                                          [:passed? :exit :hash :timestamp :summary :out :err])))})))]
    (if async?
      (if (:running? @suite-state)
        (throw (ex-info "A suite operation is already running" (status)))
        (let [fut (future (run!))]
          (swap! suite-state assoc :future fut)
          {:started? true
           :op       :test
           :total    (count pkg-keys)
           :packages pkg-keys}))
      (run!))))

(defn audit-all!
  "Delegates to doc-pipeline/audit-all-packages and summarizes total ops, stubs,
   empty docstrings, unmatched Java methods, and dev/state/<pkg>/doc-cache.edn presence."
  []
  (let [audits   (doc-pipeline/audit-all-packages)
        enriched (mapv (fn [{:keys [pkg-key facades] :as entry}]
                         (let [pkg        (p/as-pkg pkg-key)
                               cache-file (io/file (:state-root pkg) "doc-cache.edn")]
                           (assoc entry :doc-cache? (.exists cache-file)
                                  :ops-count (reduce + 0 (map :ops-count facades))
                                  :stub-count (reduce + 0 (map :stub-count facades))
                                  :empty-count (reduce + 0 (map :empty-count facades))
                                  :unmatched-count (reduce + 0 (map (comp count :unmatched-java-methods) facades)))))
                       audits)]
    {:total-packages   (count enriched)
     :total-ops        (reduce + 0 (map :ops-count enriched))
     :total-stubs      (reduce + 0 (map :stub-count enriched))
     :total-empty      (reduce + 0 (map :empty-count enriched))
     :total-unmatched  (reduce + 0 (map :unmatched-count enriched))
     :missing-doc-cache (vec (keep #(when-not (:doc-cache? %) (:pkg-key %)) enriched))
     :packages         enriched}))
