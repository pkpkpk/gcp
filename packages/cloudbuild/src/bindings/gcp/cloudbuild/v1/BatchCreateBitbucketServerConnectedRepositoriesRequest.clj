;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesRequest
  {:doc
     "RPC request object accepted by\nBatchCreateBitbucketServerConnectedRepositories RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesRequest`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn
     "com.google.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesRequest"
   :gcp.dev/certification
     {:base-seed 1798854188764
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854188764 :standard 1798854188765 :stress 1798854188766}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:08.783402566Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.cloudbuild.v1.CreateBitbucketServerConnectedRepositoryRequest
             :as CreateBitbucketServerConnectedRepositoryRequest]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1
            BatchCreateBitbucketServerConnectedRepositoriesRequest
            BatchCreateBitbucketServerConnectedRepositoriesRequest$Builder]))

(declare from-edn to-edn)

(defn ^BatchCreateBitbucketServerConnectedRepositoriesRequest from-edn
  [arg]
  (global/strict!
    :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesRequest
    arg
    :from-edn)
  (let [builder
          (BatchCreateBitbucketServerConnectedRepositoriesRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (seq (get arg :requests))
      (.addAllRequests
        builder
        (mapv CreateBitbucketServerConnectedRepositoryRequest/from-edn
          (get arg :requests))))
    (.build builder)))

(defn to-edn
  [^BatchCreateBitbucketServerConnectedRepositoriesRequest arg]
  (when arg
    (let [res (cond->
                {:requests
                   (mapv CreateBitbucketServerConnectedRepositoryRequest/to-edn
                     (.getRequestsList arg))}
                (some->> (.getParent arg)
                         (not= ""))
                  (assoc :parent (.getParent arg)))]
      (global/strict!
        :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesRequest
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "RPC request object accepted by\nBatchCreateBitbucketServerConnectedRepositories RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesRequest`",
    :gcp/category :protobuf-message,
    :gcp/key
      :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesRequest}
   [:parent
    {:optional true,
     :doc
       "The name of the `BitbucketServerConfig` that added connected repository.\nFormat:\n`projects/{project}/locations/{location}/bitbucketServerConfigs/{config}`\n\n`string parent = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:requests
    {:doc
       "Required. Requests to connect Bitbucket Server repositories.\n\n`repeated .google.devtools.cloudbuild.v1.CreateBitbucketServerConnectedRepositoryRequest requests = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.cloudbuild.v1/CreateBitbucketServerConnectedRepositoryRequest]]])

(global/include-registry!
  "gcp.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesRequest"
  {:gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesRequest
     schema})