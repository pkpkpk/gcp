(ns gcp.genai.tests
  (:require
   [clojure.test :as t]
   [gcp.genai.load-test]))

(defn run-unit-tests []
  (t/run-tests 'gcp.genai.load-test))

(defn run-tests []
  (run-unit-tests))
