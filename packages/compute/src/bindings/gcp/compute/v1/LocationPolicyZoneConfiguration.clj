;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.LocationPolicyZoneConfiguration
  {:doc "Protobuf type `google.cloud.compute.v1.LocationPolicyZoneConfiguration`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.LocationPolicyZoneConfiguration"
   :gcp.dev/certification
     {:base-seed 1798842830934
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842830934 :standard 1798842830935 :stress 1798842830936}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:50.937734224Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 LocationPolicyZoneConfiguration
            LocationPolicyZoneConfiguration$Builder]))

(declare from-edn to-edn)

(defn ^LocationPolicyZoneConfiguration from-edn
  [arg]
  (global/strict! :gcp.compute.v1/LocationPolicyZoneConfiguration arg :from-edn)
  (let [builder (LocationPolicyZoneConfiguration/newBuilder)]
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^LocationPolicyZoneConfiguration arg]
  (when arg
    (let [res (cond-> {} (.hasZone arg) (assoc :zone (.getZone arg)))]
      (global/strict! :gcp.compute.v1/LocationPolicyZoneConfiguration
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type `google.cloud.compute.v1.LocationPolicyZoneConfiguration`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/LocationPolicyZoneConfiguration}
   [:zone
    {:optional true,
     :doc
       "The URL of the zone.\nThe zone must exist in the region where the request is called.\nZones must be represented as valid partial URLs,\nsuch as zones/us-central1-a.\n\n`optional string zone = 3744684;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.LocationPolicyZoneConfiguration"
                          {:gcp.compute.v1/LocationPolicyZoneConfiguration
                             schema})