;; THIS FILE IS GENERATED; DO NOT EDIT
(ns
  gcp.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo
  {:doc
     "Protobuf type `google.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn
     "com.google.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo"
   :gcp.dev/certification
     {:base-seed 1798842824078
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842824078 :standard 1798842824079 :stress 1798842824080}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:44.088418418Z"}}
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
      "[Output Only] Status of the action, which can be one of the following:\n`PROPAGATING`, `PROPAGATED`, `ABANDONED`, `FAILED`, or `DONE`.\n\nProtobuf enum `google.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo.State`",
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
      "Protobuf type `google.cloud.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo`",
    :gcp/category :protobuf-message,
    :gcp/key
      :gcp.compute.v1/SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo}
   [:error
    {:optional true,
     :doc
       "[Output Only] If state is `ABANDONED` or `FAILED`, this field is\npopulated.\n\n`optional .google.cloud.compute.v1.Status error = 96784904;`"}
    :gcp.compute.v1/Status]
   [:state
    {:optional true,
     :doc
       "[Output Only] Status of the action, which can be one of the following:\n`PROPAGATING`, `PROPAGATED`, `ABANDONED`, `FAILED`, or `DONE`.\nCheck the State enum for the list of possible values.\n\n`optional string state = 109757585;`"}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo"
  {:gcp.compute.v1/SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo
     schema,
   :gcp.compute.v1/SetCommonInstanceMetadataOperationMetadataPerLocationOperationInfo.State
     State-schema})