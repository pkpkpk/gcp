;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesResponse
  {:doc
     "Response of BatchCreateBitbucketServerConnectedRepositories RPC method\nincluding all successfully connected Bitbucket Server repositories.\n\nProtobuf type `google.devtools.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesResponse`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn
     "com.google.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesResponse"
   :gcp.dev/certification
     {:base-seed 1798854182871
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854182871 :standard 1798854182872 :stress 1798854182873}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:02.882974669Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.cloudbuild.v1.BitbucketServerConnectedRepository :as
             BitbucketServerConnectedRepository]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1
            BatchCreateBitbucketServerConnectedRepositoriesResponse
            BatchCreateBitbucketServerConnectedRepositoriesResponse$Builder]))

(declare from-edn to-edn)

(defn ^BatchCreateBitbucketServerConnectedRepositoriesResponse from-edn
  [arg]
  (global/strict!
    :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesResponse
    arg
    :from-edn)
  (let [builder
          (BatchCreateBitbucketServerConnectedRepositoriesResponse/newBuilder)]
    (when (seq (get arg :bitbucketServerConnectedRepositories))
      (.addAllBitbucketServerConnectedRepositories
        builder
        (mapv BitbucketServerConnectedRepository/from-edn
          (get arg :bitbucketServerConnectedRepositories))))
    (.build builder)))

(defn to-edn
  [^BatchCreateBitbucketServerConnectedRepositoriesResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getBitbucketServerConnectedRepositoriesList arg))
                  (assoc :bitbucketServerConnectedRepositories
                    (mapv BitbucketServerConnectedRepository/to-edn
                      (.getBitbucketServerConnectedRepositoriesList arg))))]
      (global/strict!
        :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesResponse
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response of BatchCreateBitbucketServerConnectedRepositories RPC method\nincluding all successfully connected Bitbucket Server repositories.\n\nProtobuf type `google.devtools.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesResponse`",
    :gcp/category :protobuf-message,
    :gcp/key
      :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesResponse}
   [:bitbucketServerConnectedRepositories
    {:optional true,
     :doc
       "The connected Bitbucket Server repositories.\n\n`repeated .google.devtools.cloudbuild.v1.BitbucketServerConnectedRepository bitbucket_server_connected_repositories = 1;`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.cloudbuild.v1/BitbucketServerConnectedRepository]]])

(global/include-registry!
  "gcp.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesResponse"
  {:gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesResponse
     schema})