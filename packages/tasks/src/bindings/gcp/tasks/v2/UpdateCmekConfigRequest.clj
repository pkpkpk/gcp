;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.UpdateCmekConfigRequest
  {:doc
     "Request message for\n[UpdateCmekConfig][google.cloud.tasks.v2.CloudTasks.UpdateCmekConfig].\n\nProtobuf type `google.cloud.tasks.v2.UpdateCmekConfigRequest`"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.UpdateCmekConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798842905346
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842905346 :standard 1798842905347 :stress 1798842905348}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:05.352843252Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.tasks.v2.CmekConfig :as CmekConfig])
  (:import [com.google.cloud.tasks.v2 UpdateCmekConfigRequest
            UpdateCmekConfigRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateCmekConfigRequest from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/UpdateCmekConfigRequest arg :from-edn)
  (let [builder (UpdateCmekConfigRequest/newBuilder)]
    (when (some? (get arg :cmekConfig))
      (.setCmekConfig builder (CmekConfig/from-edn (get arg :cmekConfig))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateCmekConfigRequest arg]
  (when arg
    (let [res (cond-> {:cmekConfig (CmekConfig/to-edn (.getCmekConfig arg))}
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg))))]
      (global/strict! :gcp.tasks.v2/UpdateCmekConfigRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[UpdateCmekConfig][google.cloud.tasks.v2.CloudTasks.UpdateCmekConfig].\n\nProtobuf type `google.cloud.tasks.v2.UpdateCmekConfigRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/UpdateCmekConfigRequest}
   [:cmekConfig
    {:doc
       "Required. The config to update.  Its name attribute distinguishes it.\n\n`.google.cloud.tasks.v2.CmekConfig cmek_config = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.tasks.v2/CmekConfig]
   [:updateMask
    {:optional true,
     :doc
       "List of fields to be updated in this request.\n\n`.google.protobuf.FieldMask update_mask = 2;`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.tasks.v2.UpdateCmekConfigRequest"
                          {:gcp.tasks.v2/UpdateCmekConfigRequest schema})