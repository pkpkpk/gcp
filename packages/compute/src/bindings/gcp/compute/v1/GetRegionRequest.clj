;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetRegionRequest
  {:doc
     "A request message for Regions.Get. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetRegionRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetRegionRequest"
   :gcp.dev/certification
     {:base-seed 1798842833608
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842833608 :standard 1798842833609 :stress 1798842833610}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:53.612047549Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetRegionRequest
            GetRegionRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetRegionRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetRegionRequest arg :from-edn)
  (let [builder (GetRegionRequest/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :region)) (.setRegion builder (get arg :region)))
    (.build builder)))

(defn to-edn
  [^GetRegionRequest arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg), :region (.getRegion arg)})]
      (global/strict! :gcp.compute.v1/GetRegionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Regions.Get. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetRegionRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetRegionRequest}
   [:project
    {:doc
       "Project ID for this request.\n\n`string project = 227560217 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:region
    {:doc
       "Name of the region resource to return.\n\n`string region = 138946292 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GetRegionRequest"
                          {:gcp.compute.v1/GetRegionRequest schema})