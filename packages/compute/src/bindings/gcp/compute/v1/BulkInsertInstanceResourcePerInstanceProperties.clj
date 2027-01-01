;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.BulkInsertInstanceResourcePerInstanceProperties
  {:doc
     "<pre>\nPer-instance properties to be set on individual instances.\nTo be extended in the future.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.BulkInsertInstanceResourcePerInstanceProperties}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn
     "com.google.cloud.compute.v1.BulkInsertInstanceResourcePerInstanceProperties"
   :gcp.dev/certification
     {:base-seed 1798810103095
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810103095 :standard 1798810103096 :stress 1798810103097}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:23.098744237Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1
            BulkInsertInstanceResourcePerInstanceProperties
            BulkInsertInstanceResourcePerInstanceProperties$Builder]))

(declare from-edn to-edn)

(defn ^BulkInsertInstanceResourcePerInstanceProperties from-edn
  [arg]
  (global/strict!
    :gcp.compute.v1/BulkInsertInstanceResourcePerInstanceProperties
    arg
    :from-edn)
  (let [builder (BulkInsertInstanceResourcePerInstanceProperties/newBuilder)]
    (when (some? (get arg :hostname))
      (.setHostname builder (get arg :hostname)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^BulkInsertInstanceResourcePerInstanceProperties arg]
  (when arg
    (let [res (cond-> {}
                (.hasHostname arg) (assoc :hostname (.getHostname arg))
                (.hasName arg) (assoc :name (.getName arg)))]
      (global/strict!
        :gcp.compute.v1/BulkInsertInstanceResourcePerInstanceProperties
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nPer-instance properties to be set on individual instances.\nTo be extended in the future.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.BulkInsertInstanceResourcePerInstanceProperties}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/BulkInsertInstanceResourcePerInstanceProperties}
   [:hostname
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the hostname of the instance. More details in:\nhttps://cloud.google.com/compute/docs/instances/custom-hostname-vm#naming_convention\n</pre>\n\n<code>optional string hostname = 237067315;</code>\n\n@return The hostname.",
     :setter-doc
       "<pre>\nSpecifies the hostname of the instance. More details in:\nhttps://cloud.google.com/compute/docs/instances/custom-hostname-vm#naming_convention\n</pre>\n\n<code>optional string hostname = 237067315;</code>\n\n@param value The hostname to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. This field is only temporary. It will be removed. Do not use it.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@return The name."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.BulkInsertInstanceResourcePerInstanceProperties"
  {:gcp.compute.v1/BulkInsertInstanceResourcePerInstanceProperties schema})