;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DisksResizeRequest
  {:doc "Protobuf type `google.cloud.compute.v1.DisksResizeRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DisksResizeRequest"
   :gcp.dev/certification
     {:base-seed 1798842829621
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842829621 :standard 1798842829622 :stress 1798842829623}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:49.624522093Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DisksResizeRequest
            DisksResizeRequest$Builder]))

(declare from-edn to-edn)

(defn ^DisksResizeRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DisksResizeRequest arg :from-edn)
  (let [builder (DisksResizeRequest/newBuilder)]
    (when (some? (get arg :sizeGb))
      (.setSizeGb builder (long (get arg :sizeGb))))
    (.build builder)))

(defn to-edn
  [^DisksResizeRequest arg]
  (when arg
    (let [res (cond-> {} (.hasSizeGb arg) (assoc :sizeGb (.getSizeGb arg)))]
      (global/strict! :gcp.compute.v1/DisksResizeRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.DisksResizeRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DisksResizeRequest}
   [:sizeGb
    {:optional true,
     :doc
       "The new size of the persistent disk, which is specified in GB.\n\n`optional int64 size_gb = 494929369;`"}
    :i64]])

(global/include-registry! "gcp.compute.v1.DisksResizeRequest"
                          {:gcp.compute.v1/DisksResizeRequest schema})