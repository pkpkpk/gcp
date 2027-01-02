;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BitbucketServerConnectedRepository
  {:doc
     "/ BitbucketServerConnectedRepository represents a connected Bitbucket Server\n/ repository.\n\nProtobuf type `google.devtools.cloudbuild.v1.BitbucketServerConnectedRepository`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.BitbucketServerConnectedRepository"
   :gcp.dev/certification
     {:base-seed 1798854182814
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854182814 :standard 1798854182815 :stress 1798854182816}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:02.829104482Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.cloudbuild.v1.BitbucketServerRepositoryId :as
             BitbucketServerRepositoryId]
            [gcp.foreign.com.google.rpc :as rpc]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 BitbucketServerConnectedRepository
            BitbucketServerConnectedRepository$Builder]
           [com.google.rpc Status]))

(declare from-edn to-edn)

(defn ^BitbucketServerConnectedRepository from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BitbucketServerConnectedRepository
                  arg
                  :from-edn)
  (let [builder (BitbucketServerConnectedRepository/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :repo))
      (.setRepo builder (BitbucketServerRepositoryId/from-edn (get arg :repo))))
    (when (some? (get arg :status))
      (.setStatus builder (rpc/Status-from-edn (get arg :status))))
    (.build builder)))

(defn to-edn
  [^BitbucketServerConnectedRepository arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getParent arg)
                         (not= ""))
                  (assoc :parent (.getParent arg))
                (.hasRepo arg) (assoc :repo
                                 (BitbucketServerRepositoryId/to-edn (.getRepo
                                                                       arg)))
                (.hasStatus arg) (assoc :status
                                   (rpc/Status-to-edn (.getStatus arg))))]
      (global/strict! :gcp.cloudbuild.v1/BitbucketServerConnectedRepository
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "/ BitbucketServerConnectedRepository represents a connected Bitbucket Server\n/ repository.\n\nProtobuf type `google.devtools.cloudbuild.v1.BitbucketServerConnectedRepository`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/BitbucketServerConnectedRepository}
   [:parent
    {:optional true,
     :doc
       "The name of the `BitbucketServerConfig` that added connected repository.\nFormat:\n`projects/{project}/locations/{location}/bitbucketServerConfigs/{config}`\n\n`string parent = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:repo
    {:optional true,
     :doc
       "The Bitbucket Server repositories to connect.\n\n`.google.devtools.cloudbuild.v1.BitbucketServerRepositoryId repo = 2;`"}
    :gcp.cloudbuild.v1/BitbucketServerRepositoryId]
   [:status
    {:optional true,
     :read-only true,
     :doc
       "Output only. The status of the repo connection request.\n\n`.google.rpc.Status status = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.rpc/Status]])

(global/include-registry! "gcp.cloudbuild.v1.BitbucketServerConnectedRepository"
                          {:gcp.cloudbuild.v1/BitbucketServerConnectedRepository
                             schema})