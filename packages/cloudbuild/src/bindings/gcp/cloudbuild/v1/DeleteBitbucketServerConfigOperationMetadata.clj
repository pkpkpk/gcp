;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.DeleteBitbucketServerConfigOperationMetadata
  {:doc
     "Metadata for `DeleteBitbucketServerConfig` operation.\n\nProtobuf type `google.devtools.cloudbuild.v1.DeleteBitbucketServerConfigOperationMetadata`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.DeleteBitbucketServerConfigOperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798854192798
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854192798 :standard 1798854192799 :stress 1798854192800}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:12.805403316Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1
            DeleteBitbucketServerConfigOperationMetadata
            DeleteBitbucketServerConfigOperationMetadata$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^DeleteBitbucketServerConfigOperationMetadata from-edn
  [arg]
  (global/strict!
    :gcp.cloudbuild.v1/DeleteBitbucketServerConfigOperationMetadata
    arg
    :from-edn)
  (let [builder (DeleteBitbucketServerConfigOperationMetadata/newBuilder)]
    (when (some? (get arg :bitbucketServerConfig))
      (.setBitbucketServerConfig builder (get arg :bitbucketServerConfig)))
    (when (some? (get arg :completeTime))
      (.setCompleteTime builder
                        (protobuf/Timestamp-from-edn (get arg :completeTime))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (.build builder)))

(defn to-edn
  [^DeleteBitbucketServerConfigOperationMetadata arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getBitbucketServerConfig arg)
                         (not= ""))
                  (assoc :bitbucketServerConfig (.getBitbucketServerConfig arg))
                (.hasCompleteTime arg) (assoc :completeTime
                                         (protobuf/Timestamp-to-edn
                                           (.getCompleteTime arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg))))]
      (global/strict!
        :gcp.cloudbuild.v1/DeleteBitbucketServerConfigOperationMetadata
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Metadata for `DeleteBitbucketServerConfig` operation.\n\nProtobuf type `google.devtools.cloudbuild.v1.DeleteBitbucketServerConfigOperationMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/DeleteBitbucketServerConfigOperationMetadata}
   [:bitbucketServerConfig
    {:optional true,
     :doc
       "The resource name of the BitbucketServerConfig to be deleted.\nFormat:\n`projects/{project}/locations/{location}/bitbucketServerConfigs/{id}`.\n\n`string bitbucket_server_config = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:completeTime
    {:optional true,
     :doc
       "Time the operation was completed.\n\n`.google.protobuf.Timestamp complete_time = 3;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:createTime
    {:optional true,
     :doc
       "Time the operation was created.\n\n`.google.protobuf.Timestamp create_time = 2;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry!
  "gcp.cloudbuild.v1.DeleteBitbucketServerConfigOperationMetadata"
  {:gcp.cloudbuild.v1/DeleteBitbucketServerConfigOperationMetadata schema})