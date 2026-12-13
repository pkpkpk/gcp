(ns gcp.dev.packages.bigquery.generators
  "Hand-written test.check generators for complex BigQuery schemas (Field, Range, RangeSequence)
   and automatic registration with gcp.dev.toolchain.fuzz.generators."
  (:require
   [clojure.test :refer [deftest is]]
   [clojure.test.check :as tc]
   [clojure.test.check.generators :as gen]
   [clojure.test.check.properties :as prop]
   [gcp.bigquery.custom :as custom]
   [gcp.dev.toolchain.fuzz.generators :as fg]
   [gcp.gen]
   [gcp.global :as g])
  (:import
   (java.time Instant LocalDate LocalDateTime ZoneOffset)))

(defn field-generator
  ([] (field-generator 2))
  ([depth]
   (let [types (cond-> ["BYTES" "STRING" "INTEGER" "FLOAT"
                        "NUMERIC" "BIGNUMERIC" "BOOLEAN" "TIMESTAMP"
                        "DATE" "GEOGRAPHY" "TIME" "DATETIME" "JSON"
                        "INTERVAL" "RANGE" "BOOL" "INT64" "FLOAT64"]
                 (pos? depth) (into ["RECORD" "STRUCT"]))
         policy-tags-gen (if (g/get-schema :gcp.bigquery/PolicyTags)
                           (gcp.gen/generator (g/schema [:ref :gcp.bigquery/PolicyTags]))
                           (gen/hash-map :names (gen/vector gen/string-alphanumeric 1 3)))]
     (gen/let [type (gen/elements types)
               name (gen/fmap #(str "f" %) (gen/choose 0 999999))
               description (fg/optional-gen gen/string-alphanumeric)
               default-expression (fg/optional-gen (gen/elements ["1" "CURRENT_DATE()" "NULL" "'value'"]))
               mode (fg/optional-gen (gen/elements ["NULLABLE" "REQUIRED" "REPEATED"]))
               collation (if (= "STRING" type)
                           (fg/optional-gen (gen/elements ["und:ci" ""]))
                           (gen/return ::fg/absent))
               max-length (if (#{"STRING" "BYTES"} type)
                            (fg/optional-gen (gen/choose 0 10000))
                            (gen/return ::fg/absent))
               precision-scale (if (#{"NUMERIC" "BIGNUMERIC"} type)
                                 (gen/one-of
                                   [(gen/let [scale (gen/choose 0 (if (= "NUMERIC" type) 9 38))
                                              precision (gen/choose
                                                          (inc scale)
                                                          (+ scale (if (= "NUMERIC" type) 29 38)))]
                                      [precision scale])
                                    (gen/let [precision (gen/choose 1 (if (= "NUMERIC" type) 29 38))]
                                      [precision ::fg/absent])])
                                 (gen/return [::fg/absent ::fg/absent]))
               range-element-type (if (= "RANGE" type)
                                    (gen/elements ["TIMESTAMP" "DATE" "DATETIME"])
                                    (gen/return ::fg/absent))
               policy-tags (fg/optional-gen policy-tags-gen)
               sub-fields (if (#{"RECORD" "STRUCT"} type)
                            (gen/vector (field-generator (dec depth)) 1 2)
                            (gen/return ::fg/absent))]
       (let [[precision scale] precision-scale]
         (-> {:name name :type type}
             (fg/add-optional :description description)
             (fg/add-optional :defaultValueExpression default-expression)
             (fg/add-optional :mode mode)
             (fg/add-optional :collation collation)
             (fg/add-optional :maxLength max-length)
             (fg/add-optional :precision precision)
             (fg/add-optional :scale scale)
             (fg/add-optional :rangeElementType range-element-type)
             (fg/add-optional :policyTags policy-tags)
             (fg/add-optional :subFields sub-fields)))))))

(def Legacy->Standard
  {"BIGNUMERIC" "BIGNUMERIC"
   "BOOLEAN" "BOOL"
   "BYTES" "BYTES"
   "DATE" "DATE"
   "DATETIME" "DATETIME"
   "FLOAT" "FLOAT64"
   "GEOGRAPHY" "GEOGRAPHY"
   "INTEGER" "INT64"
   "INTERVAL" "INTERVAL"
   "JSON" "JSON"
   "NUMERIC" "NUMERIC"
   "RANGE" "RANGE"
   "RECORD" "STRUCT"
   "STRING" "STRING"
   "TIME" "TIME"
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

(defn range-generator-for-type
  [type]
  (gen/bind
    (gen/tuple gen/boolean gen/boolean)
    (fn [[start? end?]]
      (let [start? (or start? (not end?))
            end?   (or end? (not start?))]
        (gen/fmap
          (fn [[start end]]
            (cond-> {:type type}
              (not= ::fg/absent start) (assoc :start start)
              (not= ::fg/absent end)   (assoc :end end)))
          (gen/tuple
            (if start?
              (range-value-generator type)
              (gen/return ::fg/absent))
            (if end?
              (range-value-generator type)
              (gen/return ::fg/absent))))))))

(defn range-generator
  []
  (gen/bind
    (gen/elements ["DATE" "DATETIME" "TIMESTAMP"])
    range-generator-for-type))

(deftest Range-proptest
  (let [res (tc/quick-check
              250
              (prop/for-all [r (range-generator)]
                (= r
                   (custom/Range-to-edn
                     (custom/Range-from-edn r)))))]
    (is (:pass? res) (pr-str res))))

(defn range-sequence-generator
  []
  (gen/bind
    (gen/elements ["DATE" "DATETIME" "TIMESTAMP"])
    (fn [type]
      (gen/vector (range-generator-for-type type) 1 5))))

(fg/register-generators!
  {:gcp.bigquery/Field               field-generator
   :gcp.bigquery/Range               range-generator
   :gcp.bigquery.custom/RangeSequence range-sequence-generator})

(comment
  (do (require :reload 'gcp.dev.packages.bigquery.generators) (in-ns 'gcp.dev.packages.bigquery.generators)))
