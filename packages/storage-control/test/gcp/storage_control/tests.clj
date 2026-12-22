(ns gcp.storage-control.tests
  (:require
   [clojure.test :as t]
   [gcp.storage-control-test]))

(defn run-unit-tests []
  (t/run-tests 'gcp.storage-control-test))

(defn run-tests []
  (run-unit-tests))
