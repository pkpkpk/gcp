;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.BulkInsertInstanceResourcePerInstanceProperties
  {:doc
     "Per-instance properties to be set on individual instances.\nTo be extended in the future.\n\nProtobuf type `google.cloud.compute.v1.BulkInsertInstanceResourcePerInstanceProperties`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn
     "com.google.cloud.compute.v1.BulkInsertInstanceResourcePerInstanceProperties"
   :gcp.dev/certification
     {:base-seed 1798842829688
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842829688 :standard 1798842829689 :stress 1798842829690}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:49.692156510Z"}}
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
      "Per-instance properties to be set on individual instances.\nTo be extended in the future.\n\nProtobuf type `google.cloud.compute.v1.BulkInsertInstanceResourcePerInstanceProperties`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/BulkInsertInstanceResourcePerInstanceProperties}
   [:hostname
    {:optional true,
     :doc
       "Specifies the hostname of the instance. More details in:\nhttps://cloud.google.com/compute/docs/instances/custom-hostname-vm#naming_convention\n\n`optional string hostname = 237067315;`"}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :read-only true,
     :doc
       "Output only. This field is only temporary. It will be removed. Do not use it.\n\n`optional string name = 3373707;`"}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.BulkInsertInstanceResourcePerInstanceProperties"
  {:gcp.compute.v1/BulkInsertInstanceResourcePerInstanceProperties schema})