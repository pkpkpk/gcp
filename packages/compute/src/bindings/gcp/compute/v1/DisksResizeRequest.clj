;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DisksResizeRequest
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DisksResizeRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DisksResizeRequest"
   :gcp.dev/certification
     {:base-seed 1798810103035
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810103035 :standard 1798810103036 :stress 1798810103037}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:23.038521548Z"}}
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
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DisksResizeRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DisksResizeRequest}
   [:sizeGb
    {:optional true,
     :getter-doc
       "<pre>\nThe new size of the persistent disk, which is specified in GB.\n</pre>\n\n<code>optional int64 size_gb = 494929369;</code>\n\n@return The sizeGb.",
     :setter-doc
       "<pre>\nThe new size of the persistent disk, which is specified in GB.\n</pre>\n\n<code>optional int64 size_gb = 494929369;</code>\n\n@param value The sizeGb to set.\n@return This builder for chaining."}
    :i64]])

(global/include-registry! "gcp.compute.v1.DisksResizeRequest"
                          {:gcp.compute.v1/DisksResizeRequest schema})