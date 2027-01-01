;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.BundledLocalSsds
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.BundledLocalSsds}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.BundledLocalSsds"
   :gcp.dev/certification
     {:base-seed 1798810099823
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810099823 :standard 1798810099824 :stress 1798810099825}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:19.826862716Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 BundledLocalSsds
            BundledLocalSsds$Builder]))

(declare from-edn to-edn)

(defn ^BundledLocalSsds from-edn
  [arg]
  (global/strict! :gcp.compute.v1/BundledLocalSsds arg :from-edn)
  (let [builder (BundledLocalSsds/newBuilder)]
    (when (some? (get arg :defaultInterface))
      (.setDefaultInterface builder (get arg :defaultInterface)))
    (when (some? (get arg :partitionCount))
      (.setPartitionCount builder (int (get arg :partitionCount))))
    (.build builder)))

(defn to-edn
  [^BundledLocalSsds arg]
  (when arg
    (let [res (cond-> {}
                (.hasDefaultInterface arg) (assoc :defaultInterface
                                             (.getDefaultInterface arg))
                (.hasPartitionCount arg) (assoc :partitionCount
                                           (.getPartitionCount arg)))]
      (global/strict! :gcp.compute.v1/BundledLocalSsds res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.BundledLocalSsds}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/BundledLocalSsds}
   [:defaultInterface
    {:optional true,
     :getter-doc
       "<pre>\nThe default disk interface if the interface is not specified.\n</pre>\n\n<code>optional string default_interface = 17309883;</code>\n\n@return The defaultInterface.",
     :setter-doc
       "<pre>\nThe default disk interface if the interface is not specified.\n</pre>\n\n<code>optional string default_interface = 17309883;</code>\n\n@param value The defaultInterface to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:partitionCount
    {:optional true,
     :getter-doc
       "<pre>\nThe number of partitions.\n</pre>\n\n<code>optional int32 partition_count = 408514426;</code>\n\n@return The partitionCount.",
     :setter-doc
       "<pre>\nThe number of partitions.\n</pre>\n\n<code>optional int32 partition_count = 408514426;</code>\n\n@param value The partitionCount to set.\n@return This builder for chaining."}
    :i32]])

(global/include-registry! "gcp.compute.v1.BundledLocalSsds"
                          {:gcp.compute.v1/BundledLocalSsds schema})