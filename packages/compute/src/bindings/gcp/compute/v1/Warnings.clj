;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Warnings
  {:doc "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Warnings}"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.cloud.compute.v1.Warnings"
   :gcp.dev/certification
     {:base-seed 1798810097271
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810097271 :standard 1798810097272 :stress 1798810097273}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:17.276341419Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.compute.v1.Data :as Data]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Warnings Warnings$Builder
            Warnings$Code]))

(declare from-edn to-edn Code-from-edn Code-to-edn)

(def Code-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\n[Output Only] A warning code, if applicable. For example, Compute\nEngine returns NO_RESULTS_ON_PAGE if there\nare no results in the response.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Warnings.Code}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Warnings.Code} "UNDEFINED_CODE" "CLEANUP_FAILED"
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

(defn ^Warnings from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Warnings arg :from-edn)
  (let [builder (Warnings/newBuilder)]
    (when (some? (get arg :code)) (.setCode builder (get arg :code)))
    (when (seq (get arg :data))
      (.addAllData builder (mapv Data/from-edn (get arg :data))))
    (when (some? (get arg :message)) (.setMessage builder (get arg :message)))
    (.build builder)))

(defn to-edn
  [^Warnings arg]
  (when arg
    (let [res (cond-> {}
                (.hasCode arg) (assoc :code (.getCode arg))
                (seq (.getDataList arg))
                  (assoc :data (mapv Data/to-edn (.getDataList arg)))
                (.hasMessage arg) (assoc :message (.getMessage arg)))]
      (global/strict! :gcp.compute.v1/Warnings res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Warnings}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Warnings}
   [:code
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] A warning code, if applicable. For example, Compute\nEngine returns NO_RESULTS_ON_PAGE if there\nare no results in the response.\nCheck the Code enum for the list of possible values.\n</pre>\n\n<code>optional string code = 3059181;</code>\n\n@return The code.",
     :setter-doc
       "<pre>\n[Output Only] A warning code, if applicable. For example, Compute\nEngine returns NO_RESULTS_ON_PAGE if there\nare no results in the response.\nCheck the Code enum for the list of possible values.\n</pre>\n\n<code>optional string code = 3059181;</code>\n\n@param value The code to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:data
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Metadata about this warning in key:\nvalue format. For example:\n\n\"data\": [\n{\n\"key\": \"scope\",\n\"value\": \"zones/us-east1-d\"\n}]\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Data data = 3076010;</code>",
     :setter-doc
       "<pre>\n[Output Only] Metadata about this warning in key:\nvalue format. For example:\n\n\"data\": [\n{\n\"key\": \"scope\",\n\"value\": \"zones/us-east1-d\"\n}]\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Data data = 3076010;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Data]]
   [:message
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] A human-readable description of the warning code.\n</pre>\n\n<code>optional string message = 418054151;</code>\n\n@return The message.",
     :setter-doc
       "<pre>\n[Output Only] A human-readable description of the warning code.\n</pre>\n\n<code>optional string message = 418054151;</code>\n\n@param value The message to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Warnings"
                          {:gcp.compute.v1/Warnings schema,
                           :gcp.compute.v1/Warnings.Code Code-schema})