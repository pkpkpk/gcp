;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DeleteGlobalOperationRequest
  {:doc
     "A request message for GlobalOperations.Delete. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.DeleteGlobalOperationRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DeleteGlobalOperationRequest"
   :gcp.dev/certification
     {:base-seed 1798842834981
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842834981 :standard 1798842834982 :stress 1798842834983}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:54.984058308Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DeleteGlobalOperationRequest
            DeleteGlobalOperationRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteGlobalOperationRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DeleteGlobalOperationRequest arg :from-edn)
  (let [builder (DeleteGlobalOperationRequest/newBuilder)]
    (when (some? (get arg :operation))
      (.setOperation builder (get arg :operation)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^DeleteGlobalOperationRequest arg]
  (when arg
    (let [res (cond-> {:operation (.getOperation arg),
                       :project (.getProject arg)})]
      (global/strict! :gcp.compute.v1/DeleteGlobalOperationRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for GlobalOperations.Delete. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.DeleteGlobalOperationRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DeleteGlobalOperationRequest}
   [:operation
    {:doc
       "Name of the Operations resource to delete, or its unique numeric\nidentifier.\n\n`string operation = 52090215 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:project
    {:doc
       "Project ID for this request.\n\n`string project = 227560217 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.DeleteGlobalOperationRequest"
                          {:gcp.compute.v1/DeleteGlobalOperationRequest schema})