;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.LintResult
  {:doc
     "Structured response of a single validation unit.\n\nProtobuf type `google.iam.admin.v1.LintResult`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.LintResult"
   :gcp.dev/certification
     {:base-seed 1798842870660
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842870660 :standard 1798842870661 :stress 1798842870662}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:30.667064725Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 LintResult LintResult$Builder
            LintResult$Level LintResult$Severity]))

(declare from-edn
         to-edn
         Level-from-edn
         Level-to-edn
         Severity-from-edn
         Severity-to-edn)

(def Level-schema
  [:enum
   {:closed true,
    :doc
      "Possible Level values of a validation unit corresponding to its domain\nof discourse.\n\nProtobuf enum `google.iam.admin.v1.LintResult.Level`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.iam-admin.v1/LintResult.Level} "LEVEL_UNSPECIFIED"
   "CONDITION"])

(def Severity-schema
  [:enum
   {:closed true,
    :doc
      "Possible Severity values of an issued result.\n\nProtobuf enum `google.iam.admin.v1.LintResult.Severity`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.iam-admin.v1/LintResult.Severity} "SEVERITY_UNSPECIFIED"
   "ERROR" "WARNING" "NOTICE" "INFO" "DEPRECATED"])

(defn ^LintResult from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/LintResult arg :from-edn)
  (let [builder (LintResult/newBuilder)]
    (when (some? (get arg :debugMessage))
      (.setDebugMessage builder (get arg :debugMessage)))
    (when (some? (get arg :fieldName))
      (.setFieldName builder (get arg :fieldName)))
    (when (some? (get arg :level))
      (.setLevel builder (LintResult$Level/valueOf (get arg :level))))
    (when (some? (get arg :locationOffset))
      (.setLocationOffset builder (int (get arg :locationOffset))))
    (when (some? (get arg :severity))
      (.setSeverity builder (LintResult$Severity/valueOf (get arg :severity))))
    (when (some? (get arg :validationUnitName))
      (.setValidationUnitName builder (get arg :validationUnitName)))
    (.build builder)))

(defn to-edn
  [^LintResult arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getDebugMessage arg)
                         (not= ""))
                  (assoc :debugMessage (.getDebugMessage arg))
                (some->> (.getFieldName arg)
                         (not= ""))
                  (assoc :fieldName (.getFieldName arg))
                (.getLevel arg) (assoc :level (.name (.getLevel arg)))
                (.getLocationOffset arg) (assoc :locationOffset
                                           (.getLocationOffset arg))
                (.getSeverity arg) (assoc :severity (.name (.getSeverity arg)))
                (some->> (.getValidationUnitName arg)
                         (not= ""))
                  (assoc :validationUnitName (.getValidationUnitName arg)))]
      (global/strict! :gcp.iam-admin.v1/LintResult res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Structured response of a single validation unit.\n\nProtobuf type `google.iam.admin.v1.LintResult`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/LintResult}
   [:debugMessage
    {:optional true,
     :doc
       "Human readable debug message associated with the issue.\n\n`string debug_message = 7;`"}
    [:string {:min 1, :gen/max 1}]]
   [:fieldName
    {:optional true,
     :doc
       "The name of the field for which this lint result is about.\n\nFor nested messages `field_name` consists of names of the embedded fields\nseparated by period character. The top-level qualifier is the input object\nto lint in the request. For example, the `field_name` value\n`condition.expression` identifies a lint result for the `expression` field\nof the provided condition.\n\n`string field_name = 5;`"}
    [:string {:min 1, :gen/max 1}]]
   [:level
    {:optional true,
     :doc
       "The validation unit level.\n\n`.google.iam.admin.v1.LintResult.Level level = 1;`"}
    [:enum {:closed true} "LEVEL_UNSPECIFIED" "CONDITION"]]
   [:locationOffset
    {:optional true,
     :doc
       "0-based character position of problematic construct within the object\nidentified by `field_name`. Currently, this is populated only for condition\nexpression.\n\n`int32 location_offset = 6;`"}
    :i32]
   [:severity
    {:optional true,
     :doc
       "The validation unit severity.\n\n`.google.iam.admin.v1.LintResult.Severity severity = 3;`"}
    [:enum {:closed true} "SEVERITY_UNSPECIFIED" "ERROR" "WARNING" "NOTICE"
     "INFO" "DEPRECATED"]]
   [:validationUnitName
    {:optional true,
     :doc
       "The validation unit name, for instance\n\"lintValidationUnits/ConditionComplexityCheck\".\n\n`string validation_unit_name = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.LintResult"
                          {:gcp.iam-admin.v1/LintResult schema,
                           :gcp.iam-admin.v1/LintResult.Level Level-schema,
                           :gcp.iam-admin.v1/LintResult.Severity
                             Severity-schema})