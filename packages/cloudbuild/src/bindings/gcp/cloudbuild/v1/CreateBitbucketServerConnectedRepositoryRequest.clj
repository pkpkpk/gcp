;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.CreateBitbucketServerConnectedRepositoryRequest
  {:doc
     "Request to connect a repository from a connected Bitbucket Server host.\n\nProtobuf type `google.devtools.cloudbuild.v1.CreateBitbucketServerConnectedRepositoryRequest`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn
     "com.google.cloudbuild.v1.CreateBitbucketServerConnectedRepositoryRequest"
   :gcp.dev/certification
     {:base-seed 1798854186861
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854186861 :standard 1798854186862 :stress 1798854186863}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:06.875526727Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.cloudbuild.v1.BitbucketServerConnectedRepository :as
             BitbucketServerConnectedRepository]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1
            CreateBitbucketServerConnectedRepositoryRequest
            CreateBitbucketServerConnectedRepositoryRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateBitbucketServerConnectedRepositoryRequest from-edn
  [arg]
  (global/strict!
    :gcp.cloudbuild.v1/CreateBitbucketServerConnectedRepositoryRequest
    arg
    :from-edn)
  (let [builder (CreateBitbucketServerConnectedRepositoryRequest/newBuilder)]
    (when (some? (get arg :bitbucketServerConnectedRepository))
      (.setBitbucketServerConnectedRepository
        builder
        (BitbucketServerConnectedRepository/from-edn
          (get arg :bitbucketServerConnectedRepository))))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^CreateBitbucketServerConnectedRepositoryRequest arg]
  (when arg
    (let [res (cond-> {:bitbucketServerConnectedRepository
                         (BitbucketServerConnectedRepository/to-edn
                           (.getBitbucketServerConnectedRepository arg)),
                       :parent (.getParent arg)})]
      (global/strict!
        :gcp.cloudbuild.v1/CreateBitbucketServerConnectedRepositoryRequest
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request to connect a repository from a connected Bitbucket Server host.\n\nProtobuf type `google.devtools.cloudbuild.v1.CreateBitbucketServerConnectedRepositoryRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/CreateBitbucketServerConnectedRepositoryRequest}
   [:bitbucketServerConnectedRepository
    {:doc
       "Required. The Bitbucket Server repository to connect.\n\n`.google.devtools.cloudbuild.v1.BitbucketServerConnectedRepository bitbucket_server_connected_repository = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v1/BitbucketServerConnectedRepository]
   [:parent
    {:doc
       "Required. The name of the `BitbucketServerConfig` that added connected\nrepository. Format:\n`projects/{project}/locations/{location}/bitbucketServerConfigs/{config}`\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.cloudbuild.v1.CreateBitbucketServerConnectedRepositoryRequest"
  {:gcp.cloudbuild.v1/CreateBitbucketServerConnectedRepositoryRequest schema})