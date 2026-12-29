(ns gcp.bigquery.tests
  (:require clojure.test
            [gcp.bigquery :as bq]
            gcp.bigquery.tests.aux-tests
            gcp.bigquery.tests.crud-tests
            gcp.bigquery.tests.qpv-tests
            gcp.bigquery.tests.dwim-tests
            gcp.bigquery.tests.field-tests
            gcp.bigquery.tests.iam-tests
            [gcp.global :as g]))

(defn run-unit-tests []
  (clojure.test/run-tests 'gcp.bigquery.tests.dwim-tests
                          'gcp.bigquery.tests.qpv-tests
                          'gcp.bigquery.tests.field-tests
                          'gcp.bigquery.tests.aux-tests))

(defn run-cloud-tests []
  (clojure.test/run-tests 'gcp.bigquery.tests.crud-tests
                          'gcp.bigquery.tests.iam-tests))

(defn run-tests []
  (clojure.test/run-tests 'gcp.bigquery.tests.dwim-tests
                          'gcp.bigquery.tests.qpv-tests
                          'gcp.bigquery.tests.crud-tests
                          'gcp.bigquery.tests.field-tests
                          'gcp.bigquery.tests.iam-tests
                          'gcp.bigquery.tests.aux-tests))

(comment
  (do (require :reload 'gcp.bigquery.tests) (in-ns 'gcp.bigquery.tests))

  (run-tests)

  )