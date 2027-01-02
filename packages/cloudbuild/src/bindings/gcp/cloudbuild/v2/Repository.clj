;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.Repository
  {:doc
     "A repository associated to a parent connection.\n\nProtobuf type `google.devtools.cloudbuild.v2.Repository`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.Repository"
   :gcp.dev/certification
     {:base-seed 1798854186684
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854186684 :standard 1798854186685 :stress 1798854186686}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:06.694587314Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 Repository Repository$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^Repository from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/Repository arg :from-edn)
  (let [builder (Repository/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :remoteUri))
      (.setRemoteUri builder (get arg :remoteUri)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (when (some? (get arg :webhookId))
      (.setWebhookId builder (get arg :webhookId)))
    (.build builder)))

(defn to-edn
  [^Repository arg]
  (when arg
    (let [res (cond-> {:remoteUri (.getRemoteUri arg)}
                (seq (.getAnnotationsMap arg)) (assoc :annotations
                                                 (global/keywordize-keys
                                                   (.getAnnotationsMap arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg)))
                (some->> (.getWebhookId arg)
                         (not= ""))
                  (assoc :webhookId (.getWebhookId arg)))]
      (global/strict! :gcp.cloudbuild.v2/Repository res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A repository associated to a parent connection.\n\nProtobuf type `google.devtools.cloudbuild.v2.Repository`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/Repository}
   [:annotations
    {:optional true,
     :doc
       "Allows clients to store small amounts of arbitrary data.\n\n`map<string, string> annotations = 6;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Server assigned timestamp for when the connection was created.\n\n`.google.protobuf.Timestamp create_time = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:etag
    {:optional true,
     :doc
       "This checksum is computed by the server based on the value of other\nfields, and may be sent on update and delete requests to ensure the\nclient has an up-to-date value before proceeding.\n\n`string etag = 7;`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "Immutable. Resource name of the repository, in the format\n`projects/*/locations/*/connections/*/repositories/*`.\n\n`string name = 1 [(.google.api.field_behavior) = IMMUTABLE];`"}
    [:string {:min 1, :gen/max 1}]]
   [:remoteUri
    {:doc
       "Required. Git Clone HTTPS URI.\n\n`string remote_uri = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Server assigned timestamp for when the connection was updated.\n\n`.google.protobuf.Timestamp update_time = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:webhookId
    {:optional true,
     :read-only true,
     :doc
       "Output only. External ID of the webhook created for the repository.\n\n`string webhook_id = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.Repository"
                          {:gcp.cloudbuild.v2/Repository schema})