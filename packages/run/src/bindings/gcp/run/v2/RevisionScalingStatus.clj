;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.RevisionScalingStatus
  {:doc
     "<pre>\nEffective settings for the current revision\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.RevisionScalingStatus}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.RevisionScalingStatus"
   :gcp.dev/certification
     {:base-seed 1798408401998
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408401998 :standard 1798408401999 :stress 1798408402000}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:53:24.682039532Z"}}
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
  {:post [(global/strict! :gcp.run.v2/RevisionScalingStatus % :to-edn)]}
  (when arg
    (cond-> {}
      (.getDesiredMinInstanceCount arg) (assoc :desiredMinInstanceCount
                                          (.getDesiredMinInstanceCount arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nEffective settings for the current revision\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.RevisionScalingStatus}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/RevisionScalingStatus}
   [:desiredMinInstanceCount
    {:optional true,
     :getter-doc
       "<pre>\nThe current number of min instances provisioned for this revision.\n</pre>\n\n<code>int32 desired_min_instance_count = 1;</code>\n\n@return The desiredMinInstanceCount.",
     :setter-doc
       "<pre>\nThe current number of min instances provisioned for this revision.\n</pre>\n\n<code>int32 desired_min_instance_count = 1;</code>\n\n@param value The desiredMinInstanceCount to set.\n@return This builder for chaining."}
    :i32]])

(global/include-registry! "gcp.run.v2.RevisionScalingStatus"
                          {:gcp.run.v2/RevisionScalingStatus schema})