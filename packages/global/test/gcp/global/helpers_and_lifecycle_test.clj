(ns gcp.global.helpers-and-lifecycle-test
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.global :as g])
  (:import
   (clojure.lang ExceptionInfo)
   (java.lang AutoCloseable)
   (java.util Collections HashMap)
   (java.util.concurrent TimeUnit)))

(definterface FakeBgResource
  (shutdown [])
  (shutdownNow [])
  (^boolean isShutdown [])
  (^boolean isTerminated [])
  (^boolean awaitTermination [^long timeout ^java.util.concurrent.TimeUnit unit]))

(defn- make-bg-resource
  [{:keys [terminated? shutdown? await-result throw-interrupt?]
    :or   {terminated? false shutdown? false await-result true throw-interrupt? false}}]
  (let [events (atom [])
        state  (atom {:terminated? terminated? :shutdown? shutdown?})]
    {:events events
     :state  state
     :client (reify
               AutoCloseable
               (close [_]
                 (swap! events conj :close)
                 (swap! state assoc :shutdown? true :terminated? true))

               FakeBgResource
               (shutdown [_]
                 (swap! events conj :shutdown)
                 (swap! state assoc :shutdown? true))
               (shutdownNow [_]
                 (swap! events conj :shutdown-now)
                 (swap! state assoc :shutdown? true :terminated? true))
               (isShutdown [_]
                 (boolean (:shutdown? @state)))
               (isTerminated [_]
                 (boolean (:terminated? @state)))
               (awaitTermination [_ timeout unit]
                 (swap! events conj [:await timeout unit])
                 (when throw-interrupt?
                   (throw (InterruptedException. "boom")))
                 (when await-result
                   (swap! state assoc :terminated? true))
                 (boolean await-result)))}))

(deftest assoc-map-schema-test
  (testing "updates raw :map schema preserving map props, entry props, and order"
    (let [orig [:map {:closed true :doc "Request"}
                [:a {:getter-doc "a doc" :setter-doc "a set"} :string]
                [:b :int]
                [:c {:optional true} :boolean]]
          res  (g/assoc-map-schema orig
                 :a [:ref :gcp.test/a-path]
                 :b :i32
                 :d :string)]
      (is (= [:map {:closed true :doc "Request"}
              [:a {:getter-doc "a doc" :setter-doc "a set"} [:ref :gcp.test/a-path]]
              [:b :i32]
              [:c {:optional true} :boolean]
              [:d :string]]
             res))))

  (testing "works on :map schema without map-level properties"
    (is (= [:map [:a :boolean] [:b :int]]
           (g/assoc-map-schema [:map [:a :string]] :a :boolean :b :int))))

  (testing "resolves keyword from gcp.global/*registry*"
    (binding [g/*registry* (malli.registry/composite-registry
                            g/*registry*
                            {:gcp.test/base [:map {:closed true}
                                             [:name {:doc "orig"} :string]
                                             [:count :int]]})]
      (is (= (pr-str [:map {:closed true}
                      [:name {:doc "orig"} [:re #"^projects/"]]
                      [:count :int]])
             (pr-str (g/assoc-map-schema :gcp.test/base :name [:re #"^projects/"]))))))

  (testing "throws on missing schema or non-:map schema"
    (is (thrown? ExceptionInfo (g/assoc-map-schema :gcp.test/does-not-exist :a :int)))
    (is (thrown? ExceptionInfo (g/assoc-map-schema [:vector :string] :a :int)))))

(deftest stringify-and-keywordize-keys-test
  (let [hash-map-big (into {} (map (fn [i] [(keyword (str "k" i)) i])) (range 20))
        jmap         (doto (HashMap.) (.put "a" 1) (.put "b" 2))
        unmod-jmap   (Collections/unmodifiableMap jmap)
        jmap-kw      (doto (HashMap.) (.put :x 10) (.put "y" 20))]
    (testing "stringify-keys 1-arity and 2-arity"
      (is (= {} (g/stringify-keys nil)))
      (is (= {} (g/stringify-keys {})))
      (is (= {"a" 1 "b" 2} (g/stringify-keys {:a 1 "b" 2})))
      (is (= {"a" 2 "b" 3} (g/stringify-keys {:a 1 :b 2} inc)))
      (is (= (into {} (map (fn [i] [(str "k" i) i])) (range 20))
             (g/stringify-keys hash-map-big)))
      (is (= {"x" 10 "y" 20} (g/stringify-keys jmap-kw)))
      (is (= {"x" 20 "y" 40} (g/stringify-keys jmap-kw #(* 2 %))))
      (is (= {"a" 1 "b" 2} (g/stringify-keys unmod-jmap)))
      (is (= {"a" 1 "b" 2} (g/stringify-keys [[:a 1] ["b" 2]])))
      (is (= {"a" 10 "b" 20} (g/stringify-keys [[:a 1] ["b" 2]] #(* 10 %)))))

    (testing "keywordize-keys 1-arity and 2-arity"
      (is (= {} (g/keywordize-keys nil)))
      (is (= {} (g/keywordize-keys {})))
      (is (= {:a 1 :b 2} (g/keywordize-keys {"a" 1 :b 2})))
      (is (= {:a 2 :b 3} (g/keywordize-keys {"a" 1 "b" 2} inc)))
      (is (= {:a 1 :b 2} (g/keywordize-keys jmap)))
      (is (= {:a 10 :b 20} (g/keywordize-keys jmap #(* 10 %))))
      (is (= {:a 1 :b 2} (g/keywordize-keys unmod-jmap)))
      (is (= {:a 1 :b 2} (g/keywordize-keys [["a" 1] [:b 2]])))
      (is (= {:a 2 :b 3} (g/keywordize-keys [["a" 1] [:b 2]] inc))))))

(deftest close!-test
  (testing "nil-safe"
    (is (nil? (g/close! nil)))
    (is (nil? (g/close! nil {:timeout-ms 100}))))

  (testing "plain AutoCloseable"
    (let [closed (atom 0)
          ac     (reify AutoCloseable (close [_] (swap! closed inc)))]
      (is (nil? (g/close! ac)))
      (is (nil? (g/close! ac)))
      (is (= 2 @closed))))

  (testing "BackgroundResource default close and idempotent re-close when terminated"
    (let [{:keys [events client]} (make-bg-resource {})]
      (is (nil? (g/close! client)))
      (is (nil? (g/close! client)))
      (is (= [:close] @events))))

  (testing "timeout-ms awaits termination without shutdownNow when done"
    (let [{:keys [events client]} (make-bg-resource {:await-result true})]
      (is (nil? (g/close! client {:timeout-ms 500})))
      (is (= [:shutdown [:await 500 TimeUnit/MILLISECONDS]] @events))))

  (testing "timeout-ms calls shutdownNow on timeout when :force? true (default)"
    (let [{:keys [events client]} (make-bg-resource {:await-result false})]
      (is (nil? (g/close! client {:timeout-ms 250})))
      (is (= [:shutdown [:await 250 TimeUnit/MILLISECONDS] :shutdown-now] @events))))

  (testing "timeout-ms respects :force? false"
    (let [{:keys [events client]} (make-bg-resource {:await-result false})]
      (is (nil? (g/close! client {:timeout-ms 250 :force? false})))
      (is (= [:shutdown [:await 250 TimeUnit/MILLISECONDS]] @events))))

  (testing "already-shutdown resource skips shutdown() on timeout path"
    (let [{:keys [events client]} (make-bg-resource {:shutdown? true :await-result true})]
      (is (nil? (g/close! client {:timeout-ms 100})))
      (is (= [[:await 100 TimeUnit/MILLISECONDS]] @events))))

  (testing "InterruptedException restores interrupt flag and calls shutdownNow"
    (let [{:keys [events client]} (make-bg-resource {:throw-interrupt? true})
          res  (g/close! client {:timeout-ms 100})
          int? (Thread/interrupted)]
      (is (nil? res))
      (is (true? int?))
      (is (= [:shutdown [:await 100 TimeUnit/MILLISECONDS] :shutdown-now] @events))))

  (testing "non-closeable object throws ExceptionInfo"
    (is (thrown? ExceptionInfo (g/close! (Object.))))))

(deftest with-client-test
  (testing "single and multiple bindings close in reverse order"
    (let [order (atom [])
          mk    (fn [label]
                  (reify AutoCloseable
                    (close [_] (swap! order conj label))))]
      (is (= :done
             (g/with-client [a (mk :a)
                             b (mk :b)]
               (swap! order conj :body)
               :done)))
      (is (= [:body :b :a] @order))))

  (testing "closes on exception"
    (let [closed (atom false)
          ac     (reify AutoCloseable (close [_] (reset! closed true)))]
      (is (thrown-with-msg? RuntimeException #"fail"
            (g/with-client [c ac]
              (throw (RuntimeException. "fail")))))
      (is (true? @closed))))

  (testing "optional leading options map"
    (let [{:keys [events client]} (make-bg-resource {:await-result false})]
      (is (= :ok
             (g/with-client {:timeout-ms 123} [c client]
               :ok)))
      (is (= [:shutdown [:await 123 TimeUnit/MILLISECONDS] :shutdown-now] @events)))))
