;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.GetCmekConfigRequest
  {:doc
     "Request message for\n[GetCmekConfig][google.cloud.tasks.v2.CloudTasks.GetCmekConfig].\n\nProtobuf type `google.cloud.tasks.v2.GetCmekConfigRequest`"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.GetCmekConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798842904248
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842904248 :standard 1798842904249 :stress 1798842904250}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:04.251863666Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 GetCmekConfigRequest
            GetCmekConfigRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetCmekConfigRequest from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/GetCmekConfigRequest arg :from-edn)
  (let [builder (GetCmekConfigRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetCmekConfigRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.tasks.v2/GetCmekConfigRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[GetCmekConfig][google.cloud.tasks.v2.CloudTasks.GetCmekConfig].\n\nProtobuf type `google.cloud.tasks.v2.GetCmekConfigRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/GetCmekConfigRequest}
   [:name
    {:doc
       "Required. The config. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/CmekConfig`\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.GetCmekConfigRequest"
                          {:gcp.tasks.v2/GetCmekConfigRequest schema})