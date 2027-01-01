;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DeleteGlobalOperationResponse
  {:doc
     "<pre>\nA response message for GlobalOperations.Delete. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DeleteGlobalOperationResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DeleteGlobalOperationResponse"
   :gcp.dev/certification
     {:base-seed 1798810107019
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810107019 :standard 1798810107020 :stress 1798810107021}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:27.020940293Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DeleteGlobalOperationResponse
            DeleteGlobalOperationResponse$Builder]))

(declare from-edn to-edn)

(defn ^DeleteGlobalOperationResponse from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DeleteGlobalOperationResponse arg :from-edn)
  (let [builder (DeleteGlobalOperationResponse/newBuilder)] (.build builder)))

(defn to-edn
  [^DeleteGlobalOperationResponse arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.compute.v1/DeleteGlobalOperationResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA response message for GlobalOperations.Delete. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DeleteGlobalOperationResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DeleteGlobalOperationResponse}])

(global/include-registry! "gcp.compute.v1.DeleteGlobalOperationResponse"
                          {:gcp.compute.v1/DeleteGlobalOperationResponse
                             schema})