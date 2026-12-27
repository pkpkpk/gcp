(ns gcp.global-strict-test
  (:require
    [clojure.string :as string]
    [clojure.test :refer :all]
    [gcp.dwim :as dwim]
    [gcp.global :as g]))

(defn- dummy-to-edn-nil
  [x]
  {:post [(g/strict! [:map [:x :int]] % :to-edn)]}
  (when x {:x x}))

(defn- dummy-to-edn-false
  [b]
  {:post [(g/strict! :boolean % :to-edn)]}
  b)

(defn- dummy-to-edn-invalid
  []
  {:post [(g/strict! [:map [:creationTime :int] [:startTime :int]] % :to-edn)]}
  {:creationTime 1733660000000
   :startTime    nil
   :secretNote   "TOP_SECRET_SQL_PAYLOAD"})

(deftest strict-mode-env-and-normalization-test
  (is (contains? #{:warn :throw :off} (g/resolve-strict-mode-env)))
  (is (= :throw (g/effective-strict-mode true nil)))
  (is (= :off (g/effective-strict-mode false nil)))
  (is (= :off (g/effective-strict-mode nil nil)))
  (is (= :warn (g/effective-strict-mode :warn :to-edn)))
  (is (= :throw (g/effective-strict-mode {:from-edn :throw :to-edn :warn} :from-edn)))
  (is (= :warn (g/effective-strict-mode {:from-edn :throw :to-edn :warn} :to-edn))))

(deftest strict-post-nil-and-false-bugfix-test
  (doseq [mode [:off false :warn :throw true]]
    (binding [g/*strict-mode* mode
              g/*strict-warning-handler* (constantly nil)]
      (is (nil? (dummy-to-edn-nil nil))
          (str "nil return from :to-edn must pass under mode " mode))
      (is (false? (dummy-to-edn-false false))
          (str "false return from boolean :to-edn must pass under mode " mode)))))

(deftest strict-warn-dedup-and-anonymized-report-test
  (g/reset-strict-warnings!)
  (let [reports (atom [])]
    (binding [g/*strict-mode* :warn
              g/*strict-warning-handler* #(swap! reports conj %)]
      (let [res1 (dummy-to-edn-invalid)
            res2 (dummy-to-edn-invalid)]
        ;; Return value is preserved intact under :warn
        (is (= 1733660000000 (:creationTime res1)))
        (is (= "TOP_SECRET_SQL_PAYLOAD" (:secretNote res1)))
        (is (= res1 res2))
        ;; Deduplicated across identical error fingerprints
        (is (= 1 (count @reports)))
        (let [{:keys [direction error-summary anonymized-edn equivalence-verified? issue-url]} (first @reports)]
          (is (= :to-edn direction))
          (is (true? equivalence-verified?))
          (is (not (string/includes? (str error-summary) "TOP_SECRET_SQL_PAYLOAD")))
          (is (not (string/includes? (str error-summary) "1733660000000")))
          (is (not (string/includes? anonymized-edn "TOP_SECRET_SQL_PAYLOAD")))
          (is (string/includes? issue-url "template=schema-mismatch.yml"))
          (is (not (string/includes? issue-url "TOP_SECRET_SQL_PAYLOAD")))))))

  (testing "broken warning handler never crashes user code"
    (g/reset-strict-warnings!)
    (binding [g/*strict-mode* :warn
              g/*strict-warning-handler* (fn [_] (throw (RuntimeException. "boom")))]
      (is (= nil (:startTime (dummy-to-edn-invalid)))))))

(deftest strict-throw-and-directional-map-test
  (testing ":throw throws ExceptionInfo on failure"
    (binding [g/*strict-mode* :throw]
      (is (thrown? clojure.lang.ExceptionInfo
            (dummy-to-edn-invalid)))))

  (testing "directional map throws on :from-edn but warns cleanly on :to-edn"
    (g/reset-strict-warnings!)
    (let [reports (atom [])]
      (binding [g/*strict-mode* {:from-edn :throw :to-edn :warn}
                g/*strict-warning-handler* #(swap! reports conj %)]
        (is (thrown? clojure.lang.ExceptionInfo
              (g/strict! [:map [:x :int]] {:x "bad"} :from-edn)))
        (is (= nil (:startTime (dummy-to-edn-invalid))))
        (is (= 1 (count @reports)))))))

(deftest strict-validator-cache-registry-invalidation-test
  (let [reg1 (malli.registry/composite-registry
               (g/get-all-schemas)
               {:gcp.test/dyn :int})
        reg2 (malli.registry/composite-registry
               (g/get-all-schemas)
               {:gcp.test/dyn :string})]
    (binding [g/*strict-mode* :throw
              g/*registry*    reg1]
      (is (true? (g/strict! :gcp.test/dyn 42)))
      (is (thrown? clojure.lang.ExceptionInfo (g/strict! :gcp.test/dyn "hi"))))
    (binding [g/*strict-mode* :throw
              g/*registry*    reg2]
      (is (true? (g/strict! :gcp.test/dyn "hi")))
      (is (thrown? clojure.lang.ExceptionInfo (g/strict! :gcp.test/dyn 42))))))

(deftest dwim-anonymize-call-test
  (let [compiled ((deref (ns-resolve 'gcp.dwim 'compile-arity-schemas))
                   {1 [:catn [:cfg [:map
                                    [:projectId :non-empty-string]
                                    [:query :non-empty-string]]]]})
        call     {:facade       'gcp.test/run-query
                  :cmd          ::run-query
                  :arity        1
                  :arity-schema (get compiled 1)
                  :argv         [{:projectId "SECRET_CORP_PROJECT"
                                  :query     ""
                                  :extraLeak "SECRET_EXTRA_VAL"}]}
        rep      (dwim/anonymize-call call)]
    (is (true? (:equivalence-verified? rep)))
    (is (= 1 (:arity rep)))
    (is (not (string/includes? (pr-str (:argv rep)) "SECRET_CORP_PROJECT")))
    (is (not (string/includes? (pr-str (:argv rep)) "extraLeak")))
    (is (not (string/includes? (pr-str (:argv rep)) "SECRET_EXTRA_VAL")))
    (is (not (string/includes? (:rendered rep) "SECRET_CORP_PROJECT")))
    (is (string/includes? (:rendered rep) "should be at least 1 character"))))

(deftest verify-schemas-env-and-default-test
  (is (boolean? (g/resolve-verify-schemas-env)))
  (is (false? g/*verify-schemas*)))

(deftest include-registry-verify-schemas-gating-test
  (let [orig-reg @#'g/*registry*
        unsafe-schema [:fn (fn [x] (int? x))]
        k :gcp.test.verify/UnsafeFn]
    (try
      (testing "default (*verify-schemas* false) skips EDN roundtrip check"
        (binding [g/*verify-schemas* false]
          (g/include-registry! "gcp.test.verify" {k unsafe-schema})
          (is (some? (g/get-schema k)))))

      (testing "assert-registry-keys! still runs when *verify-schemas* is false"
        (binding [g/*verify-schemas* false]
          (is (thrown? clojure.lang.ExceptionInfo
                (g/include-registry! "gcp.test.verify" {:unqualified :int})))))

      (testing "resetting registry before testing transactional rejection"
        (alter-var-root #'g/*registry* (constantly orig-reg))
        (is (nil? (g/get-schema k))))

      (testing "*verify-schemas* true throws :unsafe and does not pollute *registry*"
        (binding [g/*verify-schemas* true]
          (try
            (g/include-registry! "gcp.test.verify" {k unsafe-schema})
            (is false "expected ExceptionInfo for EDN-unsafe schema")
            (catch clojure.lang.ExceptionInfo ei
              (is (contains? (:unsafe (ex-data ei)) k)))))
        (is (nil? (g/get-schema k))))

      (finally
        (alter-var-root #'g/*registry* (constantly orig-reg))))))

(deftest verify-registry-arities-test
  (let [orig-reg @#'g/*registry*
        valid-k  :gcp.test.varity/Valid
        unsafe-k :gcp.test.varity/Unsafe
        unsafe-s [:fn (fn [x] (string? x))]]
    (try
      (testing "2-arity validates candidate map"
        (let [res (g/verify-registry! "gcp.test.varity" {valid-k [:map [:x :int]]})]
          (is (= 1 (:verified res)))
          (is (= "gcp.test.varity" (:registry-name res))))
        (is (thrown? clojure.lang.ExceptionInfo
              (g/verify-registry! "gcp.test.varity" {unsafe-k unsafe-s}))))

      (testing "1-arity accepts schema map"
        (is (= 1 (:verified (g/verify-registry! {valid-k [:map [:x :int]]}))))
        (is (thrown? clojure.lang.ExceptionInfo
              (g/verify-registry! {unsafe-k unsafe-s}))))

      (testing "1-arity accepts prefix and 0-arity checks all gcp.* entries"
        (binding [g/*verify-schemas* false]
          (g/include-registry! "gcp.test.varity" {valid-k [:map [:x :int]]}))
        (let [res (g/verify-registry! "gcp.test.varity")]
          (is (= 1 (:verified res)))
          (is (= "gcp.test.varity" (:registry-name res))))
        (is (= 1 (:verified (g/verify-registry! 'gcp.test.varity))))
        (is (= 1 (:verified (g/verify-registry! :gcp.test.varity))))
        (let [res0 (g/verify-registry!)]
          (is (pos? (:verified res0)))
          (is (= "*registry*" (:registry-name res0))))
        (binding [g/*verify-schemas* false]
          (g/include-registry! "gcp.test.varity" {unsafe-k unsafe-s}))
        (is (thrown? clojure.lang.ExceptionInfo
              (g/verify-registry! "gcp.test.varity")))
        (is (thrown? clojure.lang.ExceptionInfo
              (g/verify-registry!))))

      (finally
        (alter-var-root #'g/*registry* (constantly orig-reg))))))

(deftest include-registry-concurrent-no-lost-updates-test
  (let [orig-reg @#'g/*registry*
        n        40
        ks       (mapv #(keyword "gcp.test.concurrent" (str "T" %)) (range n))]
    (try
      (binding [g/*verify-schemas* false]
        (let [futs (mapv (fn [k]
                           (future
                             (g/include-registry! "gcp.test.concurrent" {k [:map [:v :int]]})))
                         ks)]
          (doseq [f futs] @f)))
      (is (every? #(some? (g/get-schema %)) ks)
          "concurrent include-registry! calls must not lose updates")
      (finally
        (alter-var-root #'g/*registry* (constantly orig-reg))))))
