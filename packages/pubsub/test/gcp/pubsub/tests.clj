(ns gcp.pubsub.tests
  (:require
   clojure.test
   gcp.pubsub.tests.aux-tests
   gcp.pubsub.tests.dwim-tests))

(defn run-unit-tests []
  (clojure.test/run-tests 'gcp.pubsub.tests.dwim-tests
                          'gcp.pubsub.tests.aux-tests))

(defn run-cloud-tests []
  (require 'gcp.pubsub.tests.crud-tests)
  (clojure.test/run-tests 'gcp.pubsub.tests.crud-tests))

(defn run-tests []
  (require 'gcp.pubsub.tests.crud-tests)
  (clojure.test/run-tests 'gcp.pubsub.tests.dwim-tests
                          'gcp.pubsub.tests.aux-tests
                          'gcp.pubsub.tests.crud-tests))

(comment
  (do (require :reload 'gcp.pubsub.tests) (in-ns 'gcp.pubsub.tests))

  (run-tests))
