(ns gcp.bigquery.custom
  (:require
    [clojure.walk :as walk]
    [gcp.bigquery.PolicyTags :as PolicyTags]
    [gcp.bigquery.TableId :as TableId]
    [gcp.global :as g]
    [jsonista.core :as j])
  (:import
    (com.google.cloud.bigquery Field Field$Mode FieldElementType FieldValue InsertAllRequest LegacySQLTypeName QueryParameterValue Range StandardSQLTypeName TableResult)
    (com.google.gson JsonObject)
    (java.math RoundingMode)
    (java.time Instant LocalDate LocalDateTime LocalTime OffsetDateTime ZoneOffset)
    (java.time.format DateTimeFormatter DateTimeFormatterBuilder)
    (java.time.temporal ChronoField ChronoUnit)
    (java.util ArrayList Base64 HashMap Map)
    (org.threeten.extra PeriodDuration)))

;;
;; TODO
;https://docs.cloud.google.com/bigquery/docs/reference/standard-sql/data-types
;; 'MEASURE' TYPE
;;  GRAPH_ELEMENT/GRAPH_PATH IS NOT IN JAVASDK BUT IS SUPPORTED BY BQ
;;  https://docs.cloud.google.com/bigquery/docs/reference/standard-sql/data-types#graph_element_type
;;  https://docs.cloud.google.com/bigquery/docs/reference/standard-sql/data-types#graph_path_type
;;

#!-----------------------------
#! :Time
#! LocalTime is accepted, but its nanosecond component must be representable at BigQuery's microsecond precision.
;; TODO document and explicitly test the rejection separately from the roundtrip fixtures

(def ^DateTimeFormatter ^:private
  time-parser
  (-> (DateTimeFormatterBuilder.)
      (.appendPattern "HH:mm:ss")
      (.optionalStart)
      (.appendFraction ChronoField/MICRO_OF_SECOND 0 6 true)
      (.optionalEnd)
      (.toFormatter)))

(def ^DateTimeFormatter ^:private
  time-formatter
  (-> (DateTimeFormatterBuilder.)
      (.appendPattern "HH:mm:ss")
      (.appendFraction ChronoField/MICRO_OF_SECOND 6 6 true)
      (.toFormatter)))

(defn String->Time [s]
  (LocalTime/parse s time-parser))

(defn- ^String Time->String
  [^LocalTime t]
  (when-not (zero? (mod (.getNano t) 1000))
    (throw (ex-info "BigQuery TIME supports microsecond precision"
                    {:time       t
                     :nanosecond (.getNano t)})))
  (.format t time-formatter))

#!-----------------------------
#! :Date

(def date-formatter (DateTimeFormatter/ofPattern "uuuu-MM-dd"))

(defn ^LocalDate String->Date [s]
  (LocalDate/parse s date-formatter))

(defn ^String Date->String
  [^LocalDate d]
  (.format d date-formatter))

 #!-----------------------------
#! :DateTime

(def ^DateTimeFormatter ^:private
  datetime-parser
  (-> (DateTimeFormatterBuilder.)
      (.appendPattern "uuuu-MM-dd")
      (.appendPattern "[ HH:mm:ss]['T'HH:mm:ss]")
      (.optionalStart)
      (.appendFraction ChronoField/NANO_OF_SECOND 0 6 true)
      (.optionalEnd)
      (.toFormatter)))

(def ^DateTimeFormatter ^:private
  datetime-parameter-formatter
  (-> (DateTimeFormatterBuilder.)
      (.appendPattern "uuuu-MM-dd HH:mm:ss")
      (.appendFraction ChronoField/NANO_OF_SECOND 6 6 true)
      (.toFormatter)))

(defn- String->DateTime [s] (LocalDateTime/parse s datetime-parser))

(defn- ^String DateTime->String
  [^LocalDateTime arg]
  (when-not (zero? (mod (.getNano arg) 1000))
    (throw (ex-info "BigQuery DATETIME supports microsecond precision"
                    {:datetime arg
                     :nanosecond (.getNano arg)})))
  (.format arg datetime-parameter-formatter))

#!-----------------------------
#! TIMESTAMP
;; 2026/10/08
;; BigQuery TIMESTAMP is microsecond precision.
;;
;; The Java SDK exposes timestampPrecision with values
;; 6 and 12, but this does not mean BigQuery table
;; schemas support both values.
;;
;; We tested TIMESTAMP(12) directly through GoogleSQL:
;;
;;   CREATE TABLE `field_test.timestamp_picos` (
;;     microsecond TIMESTAMP,
;;     picosecond TIMESTAMP(12)
;;   );
;;
;; BigQuery rejected it:
;;
;;   Timestamp precision type parameter is not supported
;;
;; at [3:23].
;;
;; We also tested timestampPrecision 12 through the
;; Java Field/table-create path. BigQuery rejected it:
;;
;;   Field nanosecond has type TIMESTAMP with
;;   picosecond precision, but it is not supported.
;;
;; Explicit timestampPrecision 6 was also rejected by
;; the table-create path, despite 6 being the default.
;;
;; Therefore we treat BigQuery TIMESTAMP as having
;; microsecond precision only. timestampPrecision is
;; removed from our public Field representation.

(def ^DateTimeFormatter ^:private
  timestamp-formatter
  (-> (DateTimeFormatterBuilder.)
      (.appendPattern "uuuu-MM-dd HH:mm:ss")
      (.appendFraction ChronoField/NANO_OF_SECOND 6 6 true)
      (.appendOffsetId)
      (.toFormatter)))

(defn- ^String Instant->String
  [inst]
  (let [^Instant inst (if (instance? java.util.Date inst)
                        (.toInstant ^java.util.Date inst)
                        inst)]
    (-> (OffsetDateTime/ofInstant
          (.truncatedTo inst ChronoUnit/MICROS)
          ZoneOffset/UTC)
        (.format timestamp-formatter))))

(defn- ^Instant String->Instant
  [^String s]
  (when s
    (if (re-matches #"[+-]?\d+(?:\.\d+)?(?:[eE][+-]?\d+)?" s)
      (let [seconds (BigDecimal. s)
            whole-seconds (.longValue (.setScale seconds 0 RoundingMode/FLOOR))
            fractional-seconds (.subtract seconds (BigDecimal/valueOf whole-seconds))
            nanos (.longValue
                    (.multiply fractional-seconds
                               (BigDecimal/valueOf 1000000000)))]
        (Instant/ofEpochSecond whole-seconds nanos))
      (let [s (cond
                (.endsWith s " UTC") (str (subs s 0 (- (count s) 4)) "Z")
                (.endsWith s " GMT") (str (subs s 0 (- (count s) 4)) "Z")
                :else s)]
        (.toInstant (OffsetDateTime/parse s timestamp-formatter))))))

(defn- ^Long Instant->Long
  [inst]
  (let [^Instant inst (if (instance? java.util.Date inst)
                        (.toInstant ^java.util.Date inst)
                        inst)
        inst (.truncatedTo inst ChronoUnit/MICROS)]
    (Math/addExact
      (Math/multiplyExact (.getEpochSecond inst) 1000000)
      (quot (.getNano inst) 1000))))

#!------------------------------------------------
#! FieldElementType

(def StandardSQLTypeNames-schema
  [:enum
   "BOOL"
   "INT64"
   "FLOAT64"
   "NUMERIC"
   "BIGNUMERIC"
   "STRING"
   "BYTES"
   "STRUCT"
   "ARRAY"
   "TIMESTAMP"
   "DATE"
   "TIME"
   "DATETIME"
   "GEOGRAPHY"
   "JSON"
   "INTERVAL"
   "RANGE"])

(def LegacySQLTypeNames-schema
  [:enum
   "BYTES"
   "STRING"
   "INTEGER"
   "FLOAT"
   "NUMERIC"
   "BIGNUMERIC"
   "BOOLEAN"
   "TIMESTAMP"
   "DATE"
   "GEOGRAPHY"
   "TIME"
   "DATETIME"
   "RECORD"
   "JSON"
   "INTERVAL"
   "RANGE"])

(def FieldElementType-schema
  [:or
   {:closed       true
    :doc          nil
    :gcp/category :accessor-with-builder
    :gcp/key      :gcp.bigquery/FieldElementType}
   StandardSQLTypeNames-schema
   LegacySQLTypeNames-schema
   [:map
    [:type
     {:optional true
      :getter-doc "The subtype of the RANGE, if the field type is RANGE.\n\n@return value or {@code null} for none"}
     [:or StandardSQLTypeNames-schema
          LegacySQLTypeNames-schema]]]])

(defn ^FieldElementType FieldElementType-from-edn [arg]
  (g/strict! :gcp.bigquery/FieldElementType arg)
  (if (string? arg)
    (-> (FieldElementType/newBuilder) (.setType arg) (.build))
    (let [builder (FieldElementType/newBuilder)]
      (when (get arg :type) (.setType builder (get arg :type)))
      (.build builder))))

(defn FieldElementType-to-edn [^FieldElementType arg]
  {:post [(g/strict! :gcp.bigquery/FieldElementType %)]}
  (cond-> {} (.getType arg) (assoc :type (.getType arg))))

#!------------------------------------------------
#! Field

(def legacy-sql-schema
  [:enum
   {:doc "A type used in legacy SQL contexts. NOTE: some contexts use a mix of types; for example, for
          queries that use standard SQL, the return types are the legacy SQL types.
          @see <a href=\"https://cloud.google.com/bigquery/data-types\">https://cloud.google.com/bigquery/data-types</a>"}
   "BYTES"
   "STRING"
   "INTEGER"
   "FLOAT"
   "NUMERIC"
   "BIGNUMERIC"
   "BOOLEAN"
   "TIMESTAMP"
   "DATE"
   "GEOGRAPHY"
   "TIME"
   "DATETIME"
   "RECORD"
   "JSON"
   "INTERVAL"
   "RANGE"])

(def _Field-fields
  [:map
   [:collation
    {:optional true
     :setter-doc "Optional. Field collation can be set only when the type of field is STRING. The following\nvalues are supported:\n\n<p>* 'und:ci': undetermined locale, case insensitive. * '': empty string. Default to\ncase-sensitive behavior. (-- A wrapper is used here because it is possible to set the value\nto the empty string. --)"}
    [:enum "und:ci" ""]]

   [:defaultValueExpression
    {:optional true
     :getter-doc "Return the default value of the field."
     :setter-doc
     "DefaultValueExpression is used to specify the default value of a field using a SQL\nexpression. It can only be set for top level fields (columns).\n\n<p>You can use struct or array expression to specify default value for the entire struct or\narray. The valid SQL expressions are:\n\n<pre>\n  Literals for all data types, including STRUCT and ARRAY.\n  The following functions:\n     - CURRENT_TIMESTAMP\n     - CURRENT_TIME\n     - CURRENT_DATE\n     - CURRENT_DATETIME\n     - GENERATE_UUID\n     - RAND\n     - SESSION_USER\n     - ST_GEOGPOINT\n\n  Struct or array composed with the above allowed functions, for example:\n     \"[CURRENT_DATE(), DATE '2020-01-01']\"\n</pre>"}
    :string]

   [:description
    {:optional true
     :getter-doc "Returns the field description."
     :setter-doc "Sets the field description. The maximum length is 16K characters."}
    :string]

   [:maxLength
    {:optional true
     :getter-doc
     "Returns the maximum length of the field for STRING or BYTES type."
     :setter-doc
     "Sets the maximum length of the field for STRING or BYTES type.\n\n<p>It is invalid to set values for types other than STRING or BYTES.\nFor STRING type, this represents the maximum UTF-8 length of strings allowed in the field.\nFor BYTES type, this represents the maximum number of bytes in the field."}
    [:int {:min 0}]]

   [:mode
    {:optional true
     :doc "Mode for a BigQuery Table field. {@link Mode#NULLABLE} fields can be set to {@code null},\n{@link Mode#REQUIRED} fields must be provided. {@link Mode#REPEATED} fields can contain more\nthan one value."
     :getter-doc "Returns the field mode. By default {@link Mode#NULLABLE} is used."
     :setter-doc "Sets the mode of the field. When not specified {@link Mode#NULLABLE} is used."}
    [:enum "NULLABLE" "REQUIRED" "REPEATED"]]

   [:policyTags
    {:optional true
     :getter-doc "Returns the policy tags for the field."
     :setter-doc "Sets the policy tags for the field."}
    :gcp.bigquery/PolicyTags]

   [:precision
    {:optional true
     :getter-doc
     "Returns the maximum number of total digits allowed for NUMERIC or BIGNUMERIC types."
     :setter-doc
     "Precision can be used to constrain the maximum number of total digits allowed for NUMERIC or BIGNUMERIC types. It is invalid to set values for Precision for types other than // NUMERIC\nor BIGNUMERIC. For NUMERIC type, acceptable values for Precision must be: 1 ≤ (Precision -\nScale) ≤ 29. Values for Scale must be: 0 ≤ Scale ≤ 9. For BIGNUMERIC type, acceptable values\nfor Precision must be: 1 ≤ (Precision - Scale) ≤ 38. Values for Scale must be: 0 ≤ Scale ≤\n38."}
    [:int {:min 1}]]

   [:rangeElementType
    {:optional true
     :getter-doc "Return the range element type the field."
     :setter-doc
     "Optional. Field range element type can be set only when the type of field is RANGE."}
    [:enum "TIMESTAMP" "DATE" "DATETIME"]]

   [:scale
    {:optional true
     :getter-doc
     "Returns the maximum number of digits set in the fractional part of a NUMERIC or BIGNUMERIC type."
     :setter-doc
     "Scale can be used to constrain the maximum number of digits in the fractional part of a NUMERIC or BIGNUMERIC type. If the Scale value is set, the Precision value must be set as well. It is invalid to set values for Scale for types other than NUMERIC or BIGNUMERIC."}
    [:int {:min 0}]]

   [:subFields
    {:optional true
     :getter-doc
     "Returns the list of sub-fields if {@link #getType()} is a {@link LegacySQLTypeName#RECORD}.\nReturns {@code null} otherwise."}
    [:sequential {:min 1} [:ref :gcp.bigquery/Field]]]

   ;[:timestampPrecision
   ; {:optional true
   ;  :getter-doc "Returns the precision for TIMESTAMP type."
   ;  :setter-doc
   ;  "Specifies the precision for TIMESTAMP types. The default value is 6. Possible values are 6 (microsecond) or 12 (picosecond)."}
   ; [:enum 6 12]]

   [:type
    {:getter-doc
     "Returns the field type.\n\n@see <a href=\"https://cloud.google.com/bigquery/docs/reference/standard-sql/data-types\">Data\n    Types</a>"}
    [:enum "BYTES" "STRING" "INTEGER" "FLOAT"
     "NUMERIC" "BIGNUMERIC" "BOOLEAN" "TIMESTAMP"
     "DATE" "GEOGRAPHY" "TIME" "DATETIME" "JSON"
     "INTERVAL" "RANGE"
     "BOOL" "INT64" "FLOAT64"
     "RECORD" "STRUCT"]]

   [:name
    {:getter-doc "Returns the field name."}
    [:and
     [:string {:min 1 :max 300}]
     [:re
      {:error/message "Field name must start with a letter or underscore and contain only letters, digits, and underscores."}
      #"^[A-Za-z_][A-Za-z0-9_]*$"]]]])

(def Field-schema
  [:and
   _Field-fields

   [:fn
    {:error/message "Field collation is only valid for STRING fields."}
    '(fn [field]
       (or (nil? (:collation field))
           (= "STRING" (:type field))))]

   [:fn
    {:error/message "Field maxLength is only valid for STRING or BYTES fields."}
    '(fn [field]
       (or (nil? (:maxLength field))
           (#{"STRING" "BYTES"} (:type field))))]

   [:fn
    {:error/message "Field precision is only valid for NUMERIC or BIGNUMERIC fields."}
    '(fn [field]
       (or (nil? (:precision field))
           (#{"NUMERIC" "BIGNUMERIC"} (:type field))))]

   [:fn
    {:error/message "Field scale is only valid for NUMERIC or BIGNUMERIC fields."}
    '(fn [field]
       (or (nil? (:scale field))
           (#{"NUMERIC" "BIGNUMERIC"} (:type field))))]

   [:fn
    {:error/message "Field scale requires precision."}
    '(fn [field]
       (or (nil? (:scale field))
           (some? (:precision field))))]

   [:fn
    {:error/message "Field precision and scale must satisfy the NUMERIC/BIGNUMERIC precision constraints."}
    '(fn [field]
       (or
         (nil? (:precision field))
         (and
           (<= 1 (- (:precision field) (get field :scale 0)))
           (if (= "NUMERIC" (:type field))
             (<= (- (:precision field) (get field :scale 0)) 29)
             (<= (- (:precision field) (get field :scale 0)) 38))
           (or
             (nil? (:scale field))
             (<= (:scale field)
                 (if (= "NUMERIC" (:type field))
                   9
                   38))))))]

   [:fn
    {:error/message "Field timestampPrecision is only valid for TIMESTAMP fields."}
    '(fn [field]
       (or (nil? (:timestampPrecision field))
           (= "TIMESTAMP" (:type field))))]

   [:fn
    {:error/message "Field rangeElementType is only valid for RANGE fields."}
    '(fn [field]
       (or (nil? (:rangeElementType field))
           (= "RANGE" (:type field))))]

   [:fn
    {:error/message "Field subFields is only valid for RECORD or STRUCT fields."}
    '(fn [field]
       (or (nil? (:subFields field))
           (#{"RECORD" "STRUCT"} (:type field))))]

   [:fn
    {:error/message "RECORD and STRUCT fields must have subFields."}
    '(fn [field]
       (or (not (#{"RECORD" "STRUCT"} (:type field)))
           (seq (:subFields field))))]

   [:fn
    {:error/message "RANGE fields must have rangeElementType."}
    '(fn [field]
       (or (not= "RANGE" (:type field))
           (some? (:rangeElementType field))))]])

(defn ^Field Field-from-edn
  [{type :type
    subFields :subFields
    :as arg}]
  (when (= "ARRAY" type)
    (throw (ex-info (str "ARRAY types should be represented with :mode \"REPEATED\" instead") {:arg arg})))
  (assert (some? (:name arg)))
  (when (seq subFields) (assert (#{"RECORD" "STRUCT"} type)))
  (when (#{"RECORD" "STRUCT"} type) (assert (seq subFields)))
  (g/strict! :gcp.bigquery/Field arg)
  (let [builder (if (g/valid? legacy-sql-schema type)
                  (Field/newBuilder ^String (get arg :name)
                                    (LegacySQLTypeName/valueOf type)
                                    ^Field/1 (into-array Field (map Field-from-edn subFields)))
                  (Field/newBuilder ^String (get arg :name)
                                    (StandardSQLTypeName/valueOf type)
                                    ^Field/1 (into-array Field (map Field-from-edn subFields))))]
    (when (get arg :collation)
      (.setCollation builder (get arg :collation)))
    (when (get arg :defaultValueExpression)
      (.setDefaultValueExpression builder (get arg :defaultValueExpression)))
    (when (get arg :description)
      (.setDescription builder (get arg :description)))
    (when (get arg :maxLength)
      (.setMaxLength builder (get arg :maxLength)))
    (when (get arg :mode)
      (.setMode builder (Field$Mode/valueOf (get arg :mode))))
    (when (get arg :policyTags)
      (.setPolicyTags builder (PolicyTags/from-edn (get arg :policyTags))))
    (when (get arg :precision)
      (.setPrecision builder (get arg :precision)))
    (when (get arg :rangeElementType)
      (.setRangeElementType builder (FieldElementType-from-edn (get arg :rangeElementType))))
    (when (get arg :scale)
      (.setScale builder (get arg :scale)))
    (when (get arg :timestampPrecision)
      (.setTimestampPrecision builder (get arg :timestampPrecision)))
    (.build builder)))

(defn Field-to-edn
  [^Field arg]
  {:post [(g/strict! :gcp.bigquery/Field %)]}
  (cond-> {:name (.getName arg)
           :type (.name (.getStandardType (.getType arg)))}
          (seq (.getSubFields arg)) (assoc :subFields (map Field-to-edn (.getSubFields arg)))
          (.getCollation arg) (assoc :collation (.getCollation arg))
          (.getDefaultValueExpression arg) (assoc :defaultValueExpression (.getDefaultValueExpression arg))
          (.getDescription arg) (assoc :description (.getDescription arg))
          (.getMaxLength arg) (assoc :maxLength (.getMaxLength arg))
          (.getMode arg) (assoc :mode (.name (.getMode arg)))
          (.getPolicyTags arg) (assoc :policyTags (PolicyTags/to-edn (.getPolicyTags arg)))
          (.getPrecision arg) (assoc :precision (.getPrecision arg))
          (.getRangeElementType arg) (assoc :rangeElementType (.getType (.getRangeElementType arg)))
          (.getScale arg) (assoc :scale (.getScale arg))
          (.getTimestampPrecision arg) (assoc :timestampPrecision (.getTimestampPrecision arg))))

#!------------------------------------------------
#! FieldValue

(declare Range-to-edn)

(defn FieldValue-to-edn
  [{field-type :type
    sub-fields :subFields
    :as field} ^FieldValue field-value]
  (when-not (.isNull field-value)
    (case (.name (.getAttribute field-value))
      ("RECORD" "STRUCT")
      (let [fvl (.getRecordValue field-value)]
        (into {}
              (map (fn [[sf fv]]
                     [(keyword (:name sf))
                      (FieldValue-to-edn sf fv)]))
              (map vector sub-fields fvl)))
      "RANGE" (some-> (.getRangeValue field-value) (Range-to-edn (:rangeElementType field)))
      "REPEATED" (mapv (partial FieldValue-to-edn field) (.getRepeatedValue field-value))
      "PRIMITIVE"
      (case field-type
        ("BOOLEAN" "BOOL")    (.getBooleanValue field-value)
        "STRING"              (.getStringValue field-value)
        ("INTEGER" "INT64")   (.getLongValue field-value)
        ("FLOAT" "FLOAT64")   (.getDoubleValue field-value)
        "NUMERIC"    (.getNumericValue field-value)
        "BIGNUMERIC" (.getNumericValue field-value)
        "TIME"       (String->Time (.getValue field-value))
        "TIMESTAMP"  (.getTimestampInstant field-value)
        "DATE"       (String->Date (.getValue field-value))
        "DATETIME"   (String->DateTime (.getValue field-value))
        "JSON"       (j/read-value (.getValue field-value) j/keyword-keys-object-mapper)
        "BYTES"      (.getBytesValue field-value)
        "GEOGRAPHY"  (.getStringValue field-value)
        "INTERVAL"   (.getPeriodDuration field-value)
        "RANGE"      (some-> (.getRangeValue field-value)
                             (Range-to-edn (:rangeElementType field)))
        (throw (ex-info (str "unimplemented PRIMITIVE '" field-type "'")
                        {:field-value field-value
                         :field-type field-type})))
      (throw (ex-info (str "unimplemented FieldValue attribute: '"
                           (.name (.getAttribute field-value)) "'")
                      {:field field :fieldValue field-value})))))

#!------------------------------------------------
#! Range

(def ^:private one-of-start-or-end
  [:fn
   {:error/message "one of :start or :end must be set"}
   '(fn [v]
      (or (contains? v :start)
          (contains? v :end)))])

(def Range-schema
  [:or
   {:gcp/key :gcp.bigquery/Range
    :fqcn "com.google.cloud.bigquery.Range"
    :closed true}
   [:and
    [:map {:closed true}
     [:start {:optional true} :Date]
     [:end {:optional true} :Date]
     [:type [:= "DATE"]]]
    one-of-start-or-end]
   [:and
    [:map {:closed true}
     [:start {:optional true} :DateTime]
     [:end {:optional true} :DateTime]
     [:type [:= "DATETIME"]]]
    one-of-start-or-end]
   [:and
    [:map {:closed true}
     [:start {:optional true} :Timestamp]
     [:end {:optional true} :Timestamp]
     [:type [:= "TIMESTAMP"]]]
    one-of-start-or-end]])

(defn ^Range Range-from-edn
  [{:keys [end start type] :as arg}]
  (g/strict! :gcp.bigquery/Range arg)
  (let [builder (Range/newBuilder)
        xf (case type
             "DATE" Date->String
             "DATETIME" DateTime->String
             "TIMESTAMP" Instant->String)]
    (.setType builder (FieldElementType-from-edn type))
    (when (some? start)
      (.setStart builder (xf start)))
    (when (some? end)
      (.setEnd builder (xf end)))
    (.build builder)))


(defn Range-to-edn
  ([^Range arg]
   (Range-to-edn arg nil))
  ([^Range arg range-element-type]
   {:post [(g/strict! :gcp.bigquery/Range %)]}
   (assert (instance? Range arg))
   (let [T (or (some-> arg .getType .getType)
               range-element-type)
         _ (assert (some? T))
         xf (case T
              "TIMESTAMP"
              (fn [s]
                (if (re-matches #"-?\d+" s)
                  (let [micros (Long/parseLong s)]
                    (Instant/ofEpochSecond
                      (Math/floorDiv micros 1000000)
                      (* (Math/floorMod micros 1000000) 1000)))
                  (String->Instant s)))
              "DATETIME" String->DateTime
              "DATE" String->Date)
         start (.getValue (.getStart arg))
         end (.getValue (.getEnd arg))]
     (cond-> {:type T}
             (some? start) (assoc :start (xf start))
             (some? end) (assoc :end (xf end))))))

#!------------------------------------------------
#! TableResult

(defn TableResult-to-edn [^TableResult res]
  (if (zero? (.getTotalRows res))
    []
    (let [schema (.getSchema res)]
      (if (nil? schema)
        res
        (let [column-fields (mapv Field-to-edn (.getFields schema))
              ;; TODO some queries return singular fields with anonymous names
              ;; ... could drop the name and just return parsed value
              row->map (fn [row-value-list]
                         (into {}
                               (map
                                 (fn [[field field-value]]
                                   [(keyword (:name field)) (FieldValue-to-edn field field-value)]))
                               (map vector column-fields row-value-list)))]
          (if-not (.hasNextPage res)
            (map row->map (.iterateAll res))
            (sequence cat
                      (iteration
                        (fn [page]
                          (cond
                            (nil? page) res
                            (.hasNextPage page) (.getNextPage page)
                            :else nil))
                        :somef some?
                        :vf (fn [page] (map row->map (.getValues page)))
                        :kf identity
                        :initk nil))))))))

#!------------------------------------------------
#! QueryParameterValue

(def numeric-schema
  [:and
   :bigdec
   [:fn
    {:error/message "BigDecimal exceeds BigQuery NUMERIC range"}
    '(fn [bd]
       (let [lower (bigdec "-9.9999999999999999999999999999999999999E+28")
             upper (bigdec "9.9999999999999999999999999999999999999E+28")]
         (and (<= lower bd)
              (<= bd upper))))]])

(def geography-schema
  [:map {:closed true}
   [:geography [:string {:min 1}]]])

(def json-schema
  [:or
   [:map {:closed true} [:json :any]]
   ;(g/instance-schema com.google.gson.JsonObject)
   ])

(def bignumeric-schema
  [:and
   [:map {:closed true}
    [:bignumeric :bigdec]]
   [:fn
    {:error/message "BIGNUMERIC must be within BigQuery's supported range."}
    '(fn [m]
      (let [n (:bignumeric m)
            lower (bigdec "-5.7896044618658097711785492504343953926634992332820282019728792003956564819968E+38")
            upper (bigdec "5.7896044618658097711785492504343953926634992332820282019728792003956564819967E+38")]
        (<= lower n upper)))]])

(def typed-null-schema
  [:enum
   :null/STRING
   :null/BOOL
   :null/BOOLEAN
   :null/INT64
   :null/INTEGER
   :null/FLOAT64
   :null/FLOAT
   :null/NUMERIC
   :null/BIGNUMERIC
   :null/BYTES
   :null/TIMESTAMP
   :null/DATE
   :null/TIME
   :null/DATETIME
   :null/INTERVAL
   :null/GEOGRAPHY
   ;; (g/invoke-private-method (QueryParameterValue/of nil StandardSQLTypeName/RANGE) "toValuePb")
   ;; Execution error (NullPointerException) at com.google.cloud.bigquery.QueryParameterValue/toValuePb (QueryParameterValue.java:613).
   ;; Cannot invoke "com.google.cloud.bigquery.Range.getStart()" because the return value of "com.google.cloud.bigquery.QueryParameterValue.getRangeValues()" is null
   ;; https://github.com/googleapis/google-cloud-java/blob/9de611fe5633e9f43c6081754c834cabcd0317bb/java-bigquery/google-cloud-bigquery/src/main/java/com/google/cloud/bigquery/QueryParameterValue.java#L595
   ;:null/RANGE
   ;:null/STRUCT ;;; would need subfield types
   ;:null/RECORD
   :null/JSON])

(def empty-array-schema
  [:enum
   :empty/STRING
   :empty/BOOL
   :empty/BOOLEAN
   :empty/INT64
   :empty/INTEGER
   :empty/FLOAT64
   :empty/FLOAT
   :empty/NUMERIC
   :empty/BIGNUMERIC
   :empty/BYTES
   :empty/TIMESTAMP
   :empty/DATE
   :empty/TIME
   :empty/DATETIME
   :empty/INTERVAL
   :empty/GEOGRAPHY
   ;:empty/RANGE ;; rejected by BQ "Query parameters with RANGE types must have a range element type." .. doable in stateful system
   ;:empty/STRUCT :empty/RECORD ;;; would need subfield types
   :empty/JSON])

(def empty-array-types
  {:empty/STRING     String
   :empty/BOOL       Boolean
   :empty/BOOLEAN    Boolean
   :empty/INT64      Long
   :empty/INTEGER    Long
   :empty/FLOAT64    Double
   :empty/FLOAT      Double
   :empty/NUMERIC    BigDecimal
   :empty/BIGNUMERIC BigDecimal
   :empty/BYTES      Byte/1
   :empty/TIMESTAMP  String
   :empty/DATE       String
   :empty/TIME       String
   :empty/DATETIME   String
   :empty/INTERVAL   PeriodDuration
   :empty/GEOGRAPHY  String
   ;:empty/RANGE      Range
   ;:empty/STRUCT     HashMap
   ;:empty/RECORD     HashMap
   :empty/JSON       String})

(def ^:private scalar-schema
  [:or
   typed-null-schema
   :string
   :boolean
   :int
   :float
   :Timestamp
   :Time
   :Date
   :DateTime
   :PeriodDuration
   [:ref :gcp.bigquery/Range]
   empty-array-schema
   numeric-schema
   geography-schema
   json-schema
   bignumeric-schema])



;; array<JSON> not allowed
(def ^:private homogenous-sequence-schemas
  [:sequential
   {:min 1 :gen/max 1}
   [:or
    :string
    :boolean
    :int
    :float
    :bigdec
    :Timestamp
    :Time
    :Date
    :DateTime
    :PeriodDuration
    geography-schema
    bignumeric-schema
    'bytes?]])

(def ^:private QueryParameterValue-schema
  [:or
   'bytes?
   [:ref :gcp.bigquery/QueryParameterValue.SCALAR]
   [:sequential {:min 1} json-schema]
   [:ref ::RangeSequence]
   homogenous-sequence-schemas
   [:ref ::Struct]
   [:sequential {:min 1} [:ref ::Struct]]])

(defn- ^StandardSQLTypeName ->standard-sql-type
  [type-name]
  (if (contains? (set (map #(.name %) (StandardSQLTypeName/values))) type-name)
    (StandardSQLTypeName/valueOf type-name)
    (.getStandardType (LegacySQLTypeName/valueOf type-name))))

(defn ^QueryParameterValue QueryParameterValue-from-edn [arg]
  (g/strict! :gcp.bigquery/QueryParameterValue arg)
  (cond
    (nil? arg) (throw (ex-info "nil value not directly supported in QPV without type hint" {:arg arg}))
    (g/valid? typed-null-schema arg)
    (QueryParameterValue/of nil (->standard-sql-type (name arg)))
    (g/valid? empty-array-schema arg)
    (let [enum (->standard-sql-type (name arg))
          ^Class clz (empty-array-types arg)
          _ (assert (class? clz))
          array (java.lang.reflect.Array/newInstance clz 0)]
      (QueryParameterValue/array array enum))
    (string? arg) (QueryParameterValue/string arg)
    (boolean? arg) (QueryParameterValue/bool arg)
    (int? arg) (QueryParameterValue/int64 (Long/valueOf (long arg)))
    (float? arg) (QueryParameterValue/float64 (Double/valueOf (double arg)))
    (decimal? arg) (QueryParameterValue/numeric arg)
    (bytes? arg) (QueryParameterValue/bytes arg)
    #!--------------------------------------------------------------
    (inst? arg) (QueryParameterValue/timestamp ^Long (Instant->Long arg))
    (instance? LocalTime arg) (QueryParameterValue/time (Time->String arg))
    (instance? LocalDate arg) (QueryParameterValue/date (.toString ^LocalDate arg))
    (instance? LocalDateTime arg) (QueryParameterValue/dateTime (DateTime->String arg))
    #!--------------------------------------------------------------
    (instance? PeriodDuration arg) (QueryParameterValue/interval ^PeriodDuration arg)
    #!--------------------------------------------------------------
    (instance? JsonObject arg) (QueryParameterValue/json ^JsonObject arg)
    #!--------------------------------------------------------------
    (map? arg)
    (cond
      (g/valid? :gcp.bigquery/Range arg) (QueryParameterValue/range (Range-from-edn arg))
      (contains? arg :bignumeric) (QueryParameterValue/bigNumeric (:bignumeric arg))
      (contains? arg :interval) (QueryParameterValue/interval ^String (:interval arg))
      (contains? arg :geography) (QueryParameterValue/geography (:geography arg))
      (contains? arg :json) (QueryParameterValue/json ^String (j/write-value-as-string (:json arg)))
      :else (QueryParameterValue/struct (into {} (map (fn [[k v]] [(name k) (QueryParameterValue-from-edn v)])) arg)))

    (sequential? arg)
    (cond
      (g/valid? [:sequential bytes?] arg)
      (let [values (mapv #(if (bytes? %) % (byte-array %)) arg)]
        (QueryParameterValue/array
          ^byte/2 (into-array ^byte/1 values)
          StandardSQLTypeName/BYTES))

      (g/valid? [:sequential :string] arg)
      (QueryParameterValue/array ^String/1 (into-array String arg) String)

      (g/valid? [:sequential :boolean] arg)
      (QueryParameterValue/array ^Boolean/1 (into-array Boolean arg) Boolean)

      (g/valid? [:sequential :int] arg)
      (QueryParameterValue/array ^Long/1 (into-array Long arg) Long)

      (g/valid? [:sequential :float] arg)
      (QueryParameterValue/array ^Double/1 (into-array Double arg) Double)

      (g/valid? [:sequential :bigdec] arg)
      (QueryParameterValue/array ^BigDecimal/1 (into-array BigDecimal arg) BigDecimal)

      (g/valid? [:sequential :Time] arg)
      (let [array ^String/1 (into-array String (map Time->String arg))
            T StandardSQLTypeName/TIME]
        (QueryParameterValue/array array T))

      (g/valid? [:sequential :Date] arg)
      (let [array ^String/1 (into-array String (map Date->String arg))
            T StandardSQLTypeName/DATE]
        (QueryParameterValue/array array T))

      (g/valid? [:sequential :DateTime] arg)
      (let [array ^String/1 (into-array String (map DateTime->String arg))
            T StandardSQLTypeName/DATETIME]
        (QueryParameterValue/array array T))

      (g/valid? [:sequential :PeriodDuration] arg)
      (let [array ^String/1 (into-array PeriodDuration arg)
            T StandardSQLTypeName/INTERVAL]
        (QueryParameterValue/array array T))

      (g/valid? [:sequential :inst] arg)
      (let [array ^String/1 (into-array String (map Instant->String arg))
            T StandardSQLTypeName/TIMESTAMP]
        (QueryParameterValue/array array T))

      ;; TODO pretty sure BQ will reject both this and at Field repeated definition
      ;;   and schemas should forbid both maybe explicitly
      ; (g/valid? [:sequential json-schema] arg)
      ; (let [array ^String/1 (into-array Object (map QueryParameterValue-from-edn arg))
      ;      T StandardSQLTypeName/JSON]
      ;  (QueryParameterValue/array array T))

      (g/valid? [:sequential geography-schema] arg)
      (let [values (mapv :geography arg)]
        (QueryParameterValue/array
          ^String/1 (into-array String values)
          StandardSQLTypeName/GEOGRAPHY))

      (g/valid? [:sequential bignumeric-schema] arg)
      (let [T StandardSQLTypeName/BIGNUMERIC]
        (QueryParameterValue/array ^BigDecimal/1 (into-array BigDecimal (map :bignumeric arg)) T))

      (g/valid? [:sequential map?] arg)
      (let [array ^Object/1 (into-array Object (map QueryParameterValue-from-edn arg))
            T StandardSQLTypeName/STRUCT]
        (QueryParameterValue/array array T))

      true
      (throw (ex-info "unimplemented sequential type" {:arg arg})))

    :else
    (throw (IllegalArgumentException. (str "Unknown type for value: " arg)))))

(defn- parse-interval [^String s]
  (try
    (PeriodDuration/parse s)
    (catch Exception _
      {:interval s})))

;### BigQuery STRUCT rules
;* Anonymous fields get positional names: `_field_1`, `_field_2`, etc.
;* Duplicate names retain the first occurrence; later collisions get positional names.
;* BigQuery assigns unique names in the result schema, preserving all values.
;* Nested STRUCTs follow the same naming rules.
;* Explicit names that resemble generated positional names are preserved; BigQuery resolves collisions so the resulting field names remain unique.
;* The Java SDK uses the result schema to associate STRUCT values with their fields.
;
;- The result map cannot distinguish an explicitly named field from an anonymous field that received the same generated name.
;- The original SQL field names cannot necessarily be recovered from the result alone after BigQuery has assigned aliases.
;- A map representation therefore preserves the returned field names and values, but not necessarily the original SQL naming intent.

(defn QueryParameterValue-to-edn [^QueryParameterValue arg]
  {:post [(g/valid? :gcp.bigquery/QueryParameterValue %)]}
  (cond
    (some? (.getArrayValues arg)) ;; List<QueryParameterValue>
    (let [xs (.getArrayValues arg)]
      (if (empty? xs)
        (keyword "empty" (.name (.getArrayType arg)))
        (mapv QueryParameterValue-to-edn xs))) ;; TODO homogenous collections can return use arrays here
    (some? (.getStructValues arg))
    (into {}                                                ; Map<String, QueryParameterValue>
          (map (fn [[field-name field-val]]
                 [(keyword field-name) (QueryParameterValue-to-edn field-val)]))
          (.getStructValues arg))
    :else
    (let [tname (.name (.getType arg))]
      (cond
        (= "RANGE" tname)
        (or (some-> (.getRangeValues arg) Range-to-edn) :null/RANGE)

        (nil? (.getValue arg))
        (keyword "null" tname)

        :else
        (case tname
          "BOOL"       (Boolean/parseBoolean (.getValue arg))
          "STRING"     (.getValue arg)
          "INT64"      (Long/parseLong (.getValue arg))
          "FLOAT64"    (Double/parseDouble (.getValue arg))
          "BYTES"      (.getValue arg)
          "DATE"       (String->Date (.getValue arg))
          "DATETIME"   (String->DateTime (.getValue arg))
          "TIME"       (String->Time (.getValue arg))
          "TIMESTAMP"  (String->Instant (.getValue arg))
          "NUMERIC"    (bigdec ^String (.getValue arg))
          "INTERVAL"   (some-> (.getValue arg) parse-interval)
          "BIGNUMERIC" {:bignumeric (bigdec ^String (.getValue arg))}
          "GEOGRAPHY"  {:geography (.getValue arg)}
          "JSON"       {:json (j/read-value (.getValue arg) j/keyword-keys-object-mapper)}
          (throw (ex-info "UNKNOWN TYPE" {:arg arg})))))))

#!----------------------------------------------------------------------------------------------------------------------

(def InsertAllRequest$RowValue-schema
  [:or
   scalar-schema
   ['bytes? {:gen/max 1}]
   homogenous-sequence-schemas
   [:sequential {:min 1 :gen/max 1} [:ref :gcp.bigquery/InsertAllRequest$RowToInsert]]
   [:ref :gcp.bigquery/InsertAllRequest$RowToInsert]])

(def InsertAllRequest$RowToInsert-schema
  [:map-of
   [:or :string 'simple-keyword?]
   [:ref :gcp.bigquery/InsertAllRequest$RowValue]])

(defn serialize-scalar
  [val]
  (cond
    (string? val)  val
    (boolean? val) val
    (number? val)  (str val)
    (inst? val)    (Instant->String val)
    (instance? LocalTime val)     (Time->String val)
    (instance? LocalDate val)     (Date->String val)
    (instance? LocalDateTime val) (DateTime->String val)
    (instance? PeriodDuration val) (.toString ^PeriodDuration val)
    (map? val)
    (cond
      (contains? val :geography) (:geography val)
      (contains? val :json)      (:json val)
      (g/valid? :gcp.bigquery/Range val)     (let [{:keys [end start type]} val
                                                   xf (case type
                                                        "DATE" str
                                                        "DATETIME" DateTime->String
                                                        "TIMESTAMP" Instant->String)]
                                               (cond-> {}
                                                       start (assoc "start" (xf start))
                                                       end (assoc "end" (xf end))))
      :else val)
    :else val))

(defn serialize-value [val]
  (cond
    (nil? val) nil
    (bytes? val) (.encodeToString (Base64/getEncoder) val)

    (g/valid? scalar-schema val)
    (serialize-scalar val)

    (instance? JsonObject val)
    val

    (map? val)
    (into {} (map (fn [[k v]] [(name k) (serialize-value v)])) val)

    (or (sequential? val)
        (and (some? val) (.isArray (class val))))
    (mapv serialize-value val)

    :else val))

(defn ^HashMap serialize-row [row]
  (into {}
        (map
          (fn [[k v]]
            [k (serialize-value v)]))
        (walk/stringify-keys row)))

(def InsertAllRequest-schema
  [:map
   [:table :gcp.bigquery/TableId]
   [:rows [:sequential {:min 1 :gen/max 3} [:ref :gcp.bigquery/InsertAllRequest$RowToInsert]]]
   [:ignoreUnknownValues {:optional true} :boolean]
   [:skipInvalidRows {:optional true} :boolean]
   [:templateSuffix {:optional true} :string]])

(defn InsertAllRequest-from-edn
  [{:keys [table
           ignoreUnknownValues
           skipInvalidRows
           templateSuffix
           rows] :as arg}]
  (g/strict! :gcp.bigquery/InsertAllRequest arg)
  (let [builder (InsertAllRequest/newBuilder (TableId/from-edn table))]
    (doseq [row rows]
      (.addRow builder (serialize-row row)))
    (when skipInvalidRows
      (.setSkipInvalidRows builder skipInvalidRows))
    (when templateSuffix
      (.setTemplateSuffix builder templateSuffix))
    (when ignoreUnknownValues
      (.setIgnoreUnknownValues builder ignoreUnknownValues))
    (.build builder)))

#!----------------------------------------------------------------------------------------------------------------------

(g/include-registry! "gcp.bigquery.custom"
                     {::Struct                                   [:map-of
                                                                  {:gcp/key ::Struct}
                                                                  [:or 'simple-keyword? :string]
                                                                  [:or
                                                                   [:ref :gcp.bigquery/QueryParameterValue.SCALAR]
                                                                   [:ref ::Struct]]]
                      :gcp.bigquery/Field                        Field-schema
                      :gcp.bigquery/FieldElementType             FieldElementType-schema
                      :gcp.bigquery/Range                        Range-schema
                      ::RangeSequence [:and {:gen/max 3}
                                       [:sequential {:min 1} [:ref :gcp.bigquery/Range]]
                                       [:fn
                                        {:error/message "Range sequences must all have the same :type"}
                                        '(fn [ranges] (= 1 (count (into #{} (map :type) ranges))))]]
                      :gcp.bigquery/QueryParameterValue.SCALAR   scalar-schema
                      :gcp.bigquery/QueryParameterValue          QueryParameterValue-schema
                      :gcp.bigquery/InsertAllRequest$RowValue    InsertAllRequest$RowValue-schema
                      :gcp.bigquery/InsertAllRequest$RowToInsert InsertAllRequest$RowToInsert-schema
                      :gcp.bigquery/InsertAllRequest             InsertAllRequest-schema
                      ;; Uses 'sequential? instead of [:sequential :map] so strict-mode return checking
                      ;; runs in O(1) without realizing lazy paginated TableResult row sequences.
                      :gcp.bigquery/TableResult                  [:or
                                                                  {:doc "Lazy sequence of EDN row maps when schema is present, or raw TableResult when schema is nil."}
                                                                  'sequential?
                                                                  (g/instance-schema com.google.cloud.bigquery.TableResult)]})
