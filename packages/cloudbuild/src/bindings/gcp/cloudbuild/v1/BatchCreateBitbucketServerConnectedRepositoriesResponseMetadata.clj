;; THIS FILE IS GENERATED; DO NOT EDIT
(ns
  gcp.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata
  {:doc
     "Metadata for `BatchCreateBitbucketServerConnectedRepositories` operation.\n\nProtobuf type `google.devtools.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn
     "com.google.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata"
   :gcp.dev/certification
     {:base-seed 1798854188607
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854188607 :standard 1798854188608 :stress 1798854188609}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:08.612445381Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import
    [com.google.cloudbuild.v1
     BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata
     BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata$Builder]
    [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn
  ^BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata from-edn
  [arg]
  (global/strict!
    :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata
    arg
    :from-edn)
  (let
    [builder
       (BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata/newBuilder)]
    (when (some? (get arg :completeTime))
      (.setCompleteTime builder
                        (protobuf/Timestamp-from-edn (get arg :completeTime))))
    (when (some? (get arg :config)) (.setConfig builder (get arg :config)))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (.build builder)))

(defn
  to-edn
  [^BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.hasCompleteTime arg) (assoc :completeTime
                                         (protobuf/Timestamp-to-edn
                                           (.getCompleteTime arg)))
                (some->> (.getConfig arg)
                         (not= ""))
                  (assoc :config (.getConfig arg))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg))))]
      (global/strict!
        :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Metadata for `BatchCreateBitbucketServerConnectedRepositories` operation.\n\nProtobuf type `google.devtools.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key
      :gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata}
   [:completeTime
    {:optional true,
     :doc
       "Time the operation was completed.\n\n`.google.protobuf.Timestamp complete_time = 3;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:config
    {:optional true,
     :doc
       "The name of the `BitbucketServerConfig` that added connected repositories.\nFormat:\n`projects/{project}/locations/{location}/bitbucketServerConfigs/{config}`\n\n`string config = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:createTime
    {:optional true,
     :doc
       "Time the operation was created.\n\n`.google.protobuf.Timestamp create_time = 2;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry!
  "gcp.cloudbuild.v1.BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata"
  {:gcp.cloudbuild.v1/BatchCreateBitbucketServerConnectedRepositoriesResponseMetadata
     schema})