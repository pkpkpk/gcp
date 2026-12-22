(ns gcp.developer-knowledge.tests
  (:require
   [clojure.test :as t]
   [gcp.developer-knowledge :as dk]
   gcp.developer-knowledge.tests.live-api-tests))

(t/deftest facade-metadata-test
  (t/testing "discover and build-info return maps"
    (t/is (fn? dk/discover))
    (t/is (fn? dk/build-info))
    (t/is (map? (dk/discover)))
    (t/is (= 'gcp.developer-knowledge (:package (dk/discover))))
    (t/is (map? (dk/build-info)))))

(defn run-unit-tests []
  (t/run-tests 'gcp.developer-knowledge.tests))

(defn run-cloud-tests []
  (t/run-tests 'gcp.developer-knowledge.tests.live-api-tests))

(defn run-tests []
  (t/run-tests 'gcp.developer-knowledge.tests
               'gcp.developer-knowledge.tests.live-api-tests))

(comment
  (do (require :reload 'gcp.developer-knowledge.tests) (in-ns 'gcp.developer-knowledge.tests))

  (run-tests))
