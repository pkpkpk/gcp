(ns gcp.bigquery.generators
  (:require gcp.gen
            [gcp.global :as g]
            [gcp.bigquery.custom :as custom]
            [clojure.test :refer [deftest is testing]]
            [clojure.test.check :as tc]
            [clojure.test.check.generators :as gen]
            [clojure.test.check.properties :as prop]
            [clojure.test.check.generators :as gen])
  (:import (java.time Instant LocalDate LocalDateTime ZoneOffset)))

(defn- optional-gen
  [generator]
  (when-not (gen/generator? generator)
    (prn :invalid-optional-generator generator))
  (let [result (gen/one-of [(gen/return ::absent) generator])]
    (when-not (gen/generator? result)
      (prn :invalid-optional-result result))
    result))

(defn- add-optional
  [m k v]
  (if (= ::absent v)
    m
    (assoc m k v)))

(defn field-generator
  ([] (field-generator 2))
  ([depth]
   (let [types (cond-> ["BYTES" "STRING" "INTEGER" "FLOAT"
                        "NUMERIC" "BIGNUMERIC" "BOOLEAN" "TIMESTAMP"
                        "DATE" "GEOGRAPHY" "TIME" "DATETIME" "JSON"
                        "INTERVAL" "RANGE" "BOOL" "INT64" "FLOAT64"]
                       (pos? depth) (into ["RECORD" "STRUCT"]))
         policy-tags-gen (gcp.gen/generator (g/schema [:ref :gcp.bigquery/PolicyTags]))]
     (gen/let [type (gen/elements types)
               name (gen/fmap #(str "f" %) (gen/choose 0 999999))
               description (optional-gen gen/string-alphanumeric)
               default-expression (optional-gen (gen/elements ["1" "CURRENT_DATE()" "NULL" "'value'"]))
               mode (optional-gen (gen/elements ["NULLABLE" "REQUIRED" "REPEATED"]))
               collation (if (= "STRING" type)
                           (optional-gen (gen/elements ["und:ci" ""]))
                           (gen/return ::absent))
               max-length (if (#{"STRING" "BYTES"} type)
                            (optional-gen (gen/choose 0 10000))
                            (gen/return ::absent))
               precision-scale (if (#{"NUMERIC" "BIGNUMERIC"} type)
                                 (gen/one-of
                                   [(gen/let [scale (gen/choose 0 (if (= "NUMERIC" type) 9 38))
                                              precision (gen/choose
                                                          (inc scale)
                                                          (+ scale (if (= "NUMERIC" type) 29 38)))]
                                      [precision scale])
                                    (gen/let [precision (gen/choose 1 (if (= "NUMERIC" type) 29 38))]
                                      [precision ::absent])])
                                 (gen/return [::absent ::absent]))
               range-element-type (if (= "RANGE" type)
                                    (gen/elements ["TIMESTAMP" "DATE" "DATETIME"])
                                    (gen/return ::absent))
               policy-tags (optional-gen policy-tags-gen)
               sub-fields (if (#{"RECORD" "STRUCT"} type)
                            (gen/vector (field-generator (dec depth)) 1 2)
                            (gen/return ::absent))]
       (let [[precision scale] precision-scale]
         (-> {:name name :type type}
             (add-optional :description description)
             (add-optional :defaultValueExpression default-expression)
             (add-optional :mode mode)
             (add-optional :collation collation)
             (add-optional :maxLength max-length)
             (add-optional :precision precision)
             (add-optional :scale scale)
             (add-optional :rangeElementType range-element-type)
             (add-optional :policyTags policy-tags)
             (add-optional :subFields sub-fields)))))))

(def Legacy->Standard
  {"BIGNUMERIC" "BIGNUMERIC",
   "BOOLEAN" "BOOL",
   "BYTES" "BYTES",
   "DATE" "DATE",
   "DATETIME" "DATETIME",
   "FLOAT" "FLOAT64",
   "GEOGRAPHY" "GEOGRAPHY",
   "INTEGER" "INT64",
   "INTERVAL" "INTERVAL",
   "JSON" "JSON",
   "NUMERIC" "NUMERIC",
   "RANGE" "RANGE",
   "RECORD" "STRUCT",
   "STRING" "STRING",
   "TIME" "TIME",
   "TIMESTAMP" "TIMESTAMP"})

(defn standardize-type
  [{:keys [type subFields] :as field}]
  (cond-> (assoc field :type (get Legacy->Standard type type))
          (seq subFields) (assoc :subFields (mapv standardize-type subFields))))

(deftest Field-proptest
  (let [res (tc/quick-check
              250
              (prop/for-all [field (field-generator)]
                (= (standardize-type field)
                   (standardize-type (custom/Field-to-edn (custom/Field-from-edn field))))))]
    (is (:pass? res) (pr-str res))))

(defn- range-value-generator
  [type]
  (case type
    "DATE"
    (gen/fmap #(LocalDate/ofEpochDay %)
              (gen/choose 0 36525))

    "DATETIME"
    (gen/fmap #(LocalDateTime/ofEpochSecond % 0 ZoneOffset/UTC)
              (gen/choose 0 3155760000))

    "TIMESTAMP"
    (gen/fmap #(Instant/ofEpochSecond %)
              (gen/choose 0 3155760000))))

(defn range-generator
  []
  (gen/bind
    (gen/elements ["DATE" "DATETIME" "TIMESTAMP"])
    (fn [type]
      (gen/bind
        (gen/tuple gen/boolean gen/boolean)
        (fn [[start? end?]]
          (let [start? (or start? (not end?))
                end?   (or end? (not start?))]
            (gen/fmap
              (fn [[start end]]
                (cond-> {:type type}
                        (not= ::absent start) (assoc :start start)
                        (not= ::absent end)   (assoc :end end)))
              (gen/tuple
                (if start?
                  (range-value-generator type)
                  (gen/return ::absent))
                (if end?
                  (range-value-generator type)
                  (gen/return ::absent))))))))))

(deftest Range-proptest
  (let [res (tc/quick-check
              250
              (prop/for-all [range (range-generator)]
                (= range
                   (custom/Range-to-edn
                     (custom/Range-from-edn range)))))]
    (is (:pass? res) (pr-str res))))

(defn range-sequence-generator
  []
  (gen/bind
    (gen/elements ["DATE" "DATETIME" "TIMESTAMP"])
    (fn [type]
      (gen/fmap
        (fn [ranges]
          (mapv #(assoc % :type type) ranges))
        (gen/vector (range-generator) 1 5)))))

(comment
  (do (require :reload 'gcp.bigquery.generators) (in-ns 'gcp.bigquery.generators))
  )