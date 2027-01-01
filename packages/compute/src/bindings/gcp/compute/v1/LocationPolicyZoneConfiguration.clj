;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.LocationPolicyZoneConfiguration
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.LocationPolicyZoneConfiguration}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.LocationPolicyZoneConfiguration"
   :gcp.dev/certification
     {:base-seed 1798810104217
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810104217 :standard 1798810104218 :stress 1798810104219}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:24.220165198Z"}}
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
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.LocationPolicyZoneConfiguration}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/LocationPolicyZoneConfiguration}
   [:zone
    {:optional true,
     :getter-doc
       "<pre>\nThe URL of the zone.\nThe zone must exist in the region where the request is called.\nZones must be represented as valid partial URLs,\nsuch as zones/us-central1-a.\n</pre>\n\n<code>optional string zone = 3744684;</code>\n\n@return The zone.",
     :setter-doc
       "<pre>\nThe URL of the zone.\nThe zone must exist in the region where the request is called.\nZones must be represented as valid partial URLs,\nsuch as zones/us-central1-a.\n</pre>\n\n<code>optional string zone = 3744684;</code>\n\n@param value The zone to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.LocationPolicyZoneConfiguration"
                          {:gcp.compute.v1/LocationPolicyZoneConfiguration
                             schema})