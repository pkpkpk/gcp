;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.BundledLocalSsds
  {:doc "Protobuf type `google.cloud.compute.v1.BundledLocalSsds`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.BundledLocalSsds"
   :gcp.dev/certification
     {:base-seed 1798842826220
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842826220 :standard 1798842826221 :stress 1798842826222}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:46.223246241Z"}}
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
    :doc "Protobuf type `google.cloud.compute.v1.BundledLocalSsds`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/BundledLocalSsds}
   [:defaultInterface
    {:optional true,
     :doc
       "The default disk interface if the interface is not specified.\n\n`optional string default_interface = 17309883;`"}
    [:string {:gen/max 1}]]
   [:partitionCount
    {:optional true,
     :doc
       "The number of partitions.\n\n`optional int32 partition_count = 408514426;`"}
    :i32]])

(global/include-registry! "gcp.compute.v1.BundledLocalSsds"
                          {:gcp.compute.v1/BundledLocalSsds schema})