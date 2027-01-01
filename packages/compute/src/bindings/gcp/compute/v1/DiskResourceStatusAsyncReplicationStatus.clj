;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DiskResourceStatusAsyncReplicationStatus
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DiskResourceStatusAsyncReplicationStatus}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DiskResourceStatusAsyncReplicationStatus"
   :gcp.dev/certification
     {:base-seed 1798810099341
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810099341 :standard 1798810099342 :stress 1798810099343}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:19.344067978Z"}}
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
      "<pre>\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.DiskResourceStatusAsyncReplicationStatus.State}",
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
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DiskResourceStatusAsyncReplicationStatus}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DiskResourceStatusAsyncReplicationStatus}
   [:state
    {:optional true,
     :getter-doc
       "<pre>\n\nCheck the State enum for the list of possible values.\n</pre>\n\n<code>optional string state = 109757585;</code>\n\n@return The state.",
     :setter-doc
       "<pre>\n\nCheck the State enum for the list of possible values.\n</pre>\n\n<code>optional string state = 109757585;</code>\n\n@param value The state to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.DiskResourceStatusAsyncReplicationStatus"
  {:gcp.compute.v1/DiskResourceStatusAsyncReplicationStatus schema,
   :gcp.compute.v1/DiskResourceStatusAsyncReplicationStatus.State State-schema})