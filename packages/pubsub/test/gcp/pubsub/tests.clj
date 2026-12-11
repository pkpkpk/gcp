(ns gcp.pubsub.tests
  (:require
   clojure.test
   gcp.pubsub.tests.crud-tests
   gcp.pubsub.tests.dwim-tests))

(defn run-tests []
  (clojure.test/run-tests 'gcp.pubsub.tests.dwim-tests
                          'gcp.pubsub.tests.crud-tests))

(comment
  (do (require :reload 'gcp.pubsub.tests) (in-ns 'gcp.pubsub.tests))

  (run-tests))
