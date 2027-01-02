;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BitbucketServerRepositoryId
  {:doc
     "BitbucketServerRepositoryId identifies a specific repository hosted on a\nBitbucket Server.\n\nProtobuf type `google.devtools.cloudbuild.v1.BitbucketServerRepositoryId`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.BitbucketServerRepositoryId"
   :gcp.dev/certification
     {:base-seed 1798854182772
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854182772 :standard 1798854182773 :stress 1798854182774}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:02.776281465Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 BitbucketServerRepositoryId
            BitbucketServerRepositoryId$Builder]))

(declare from-edn to-edn)

(defn ^BitbucketServerRepositoryId from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BitbucketServerRepositoryId arg :from-edn)
  (let [builder (BitbucketServerRepositoryId/newBuilder)]
    (when (some? (get arg :projectKey))
      (.setProjectKey builder (get arg :projectKey)))
    (when (some? (get arg :repoSlug))
      (.setRepoSlug builder (get arg :repoSlug)))
    (when (some? (get arg :webhookId))
      (.setWebhookId builder (int (get arg :webhookId))))
    (.build builder)))

(defn to-edn
  [^BitbucketServerRepositoryId arg]
  (when arg
    (let [res (cond-> {:projectKey (.getProjectKey arg),
                       :repoSlug (.getRepoSlug arg)}
                (.getWebhookId arg) (assoc :webhookId (.getWebhookId arg)))]
      (global/strict! :gcp.cloudbuild.v1/BitbucketServerRepositoryId
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "BitbucketServerRepositoryId identifies a specific repository hosted on a\nBitbucket Server.\n\nProtobuf type `google.devtools.cloudbuild.v1.BitbucketServerRepositoryId`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/BitbucketServerRepositoryId}
   [:projectKey
    {:doc
       "Required. Identifier for the project storing the repository.\n\n`string project_key = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:repoSlug
    {:doc
       "Required. Identifier for the repository.\n\n`string repo_slug = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:webhookId
    {:optional true,
     :read-only true,
     :doc
       "Output only. The ID of the webhook that was created for receiving events\nfrom this repo. We only create and manage a single webhook for each repo.\n\n`int32 webhook_id = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i32]])

(global/include-registry! "gcp.cloudbuild.v1.BitbucketServerRepositoryId"
                          {:gcp.cloudbuild.v1/BitbucketServerRepositoryId
                             schema})