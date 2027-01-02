;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.BatchCreateRepositoriesRequest
  {:doc
     "Message for creating repositoritories in batch.\n\nProtobuf type `google.devtools.cloudbuild.v2.BatchCreateRepositoriesRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.BatchCreateRepositoriesRequest"
   :gcp.dev/certification
     {:base-seed 1798854188716
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854188716 :standard 1798854188717 :stress 1798854188718}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:08.733251212Z"}}
  (:refer-clojure :only [cond-> declare defn get let mapv seq some? when])
  (:require [gcp.cloudbuild.v2.CreateRepositoryRequest :as
             CreateRepositoryRequest]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 BatchCreateRepositoriesRequest
            BatchCreateRepositoriesRequest$Builder]))

(declare from-edn to-edn)

(defn ^BatchCreateRepositoriesRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/BatchCreateRepositoriesRequest
                  arg
                  :from-edn)
  (let [builder (BatchCreateRepositoriesRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (seq (get arg :requests))
      (.addAllRequests builder
                       (mapv CreateRepositoryRequest/from-edn
                         (get arg :requests))))
    (.build builder)))

(defn to-edn
  [^BatchCreateRepositoriesRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :requests (mapv CreateRepositoryRequest/to-edn
                                   (.getRequestsList arg))})]
      (global/strict! :gcp.cloudbuild.v2/BatchCreateRepositoriesRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message for creating repositoritories in batch.\n\nProtobuf type `google.devtools.cloudbuild.v2.BatchCreateRepositoriesRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/BatchCreateRepositoriesRequest}
   [:parent
    {:doc
       "Required. The connection to contain all the repositories being created.\nFormat: projects/*/locations/*/connections/*\nThe parent field in the CreateRepositoryRequest messages\nmust either be empty or match this field.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:requests
    {:doc
       "Required. The request messages specifying the repositories to create.\n\n`repeated .google.devtools.cloudbuild.v2.CreateRepositoryRequest requests = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.cloudbuild.v2/CreateRepositoryRequest]]])

(global/include-registry! "gcp.cloudbuild.v2.BatchCreateRepositoriesRequest"
                          {:gcp.cloudbuild.v2/BatchCreateRepositoriesRequest
                             schema})