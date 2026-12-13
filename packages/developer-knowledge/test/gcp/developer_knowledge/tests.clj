(ns gcp.developer-knowledge.tests
  (:require
   clojure.test
   gcp.developer-knowledge.tests.live-api-tests))

(defn run-tests []
  (clojure.test/run-tests 'gcp.developer-knowledge.tests.live-api-tests))

(comment
  (do (require :reload 'gcp.developer-knowledge.tests) (in-ns 'gcp.developer-knowledge.tests))

  (run-tests))
