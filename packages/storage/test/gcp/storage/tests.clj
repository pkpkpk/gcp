(ns gcp.storage.tests
  (:require
   clojure.test
   gcp.storage.tests.arity-fuzz
   gcp.storage.tests.crud-tests
   gcp.storage.tests.dwim-test))

(defn run-tests []
  (clojure.test/run-tests 'gcp.storage.tests.dwim-test
                          'gcp.storage.tests.crud-tests
                          'gcp.storage.tests.arity-fuzz))

(comment
  (do (require :reload 'gcp.storage.tests) (in-ns 'gcp.storage.tests))

  (run-tests))
