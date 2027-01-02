;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.RevisionScalingStatus
  {:doc
     "Effective settings for the current revision\n\nProtobuf type `google.cloud.run.v2.RevisionScalingStatus`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.RevisionScalingStatus"
   :gcp.dev/certification
     {:base-seed 1798842884250
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842884250 :standard 1798842884251 :stress 1798842884252}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:44.253574630Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 RevisionScalingStatus
            RevisionScalingStatus$Builder]))

(declare from-edn to-edn)

(defn ^RevisionScalingStatus from-edn
  [arg]
  (global/strict! :gcp.run.v2/RevisionScalingStatus arg :from-edn)
  (let [builder (RevisionScalingStatus/newBuilder)]
    (when (some? (get arg :desiredMinInstanceCount))
      (.setDesiredMinInstanceCount builder
                                   (int (get arg :desiredMinInstanceCount))))
    (.build builder)))

(defn to-edn
  [^RevisionScalingStatus arg]
  (when arg
    (let [res (cond-> {}
                (.getDesiredMinInstanceCount arg)
                  (assoc :desiredMinInstanceCount
                    (.getDesiredMinInstanceCount arg)))]
      (global/strict! :gcp.run.v2/RevisionScalingStatus res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Effective settings for the current revision\n\nProtobuf type `google.cloud.run.v2.RevisionScalingStatus`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/RevisionScalingStatus}
   [:desiredMinInstanceCount
    {:optional true,
     :doc
       "The current number of min instances provisioned for this revision.\n\n`int32 desired_min_instance_count = 1;`"}
    :i32]])

(global/include-registry! "gcp.run.v2.RevisionScalingStatus"
                          {:gcp.run.v2/RevisionScalingStatus schema})