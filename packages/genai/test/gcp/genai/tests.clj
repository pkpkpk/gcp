(ns gcp.genai.tests
  (:require
   [clojure.test :as t]
   [gcp.genai.cloud-test]
   [gcp.genai.load-test]
   [gcp.genai.unit-test]))

(defn run-unit-tests []
  (t/run-tests 'gcp.genai.load-test 'gcp.genai.unit-test))

(defn run-cloud-tests []
  (t/run-tests 'gcp.genai.cloud-test))

(defn run-tests []
  (run-unit-tests))
