(ns gcp.storage-control.tests
  (:require
   [clojure.test :as t]
   [gcp.storage-control-test]))

(defn run-unit-tests []
  (t/run-tests 'gcp.storage-control-test))

(defn run-cloud-tests []
  {:test 0 :pass 0 :fail 0 :error 0 :type :summary :skipped true})

(defn run-tests []
  (run-unit-tests))
