;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.UpdateCmekConfigRequest
  {:doc
     "<pre>\nRequest message for\n[UpdateCmekConfig][google.cloud.tasks.v2.CloudTasks.UpdateCmekConfig].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.UpdateCmekConfigRequest}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.UpdateCmekConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798637274309
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637274309 :standard 1798637274310 :stress 1798637274311}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:54.314869025Z"}}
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
      "<pre>\nRequest message for\n[UpdateCmekConfig][google.cloud.tasks.v2.CloudTasks.UpdateCmekConfig].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.UpdateCmekConfigRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/UpdateCmekConfigRequest}
   [:cmekConfig
    {:getter-doc
       "<pre>\nRequired. The config to update.  Its name attribute distinguishes it.\n</pre>\n\n<code>\n.google.cloud.tasks.v2.CmekConfig cmek_config = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The cmekConfig.",
     :setter-doc
       "<pre>\nRequired. The config to update.  Its name attribute distinguishes it.\n</pre>\n\n<code>\n.google.cloud.tasks.v2.CmekConfig cmek_config = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.tasks.v2/CmekConfig]
   [:updateMask
    {:optional true,
     :getter-doc
       "<pre>\nList of fields to be updated in this request.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nList of fields to be updated in this request.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.tasks.v2.UpdateCmekConfigRequest"
                          {:gcp.tasks.v2/UpdateCmekConfigRequest schema})