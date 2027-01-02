;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ShieldedInstanceIntegrityPolicy
  {:doc
     "The policy describes the baseline against which\nInstance boot integrity is measured.\n\nProtobuf type `google.cloud.compute.v1.ShieldedInstanceIntegrityPolicy`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ShieldedInstanceIntegrityPolicy"
   :gcp.dev/certification
     {:base-seed 1798842826921
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842826921 :standard 1798842826922 :stress 1798842826923}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:46.923700786Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ShieldedInstanceIntegrityPolicy
            ShieldedInstanceIntegrityPolicy$Builder]))

(declare from-edn to-edn)

(defn ^ShieldedInstanceIntegrityPolicy from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ShieldedInstanceIntegrityPolicy arg :from-edn)
  (let [builder (ShieldedInstanceIntegrityPolicy/newBuilder)]
    (when (some? (get arg :updateAutoLearnPolicy))
      (.setUpdateAutoLearnPolicy builder (get arg :updateAutoLearnPolicy)))
    (.build builder)))

(defn to-edn
  [^ShieldedInstanceIntegrityPolicy arg]
  (when arg
    (let [res (cond-> {}
                (.hasUpdateAutoLearnPolicy arg) (assoc :updateAutoLearnPolicy
                                                  (.getUpdateAutoLearnPolicy
                                                    arg)))]
      (global/strict! :gcp.compute.v1/ShieldedInstanceIntegrityPolicy
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The policy describes the baseline against which\nInstance boot integrity is measured.\n\nProtobuf type `google.cloud.compute.v1.ShieldedInstanceIntegrityPolicy`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ShieldedInstanceIntegrityPolicy}
   [:updateAutoLearnPolicy
    {:optional true,
     :doc
       "Updates the integrity policy baseline using the\nmeasurements from the VM instance's most recent boot.\n\n`optional bool update_auto_learn_policy = 245490215;`"}
    :boolean]])

(global/include-registry! "gcp.compute.v1.ShieldedInstanceIntegrityPolicy"
                          {:gcp.compute.v1/ShieldedInstanceIntegrityPolicy
                             schema})