(ns gcp.global.operation-future-test
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.global :as g])
  (:import
   (java.util.concurrent CompletableFuture ExecutionException Future TimeUnit)))

(definterface FakeOpFuture
  (getName [])
  (getMetadata [])
  (peekMetadata []))

(defn- make-fake-op-future
  [^CompletableFuture cf op-name meta-val peek-val]
  (reify
    Future
    (cancel [_ may-interrupt?] (.cancel cf (boolean may-interrupt?)))
    (isCancelled [_] (.isCancelled cf))
    (isDone [_] (.isDone cf))
    (get [_] (.get cf))
    (get [_ timeout unit] (.get cf (long timeout) ^TimeUnit unit))

    FakeOpFuture
    (getName [_] op-name)
    (getMetadata [_] meta-val)
    (peekMetadata [_] peek-val)))

(deftest wrap-operation-future-deref-and-memoize-test
  (testing "@fut and .get transform via resp->edn and memoize conversion"
    (let [calls (atom 0)
          cf    (CompletableFuture/completedFuture "raw-payload")
          wrapped (g/wrap-operation-future
                    cf
                    (fn [v]
                      (swap! calls inc)
                      {:converted v}))]
      (is (true? (realized? wrapped)))
      (is (= {:converted "raw-payload"} @wrapped))
      (is (= {:converted "raw-payload"} (.get ^Future wrapped)))
      (is (= {:converted "raw-payload"} (.get ^Future wrapped 100 TimeUnit/MILLISECONDS)))
      (is (= 1 @calls))
      (is (identical? cf (g/operation-future wrapped))))))

(deftest wrap-operation-future-blocking-deref-test
  (testing "timed deref returns timeout-val when incomplete and EDN when completed"
    (let [cf (CompletableFuture.)
          wrapped (g/wrap-operation-future cf (fn [v] {:ok v}))]
      (is (false? (realized? wrapped)))
      (is (= ::timeout (deref wrapped 20 ::timeout)))
      (.complete cf 42)
      (is (true? (realized? wrapped)))
      (is (= {:ok 42} (deref wrapped 100 ::timeout))))))

(deftest wrap-operation-future-cancel-test
  (testing ".cancel and .isCancelled delegate to underlying future"
    (let [cf (CompletableFuture.)
          wrapped (g/wrap-operation-future cf identity)]
      (is (false? (.isCancelled ^Future wrapped)))
      (is (true? (.cancel ^Future wrapped true)))
      (is (true? (.isCancelled ^Future wrapped)))
      (is (true? (.isDone ^Future wrapped))))))

(deftest wrap-operation-future-empty-test
  (testing "Empty LRO responses unwrap to nil and are distinguishable from timeout"
    (let [cf (CompletableFuture/completedFuture :empty-proto)
          wrapped (g/wrap-operation-future cf (constantly nil) (fn [m] {:meta m}))]
      (is (nil? @wrapped))
      (is (nil? (deref wrapped 100 ::timeout))))))

(deftest wrap-operation-future-exception-test
  (testing "ExecutionException propagates with original cause"
    (let [cause (IllegalStateException. "boom")
          cf (CompletableFuture/failedFuture cause)
          wrapped (g/wrap-operation-future cf identity)]
      (try
        @wrapped
        (is false "Expected ExecutionException")
        (catch ExecutionException e
          (is (identical? cause (ex-cause e))))))))

(deftest wrap-operation-future-metadata-test
  (testing "operation-name, operation-metadata, and peek-operation-metadata work with Future-wrapped and nil metadata"
    (let [cf (CompletableFuture/completedFuture "done")
          meta-fut (CompletableFuture/completedFuture {:pct 50})
          op (make-fake-op-future cf "operations/123" meta-fut nil)
          wrapped (g/wrap-operation-future op (fn [v] {:res v}) (fn [m] (assoc m :edn? true)))]
      (is (identical? op (g/operation-future wrapped)))
      (is (= "operations/123" (g/operation-name wrapped)))
      (is (= {:pct 50 :edn? true} (g/operation-metadata wrapped)))
      (is (nil? (g/peek-operation-metadata wrapped))))
    (let [cf (CompletableFuture/completedFuture "done")
          op (make-fake-op-future cf "operations/456" {:pct 100} (CompletableFuture/completedFuture {:pct 75}))
          wrapped (g/wrap-operation-future op identity (fn [m] (assoc m :edn? true)))]
      (is (= {:pct 100 :edn? true} (g/operation-metadata wrapped)))
      (is (= {:pct 75 :edn? true} (g/peek-operation-metadata wrapped)))))
  (testing "plain CompletableFuture throws UnsupportedOperationException on op-metadata methods"
    (let [wrapped (g/wrap-operation-future (CompletableFuture/completedFuture "x") identity)]
      (is (thrown? UnsupportedOperationException (g/operation-name wrapped)))
      (is (thrown? UnsupportedOperationException (g/operation-metadata wrapped)))
      (is (thrown? UnsupportedOperationException (g/peek-operation-metadata wrapped))))))
