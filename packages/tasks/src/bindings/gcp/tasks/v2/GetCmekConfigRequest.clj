;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.GetCmekConfigRequest
  {:doc
     "<pre>\nRequest message for\n[GetCmekConfig][google.cloud.tasks.v2.CloudTasks.GetCmekConfig].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.GetCmekConfigRequest}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.GetCmekConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798409797288
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798409797288 :standard 1798409797289 :stress 1798409797290}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:16:40.823755883Z"}}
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
  {:post [(global/strict! :gcp.tasks.v2/GetCmekConfigRequest % :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[GetCmekConfig][google.cloud.tasks.v2.CloudTasks.GetCmekConfig].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.GetCmekConfigRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/GetCmekConfigRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The config. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/CmekConfig`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The config. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/CmekConfig`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.GetCmekConfigRequest"
                          {:gcp.tasks.v2/GetCmekConfigRequest schema})