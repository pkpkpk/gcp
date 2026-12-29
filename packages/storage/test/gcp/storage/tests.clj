(ns gcp.storage.tests
  (:require
   [clojure.test :as t]
   gcp.storage.aux.aux-unit-test
   gcp.storage.aux.hive-writer-unit-test
   gcp.storage.multipart-upload-test
   gcp.storage.tests.crud-tests
   gcp.storage.tests.dwim-test
   gcp.storage.tests.transfer-manager-test))

(defn run-unit-tests []
  (t/run-tests 'gcp.storage.tests.dwim-test
               'gcp.storage.multipart-upload-test
               'gcp.storage.aux.aux-unit-test
               'gcp.storage.aux.hive-writer-unit-test
               'gcp.storage.tests.transfer-manager-test))

(defn run-cloud-tests []
  (t/run-tests 'gcp.storage.tests.crud-tests))

(defn run-tests []
  (require 'gcp.storage.tests.arity-fuzz)
  (t/run-tests 'gcp.storage.tests.dwim-test
               'gcp.storage.multipart-upload-test
               'gcp.storage.aux.aux-unit-test
               'gcp.storage.aux.hive-writer-unit-test
               'gcp.storage.tests.crud-tests
               'gcp.storage.tests.arity-fuzz
               'gcp.storage.tests.transfer-manager-test))

(comment
  (do (require :reload 'gcp.storage.tests) (in-ns 'gcp.storage.tests))

  (run-tests))
