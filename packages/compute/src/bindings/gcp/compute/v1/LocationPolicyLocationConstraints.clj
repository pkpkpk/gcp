;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.LocationPolicyLocationConstraints
  {:doc
     "Per-zone constraints on location policy for this zone.\n\nProtobuf type `google.cloud.compute.v1.LocationPolicyLocationConstraints`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.LocationPolicyLocationConstraints"
   :gcp.dev/certification
     {:base-seed 1798842822867
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842822867 :standard 1798842822868 :stress 1798842822869}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:42.870313097Z"}}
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
      "Per-zone constraints on location policy for this zone.\n\nProtobuf type `google.cloud.compute.v1.LocationPolicyLocationConstraints`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/LocationPolicyLocationConstraints}
   [:maxCount
    {:optional true,
     :doc
       "Maximum number of items that are allowed to be placed in this zone.\nThe value must be non-negative.\n\n`optional int32 max_count = 287620724;`"}
    :i32]])

(global/include-registry! "gcp.compute.v1.LocationPolicyLocationConstraints"
                          {:gcp.compute.v1/LocationPolicyLocationConstraints
                             schema})