;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetDiskRequest
  {:doc
     "A request message for Disks.Get. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetDiskRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetDiskRequest"
   :gcp.dev/certification
     {:base-seed 1798842833512
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842833512 :standard 1798842833513 :stress 1798842833514}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:53.516145315Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetDiskRequest GetDiskRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetDiskRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetDiskRequest arg :from-edn)
  (let [builder (GetDiskRequest/newBuilder)]
    (when (some? (get arg :disk)) (.setDisk builder (get arg :disk)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^GetDiskRequest arg]
  (when arg
    (let [res (cond-> {:disk (.getDisk arg),
                       :project (.getProject arg),
                       :zone (.getZone arg)})]
      (global/strict! :gcp.compute.v1/GetDiskRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Disks.Get. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetDiskRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetDiskRequest}
   [:disk
    {:doc
       "Name of the persistent disk to return.\n\n`string disk = 3083677 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:project
    {:doc
       "Project ID for this request.\n\n`string project = 227560217 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:zone
    {:doc
       "The name of the zone for this request.\n\n`string zone = 3744684 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GetDiskRequest"
                          {:gcp.compute.v1/GetDiskRequest schema})