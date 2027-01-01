;; THIS FILE IS GENERATED; DO NOT EDIT
(ns
  gcp.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code\ngoogle.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn
     "com.google.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo"
   :gcp.dev/certification
     {:base-seed 1798810097833
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810097833 :standard 1798810097834 :stress 1798810097835}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:17.843686143Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.Status :as Status]
            [gcp.global :as global])
  (:import
    [com.google.cloud.compute.v1
     SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo
     SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo$Builder
     SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo$State]))

(declare from-edn to-edn State-from-edn State-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\n[Output Only] Status of the action, which can be one of the following:\n`PROPAGATING`, `PROPAGATED`, `ABANDONED`, `FAILED`, or `DONE`.\n</pre>\n\nProtobuf enum {@code\ngoogle.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo.State}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.compute.v1/SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo.State}
   "UNDEFINED_STATE" "ABANDONED" "DONE" "FAILED" "PROPAGATED" "PROPAGATING"
   "UNSPECIFIED"])

(defn
  ^SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo from-edn
  [arg]
  (global/strict!
    :gcp.compute.v1/SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo
    arg
    :from-edn)
  (let
    [builder
       (SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo/newBuilder)]
    (when (some? (get arg :error))
      (.setError builder (Status/from-edn (get arg :error))))
    (when (some? (get arg :state)) (.setState builder (get arg :state)))
    (.build builder)))

(defn
  to-edn
  [^SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo arg]
  (when arg
    (let [res (cond-> {}
                (.hasError arg) (assoc :error (Status/to-edn (.getError arg)))
                (.hasState arg) (assoc :state (.getState arg)))]
      (global/strict!
        :gcp.compute.v1/SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code\ngoogle.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo}",
    :gcp/category :protobuf-message,
    :gcp/key
      :gcp.compute.v1/SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo}
   [:error
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] If state is `ABANDONED` or `FAILED`, this field is\npopulated.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Status error = 96784904;</code>\n\n@return The error.",
     :setter-doc
       "<pre>\n[Output Only] If state is `ABANDONED` or `FAILED`, this field is\npopulated.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Status error = 96784904;</code>"}
    :gcp.compute.v1/Status]
   [:state
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Status of the action, which can be one of the following:\n`PROPAGATING`, `PROPAGATED`, `ABANDONED`, `FAILED`, or `DONE`.\nCheck the State enum for the list of possible values.\n</pre>\n\n<code>optional string state = 109757585;</code>\n\n@return The state.",
     :setter-doc
       "<pre>\n[Output Only] Status of the action, which can be one of the following:\n`PROPAGATING`, `PROPAGATED`, `ABANDONED`, `FAILED`, or `DONE`.\nCheck the State enum for the list of possible values.\n</pre>\n\n<code>optional string state = 109757585;</code>\n\n@param value The state to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo"
  {:gcp.compute.v1/SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo
     schema,
   :gcp.compute.v1/SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo.State
     State-schema})