;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Warning
  {:doc "Protobuf type `google.cloud.compute.v1.Warning`"
   :file-git-sha "e250d1a16e480b91630553dcc8bf9ac823db5b6a"
   :fqcn "com.google.cloud.compute.v1.Warning"
   :gcp.dev/certification
     {:base-seed 1798842827243
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842827243 :standard 1798842827244 :stress 1798842827245}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:47.248523402Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.compute.v1.Data :as Data]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Warning Warning$Builder Warning$Code]))

(declare from-edn to-edn Code-from-edn Code-to-edn)

(def Code-schema
  [:enum
   {:closed true,
    :doc
      "[Output Only] A warning code, if applicable. For example, Compute\nEngine returns NO_RESULTS_ON_PAGE if there\nare no results in the response.\n\nProtobuf enum `google.cloud.compute.v1.Warning.Code`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Warning.Code} "UNDEFINED_CODE" "CLEANUP_FAILED"
   "DEPRECATED_RESOURCE_USED" "DEPRECATED_TYPE_USED"
   "DISK_SIZE_LARGER_THAN_IMAGE_SIZE" "EXPERIMENTAL_TYPE_USED"
   "EXTERNAL_API_WARNING" "FIELD_VALUE_OVERRIDEN" "INJECTED_KERNELS_DEPRECATED"
   "INVALID_HEALTH_CHECK_FOR_DYNAMIC_WIEGHTED_LB" "LARGE_DEPLOYMENT_WARNING"
   "LIST_OVERHEAD_QUOTA_EXCEED" "MISSING_TYPE_DEPENDENCY"
   "NEXT_HOP_ADDRESS_NOT_ASSIGNED" "NEXT_HOP_CANNOT_IP_FORWARD"
   "NEXT_HOP_INSTANCE_HAS_NO_IPV6_INTERFACE" "NEXT_HOP_INSTANCE_NOT_FOUND"
   "NEXT_HOP_INSTANCE_NOT_ON_NETWORK" "NEXT_HOP_NOT_RUNNING"
   "NOT_CRITICAL_ERROR" "NO_RESULTS_ON_PAGE" "PARTIAL_SUCCESS"
   "QUOTA_INFO_UNAVAILABLE" "REQUIRED_TOS_AGREEMENT"
   "RESOURCE_IN_USE_BY_OTHER_RESOURCE_WARNING" "RESOURCE_NOT_DELETED"
   "SCHEMA_VALIDATION_IGNORED" "SINGLE_INSTANCE_PROPERTY_TEMPLATE"
   "UNDECLARED_PROPERTIES" "UNREACHABLE"])

(defn ^Warning from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Warning arg :from-edn)
  (let [builder (Warning/newBuilder)]
    (when (some? (get arg :code)) (.setCode builder (get arg :code)))
    (when (seq (get arg :data))
      (.addAllData builder (mapv Data/from-edn (get arg :data))))
    (when (some? (get arg :message)) (.setMessage builder (get arg :message)))
    (.build builder)))

(defn to-edn
  [^Warning arg]
  (when arg
    (let [res (cond-> {}
                (.hasCode arg) (assoc :code (.getCode arg))
                (seq (.getDataList arg))
                  (assoc :data (mapv Data/to-edn (.getDataList arg)))
                (.hasMessage arg) (assoc :message (.getMessage arg)))]
      (global/strict! :gcp.compute.v1/Warning res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.Warning`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Warning}
   [:code
    {:optional true,
     :doc
       "[Output Only] A warning code, if applicable. For example, Compute\nEngine returns NO_RESULTS_ON_PAGE if there\nare no results in the response.\nCheck the Code enum for the list of possible values.\n\n`optional string code = 3059181;`"}
    [:string {:gen/max 1}]]
   [:data
    {:optional true,
     :doc
       "[Output Only] Metadata about this warning in key:\nvalue format. For example:\n\n\"data\": [\n{\n\"key\": \"scope\",\n\"value\": \"zones/us-east1-d\"\n}]\n\n`repeated .google.cloud.compute.v1.Data data = 3076010;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Data]]
   [:message
    {:optional true,
     :doc
       "[Output Only] A human-readable description of the warning code.\n\n`optional string message = 418054151;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Warning"
                          {:gcp.compute.v1/Warning schema,
                           :gcp.compute.v1/Warning.Code Code-schema})