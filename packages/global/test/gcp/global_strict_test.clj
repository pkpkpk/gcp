(ns gcp.global-strict-test
  (:require
    [clojure.string :as string]
    [clojure.test :refer :all]
    [gcp.dwim :as dwim]
    [gcp.global :as g]
    [gcp.global.discovery :as disc]
    [gcp.global.manifest :as manifest]
    [malli.core :as m])
  (:import
    (java.lang.ref SoftReference)
    (java.util.concurrent CompletableFuture ExecutionException Future TimeUnit)))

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

(deftest return-contract-schema-and-normalize-test
  (testing "canonical shapes validate"
    (doseq [c [{:schema :gcp.test/Item}
               {:schema :gcp.test/Item :nullable? true :doc "may be nil"}
               {:schema :nil}
               {:collection :lazy-seq :schema :gcp.test/Item}
               {:collection :vector :schema :string}
               {:future :operation-future :schema :gcp.test/Resp :metadata :gcp.test/Meta}
               {:future :operation-future :schema :nil}
               {:future :completable-future :schema :gcp.test/Resp}
               {:handle true :class 'java.io.InputStream :doc "raw stream"}]]
      (is (true? (g/valid-return-contract? c)) (pr-str c))))
  (testing "legacy shapes do not pass canonical schema but normalize cleanly"
    (is (false? (g/valid-return-contract? {:lazy-seq :gcp.test/Item})))
    (is (= {:collection :lazy-seq :schema :gcp.test/Item}
           (g/normalize-return-contract {:lazy-seq :gcp.test/Item})))
    (is (= {:schema :nil}
           (g/normalize-return-contract {:doc "nil"})))
    (is (= {:future :operation-future :schema :nil :metadata :gcp.test/Meta}
           (g/normalize-return-contract
             "wrapped OperationFuture (@fut -> nil; g/operation-metadata -> :gcp.test/Meta)")))
    (is (= {:future :operation-future :schema :gcp.test/Resp :metadata :gcp.test/Meta}
           (g/normalize-return-contract
             {:schema :gcp.test/Resp
              :doc    "wrapped OperationFuture (@fut -> EDN; g/operation-metadata -> :gcp.test/Meta)"})))))

(deftest check-return-runtime-modes-and-deferred-test
  (let [reg (malli.registry/composite-registry
              (g/get-all-schemas)
              {:gcp.test/Item [:map {:closed true} [:id :int]]
               :gcp.test/Meta [:map {:closed true} [:pct :int]]})]
    (binding [g/*registry* reg]
      (testing ":off is a zero-overhead passthrough"
        (binding [g/*strict-mode* :off]
          (is (= :raw (g/check-return! {:schema :gcp.test/Item} :raw)))
          (let [s (list :bad)]
            (is (identical? s (g/check-return! {:collection :lazy-seq :schema :gcp.test/Item} s))))))

      (testing "unary and :nil under :throw"
        (binding [g/*strict-mode* :throw]
          (is (= {:id 1} (g/check-return! {:schema :gcp.test/Item} {:id 1})))
          (is (nil? (g/check-return! {:schema :gcp.test/Item :nullable? true} nil)))
          (is (nil? (g/check-return! {:schema :nil} nil)))
          (is (thrown? clojure.lang.ExceptionInfo
                (g/check-return! {:schema :gcp.test/Item} nil)))
          (is (thrown? clojure.lang.ExceptionInfo
                (g/check-return! {:schema :gcp.test/Item} {:id "nope"})))
          (is (thrown? clojure.lang.ExceptionInfo
                (g/check-return! {:schema :nil} {:id 1})))))

      (testing ":lazy-seq stays lazy and validates elements only on consumption"
        (binding [g/*strict-mode* :throw]
          (let [seen (atom 0)
                make-src (fn step [i]
                           (lazy-seq
                             (when (< i 3)
                               (swap! seen inc)
                               (cons (if (= i 1) {:id "bad"} {:id i})
                                     (step (inc i))))))
                wrapped (g/check-return! {:collection :lazy-seq :schema :gcp.test/Item} (make-src 0))]
            (is (= 0 @seen) "must not realize eagerly")
            (is (= {:id 0} (first wrapped)))
            (is (= 1 @seen))
            (is (thrown? clojure.lang.ExceptionInfo (second wrapped))))))

      (testing ":operation-future checks IOperationFuture immediately and validates deref + metadata lazily"
        (binding [g/*strict-mode* :throw]
          (is (thrown? clojure.lang.ExceptionInfo
                (g/check-return! {:future :operation-future :schema :gcp.test/Item}
                                 (CompletableFuture/completedFuture {:id 1}))))
          (let [make-op (fn [v m]
                          (let [cf (CompletableFuture/completedFuture v)]
                            (reify
                              clojure.lang.IDeref (deref [_] (.get cf))
                              clojure.lang.IBlockingDeref (deref [_ _ _] (.get cf))
                              clojure.lang.IPending (isRealized [_] true)
                              Future
                              (cancel [_ _] false)
                              (isCancelled [_] false)
                              (isDone [_] true)
                              (get [_] (.get cf))
                              (get [_ _ _] (.get cf))
                              g/IOperationFuture
                              (operation-future [_] cf)
                              (operation-name [_] "ops/1")
                              (operation-metadata [_] m)
                              (peek-operation-metadata [_] m))))
                good-op (make-op {:id 1} {:pct 50})
                wrapped (g/check-return! {:future :operation-future :schema :gcp.test/Item :metadata :gcp.test/Meta}
                                         good-op)
                bad-op  (make-op {:id "bad"} {:pct "nope"})
                wrapped-bad (g/check-return! {:future :operation-future :schema :gcp.test/Item :metadata :gcp.test/Meta}
                                             bad-op)]
            (is (satisfies? g/IOperationFuture wrapped))
            (is (= {:id 1} @wrapped))
            (is (= {:pct 50} (g/operation-metadata wrapped)))
            (is (thrown? clojure.lang.ExceptionInfo @wrapped-bad))
            (is (thrown? clojure.lang.ExceptionInfo (g/operation-metadata wrapped-bad))))))

      (testing ":completable-future checks type immediately and validates on completion"
        (binding [g/*strict-mode* :throw]
          (is (thrown? clojure.lang.ExceptionInfo
                (g/check-return! {:future :completable-future :schema :gcp.test/Item} :not-a-future)))
          (let [ok-fut (g/check-return! {:future :completable-future :schema :gcp.test/Item}
                                        (CompletableFuture/completedFuture {:id 7}))]
            (is (= {:id 7} (.get ok-fut))))
          (let [bad-fut (g/check-return! {:future :completable-future :schema :gcp.test/Item}
                                         (CompletableFuture/completedFuture {:id "bad"}))]
            (is (thrown? ExecutionException (.get bad-fut))))))

      (testing ":handle validates class instance"
        (binding [g/*strict-mode* :throw]
          (is (= "ok" (g/check-return! {:handle true :class 'java.lang.String} "ok")))
          (is (thrown? clojure.lang.ExceptionInfo
                (g/check-return! {:handle true :class 'java.lang.Integer} "nope"))))))))

(deftest command-fn-schema-and-discover-contract-test
  (let [cmd {:facade  'gcp.test/sample-op
             :cmd     :gcp.test/SampleOp
             :arities {0 [:catn]
                       1 [:altn
                          [:by-id [:catn [:id :int]]]
                          [:by-name [:catn [:name :string]]]]}
             :returns {:schema :gcp.test/Item :nullable? true}}
        fn-s (dwim/command->fn-schema cmd)]
    (is (= [:function
            [:=> [:cat] [:maybe :gcp.test/Item]]
            [:=> [:cat [:or :int :string]] [:maybe :gcp.test/Item]]]
           fn-s))))

(deftest minimal-sci-options-test
  (testing "mopts omits eager :namespaces and compiles :fn schemas using SCI built-in clojure.core"
    (let [sci-opts (::m/sci-options (g/mopts))]
      (is (not (contains? sci-opts :namespaces)))
      (is (map? (:classes sci-opts))))
    (is (g/valid? (g/float-range {:base :f32 :min 0.0 :max 1.0}) 0.5))
    (is (not (g/valid? (g/float-range {:base :f32 :min 0.0 :max 1.0}) 1.5)))
    (is (g/valid? (g/duration-range {:min-ms 100 :max-ms 5000}) (java.time.Duration/ofMillis 500)))
    (is (not (g/valid? (g/duration-range {:min-ms 100 :max-ms 5000}) (java.time.Duration/ofMillis 10))))
    (let [mutual-ex [:fn '(fn [m] (<= (count (filter (set (keys m)) #{:a :b})) 1))]]
      (is (g/valid? mutual-ex {:a 1}))
      (is (not (g/valid? mutual-ex {:a 1 :b 2}))))))

(deftest validator-cache-soft-ref-and-invalidation-test
  (let [s [:map [:k :int]]
        cached-validator #'g/cached-validator
        cache-atom       @#'g/*validator-cache
        reg-ver-atom     @#'g/*registry-version]
    (binding [g/*strict-mode* :throw]
      (let [v1 (cached-validator s)
            v2 (cached-validator s)
            entry (get-in @cache-atom [:validators s])]
        (is (instance? SoftReference entry))
        (is (identical? v1 v2)))
      (let [prev-ver @reg-ver-atom]
        (g/include-registry! "gcp.global.strict-test" {:gcp.global.strict-test/marker :int})
        (is (> @reg-ver-atom prev-ver))
        (let [v3 (cached-validator :gcp.global.strict-test/marker)]
          (is (true? (v3 1)))
          (is (= @reg-ver-atom (:version @cache-atom))))))))

(deftest library-version-and-issue-url-test
  (testing "infer-artifact-name resolves multi-segment gcp.* identifiers"
    (is (= "gcp.storage" (manifest/infer-artifact-name :gcp.storage.transfer-manager/UploadJob)))
    (is (= "gcp.iam-policy" (manifest/infer-artifact-name :gcp.iam-policy.policies/Policy)))
    (is (= "gcp.bigquery" (manifest/infer-artifact-name 'gcp.bigquery/query)))
    (is (= "gcp.global" (manifest/infer-artifact-name :gcp.global/ReturnContract)))
    (is (nil? (manifest/infer-artifact-name :other/Thing))))
  (testing "library-version defaults cleanly and is wired into schema-mismatch issue URLs"
    (manifest/clear-version-cache!)
    (is (string? (manifest/library-version :gcp.global/ReturnContract)))
    (with-redefs [manifest/library-version (constantly "2.82.0.2")]
      (let [url (g/build-schema-mismatch-issue-url
                  {:schema :gcp.storage/BucketInfo
                   :direction :to-edn
                   :error-summary "mismatch"
                   :anonymized-edn "{}"
                   :equivalence-verified? true})]
        (is (string/includes? url "library_version=2.82.0.2"))
        (is (not (string/includes? url "library_version=unknown")))))))

(deftest check-return-macro-prod-noop-test
  (testing "check-return! macro does not evaluate contract expression when *strict-mode* is :off"
    (binding [g/*strict-mode* :off]
      (is (= :ok
             (g/check-return! (throw (ex-info "should-not-eval" {})) :ok))))))

(deftest global-execute-multimethod-test
  (testing ":default rejects missing :op and unregistered :op with namespace hint"
    (is (thrown-with-msg? clojure.lang.ExceptionInfo #"without an :op key"
                          (g/execute! {:foo 1})))
    (is (thrown-with-msg? clojure.lang.ExceptionInfo #"Ensure namespace gcp\.fake\.ns"
                          (g/execute! {:op :gcp.fake.ns/UnregisteredOp}))))

  (testing "g/execute! dispatches to g/-execute! and checks :returns only when strict mode is active"
    (let [op :gcp.test.exec/EchoItem]
      (try
        (dwim/register-command! {:cmd     op
                                 :facade  'gcp.test.exec/echo-item
                                 :arities {1 [:catn [:item :any]]}
                                 :returns {:schema [:map [:id :int]]}})
        (defmethod g/-execute! op [{:keys [item]}] item)
        (binding [g/*strict-mode* :off]
          (is (= {:id "raw-ok-when-off"}
                 (g/execute! {:op op :item {:id "raw-ok-when-off"}}))))
        (binding [g/*strict-mode* :throw]
          (is (= {:id 42}
                 (g/execute! {:op op :item {:id 42}})))
          (is (thrown? clojure.lang.ExceptionInfo
                       (g/execute! {:op op :item {:id "bad"}}))))
        (finally
          (remove-method g/-execute! op)
          (swap! dwim/*commands* dissoc op))))))
