;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.GetInstanceRequest
  {:doc "Protobuf type {@code google.cloud.run.v2.GetInstanceRequest}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.GetInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798408385274
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408385274 :standard 1798408385275 :stress 1798408385276}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:53:07.977805062Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 GetInstanceRequest
            GetInstanceRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/GetInstanceRequest arg :from-edn)
  (let [builder (GetInstanceRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetInstanceRequest arg]
  {:post [(global/strict! :gcp.run.v2/GetInstanceRequest % :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type {@code google.cloud.run.v2.GetInstanceRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/GetInstanceRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the Instance to retrieve.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the Instance to retrieve.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.GetInstanceRequest"
                          {:gcp.run.v2/GetInstanceRequest schema})