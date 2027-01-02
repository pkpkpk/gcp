;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DeleteGlobalOperationResponse
  {:doc
     "A response message for GlobalOperations.Delete. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.DeleteGlobalOperationResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DeleteGlobalOperationResponse"
   :gcp.dev/certification
     {:base-seed 1798842834162
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842834162 :standard 1798842834163 :stress 1798842834164}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:54.164126838Z"}}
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
      "A response message for GlobalOperations.Delete. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.DeleteGlobalOperationResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DeleteGlobalOperationResponse}])

(global/include-registry! "gcp.compute.v1.DeleteGlobalOperationResponse"
                          {:gcp.compute.v1/DeleteGlobalOperationResponse
                             schema})