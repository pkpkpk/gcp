;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BitbucketServerRepository
  {:doc
     "BitbucketServerRepository represents a repository hosted on a Bitbucket\nServer.\n\nProtobuf type `google.devtools.cloudbuild.v1.BitbucketServerRepository`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.BitbucketServerRepository"
   :gcp.dev/certification
     {:base-seed 1798854192262
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854192262 :standard 1798854192263 :stress 1798854192264}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:12.269958999Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.cloudbuild.v1.BitbucketServerRepositoryId :as
             BitbucketServerRepositoryId]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 BitbucketServerRepository
            BitbucketServerRepository$Builder]))

(declare from-edn to-edn)

(defn ^BitbucketServerRepository from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BitbucketServerRepository arg :from-edn)
  (let [builder (BitbucketServerRepository/newBuilder)]
    (when (some? (get arg :browseUri))
      (.setBrowseUri builder (get arg :browseUri)))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :displayName))
      (.setDisplayName builder (get arg :displayName)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :repoId))
      (.setRepoId builder
                  (BitbucketServerRepositoryId/from-edn (get arg :repoId))))
    (.build builder)))

(defn to-edn
  [^BitbucketServerRepository arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getBrowseUri arg)
                         (not= ""))
                  (assoc :browseUri (.getBrowseUri arg))
                (some->> (.getDescription arg)
                         (not= ""))
                  (assoc :description (.getDescription arg))
                (some->> (.getDisplayName arg)
                         (not= ""))
                  (assoc :displayName (.getDisplayName arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasRepoId arg) (assoc :repoId
                                   (BitbucketServerRepositoryId/to-edn
                                     (.getRepoId arg))))]
      (global/strict! :gcp.cloudbuild.v1/BitbucketServerRepository res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "BitbucketServerRepository represents a repository hosted on a Bitbucket\nServer.\n\nProtobuf type `google.devtools.cloudbuild.v1.BitbucketServerRepository`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/BitbucketServerRepository}
   [:browseUri
    {:optional true,
     :doc
       "Link to the browse repo page on the Bitbucket Server instance.\n\n`string browse_uri = 4;`"}
    [:string {:min 1, :gen/max 1}]]
   [:description
    {:optional true,
     :doc "Description of the repository.\n\n`string description = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:displayName
    {:optional true,
     :doc "Display name of the repository.\n\n`string display_name = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc "The resource name of the repository.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:repoId
    {:optional true,
     :doc
       "Identifier for a repository hosted on a Bitbucket Server.\n\n`.google.devtools.cloudbuild.v1.BitbucketServerRepositoryId repo_id = 7;`"}
    :gcp.cloudbuild.v1/BitbucketServerRepositoryId]])

(global/include-registry! "gcp.cloudbuild.v1.BitbucketServerRepository"
                          {:gcp.cloudbuild.v1/BitbucketServerRepository schema})