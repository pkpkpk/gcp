;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.GetInstanceRequest
  {:doc "Protobuf type {@code google.cloud.run.v2.GetInstanceRequest}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.GetInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798637209361
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637209361 :standard 1798637209362 :stress 1798637209363}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:49.364441068Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.run.v2/GetInstanceRequest res :to-edn)
      res)))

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