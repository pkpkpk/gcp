;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.LocationPolicyLocationConstraints
  {:doc
     "<pre>\nPer-zone constraints on location policy for this zone.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.LocationPolicyLocationConstraints}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.LocationPolicyLocationConstraints"
   :gcp.dev/certification
     {:base-seed 1798810096704
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810096704 :standard 1798810096705 :stress 1798810096706}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:16.706443443Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 LocationPolicyLocationConstraints
            LocationPolicyLocationConstraints$Builder]))

(declare from-edn to-edn)

(defn ^LocationPolicyLocationConstraints from-edn
  [arg]
  (global/strict! :gcp.compute.v1/LocationPolicyLocationConstraints
                  arg
                  :from-edn)
  (let [builder (LocationPolicyLocationConstraints/newBuilder)]
    (when (some? (get arg :maxCount))
      (.setMaxCount builder (int (get arg :maxCount))))
    (.build builder)))

(defn to-edn
  [^LocationPolicyLocationConstraints arg]
  (when arg
    (let [res (cond-> {}
                (.hasMaxCount arg) (assoc :maxCount (.getMaxCount arg)))]
      (global/strict! :gcp.compute.v1/LocationPolicyLocationConstraints
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nPer-zone constraints on location policy for this zone.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.LocationPolicyLocationConstraints}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/LocationPolicyLocationConstraints}
   [:maxCount
    {:optional true,
     :getter-doc
       "<pre>\nMaximum number of items that are allowed to be placed in this zone.\nThe value must be non-negative.\n</pre>\n\n<code>optional int32 max_count = 287620724;</code>\n\n@return The maxCount.",
     :setter-doc
       "<pre>\nMaximum number of items that are allowed to be placed in this zone.\nThe value must be non-negative.\n</pre>\n\n<code>optional int32 max_count = 287620724;</code>\n\n@param value The maxCount to set.\n@return This builder for chaining."}
    :i32]])

(global/include-registry! "gcp.compute.v1.LocationPolicyLocationConstraints"
                          {:gcp.compute.v1/LocationPolicyLocationConstraints
                             schema})