;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DiskResourceStatusAsyncReplicationStatus
  {:doc
     "Protobuf type `google.cloud.compute.v1.DiskResourceStatusAsyncReplicationStatus`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DiskResourceStatusAsyncReplicationStatus"
   :gcp.dev/certification
     {:base-seed 1798842825704
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842825704 :standard 1798842825705 :stress 1798842825706}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:45.707622027Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DiskResourceStatusAsyncReplicationStatus
            DiskResourceStatusAsyncReplicationStatus$Builder
            DiskResourceStatusAsyncReplicationStatus$State]))

(declare from-edn to-edn State-from-edn State-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "Protobuf enum `google.cloud.compute.v1.DiskResourceStatusAsyncReplicationStatus.State`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/DiskResourceStatusAsyncReplicationStatus.State}
   "UNDEFINED_STATE" "ACTIVE" "CREATED" "STARTING" "STATE_UNSPECIFIED" "STOPPED"
   "STOPPING"])

(defn ^DiskResourceStatusAsyncReplicationStatus from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DiskResourceStatusAsyncReplicationStatus
                  arg
                  :from-edn)
  (let [builder (DiskResourceStatusAsyncReplicationStatus/newBuilder)]
    (when (some? (get arg :state)) (.setState builder (get arg :state)))
    (.build builder)))

(defn to-edn
  [^DiskResourceStatusAsyncReplicationStatus arg]
  (when arg
    (let [res (cond-> {} (.hasState arg) (assoc :state (.getState arg)))]
      (global/strict! :gcp.compute.v1/DiskResourceStatusAsyncReplicationStatus
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type `google.cloud.compute.v1.DiskResourceStatusAsyncReplicationStatus`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DiskResourceStatusAsyncReplicationStatus}
   [:state
    {:optional true,
     :doc
       "Check the State enum for the list of possible values.\n\n`optional string state = 109757585;`"}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.DiskResourceStatusAsyncReplicationStatus"
  {:gcp.compute.v1/DiskResourceStatusAsyncReplicationStatus schema,
   :gcp.compute.v1/DiskResourceStatusAsyncReplicationStatus.State State-schema})