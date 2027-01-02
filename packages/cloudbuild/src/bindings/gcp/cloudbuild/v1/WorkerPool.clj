;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.WorkerPool
  {:doc
     "Configuration for a `WorkerPool`.\n\nCloud Build owns and maintains a pool of workers for general use and have no\naccess to a project's private network. By default, builds submitted to\nCloud Build will use a worker from this pool.\n\nIf your build needs access to resources on a private network,\ncreate and use a `WorkerPool` to run your builds. Private `WorkerPool`s give\nyour builds access to any single VPC network that you\nadminister, including any on-prem resources connected to that VPC\nnetwork. For an overview of private pools, see\n[Private pools\noverview](https://cloud.google.com/build/docs/private-pools/private-pools-overview).\n\nProtobuf type `google.devtools.cloudbuild.v1.WorkerPool`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.WorkerPool"
   :gcp.dev/certification
     {:base-seed 1798854189395
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854189395 :standard 1798854189396 :stress 1798854189397}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:09.455551173Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   seq simple-keyword? some->> some? when])
  (:require [gcp.cloudbuild.v1.PrivatePoolV1Config :as PrivatePoolV1Config]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 WorkerPool WorkerPool$Builder
            WorkerPool$ConfigCase WorkerPool$State]
           [com.google.protobuf Timestamp]))

(declare from-edn
         to-edn
         State-from-edn
         State-to-edn
         ConfigCase-from-edn
         ConfigCase-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "State of the `WorkerPool`.\n\nProtobuf enum `google.devtools.cloudbuild.v1.WorkerPool.State`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/WorkerPool.State} "STATE_UNSPECIFIED" "CREATING"
   "RUNNING" "DELETING" "DELETED" "UPDATING"])

(def ConfigCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/WorkerPool.ConfigCase} "PRIVATE_POOL_V1_CONFIG"
   "CONFIG_NOT_SET"])

(defn ^WorkerPool from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/WorkerPool arg :from-edn)
  (let [builder (WorkerPool/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :deleteTime))
      (.setDeleteTime builder
                      (protobuf/Timestamp-from-edn (get arg :deleteTime))))
    (when (some? (get arg :displayName))
      (.setDisplayName builder (get arg :displayName)))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :state))
      (.setState builder (WorkerPool$State/valueOf (get arg :state))))
    (when (some? (get arg :uid)) (.setUid builder (get arg :uid)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (cond (contains? arg :privatePoolV1Config)
            (.setPrivatePoolV1Config builder
                                     (PrivatePoolV1Config/from-edn
                                       (get arg :privatePoolV1Config))))
    (.build builder)))

(defn to-edn
  [^WorkerPool arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (seq (.getAnnotationsMap arg))
                            (assoc :annotations
                              (global/keywordize-keys (.getAnnotationsMap arg)))
                          (.hasCreateTime arg) (assoc :createTime
                                                 (protobuf/Timestamp-to-edn
                                                   (.getCreateTime arg)))
                          (.hasDeleteTime arg) (assoc :deleteTime
                                                 (protobuf/Timestamp-to-edn
                                                   (.getDeleteTime arg)))
                          (some->> (.getDisplayName arg)
                                   (not= ""))
                            (assoc :displayName (.getDisplayName arg))
                          (some->> (.getEtag arg)
                                   (not= ""))
                            (assoc :etag (.getEtag arg))
                          (some->> (.getName arg)
                                   (not= ""))
                            (assoc :name (.getName arg))
                          (.getState arg) (assoc :state (.name (.getState arg)))
                          (some->> (.getUid arg)
                                   (not= ""))
                            (assoc :uid (.getUid arg))
                          (.hasUpdateTime arg) (assoc :updateTime
                                                 (protobuf/Timestamp-to-edn
                                                   (.getUpdateTime arg))))
                    res (case (.name (.getConfigCase arg))
                          "PRIVATE_POOL_V1CONFIG"
                            (assoc res
                              :privatePoolV1Config (PrivatePoolV1Config/to-edn
                                                     (.getPrivatePoolV1Config
                                                       arg)))
                          res)]
                res)]
      (global/strict! :gcp.cloudbuild.v1/WorkerPool res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "Configuration for a `WorkerPool`.\n\nCloud Build owns and maintains a pool of workers for general use and have no\naccess to a project's private network. By default, builds submitted to\nCloud Build will use a worker from this pool.\n\nIf your build needs access to resources on a private network,\ncreate and use a `WorkerPool` to run your builds. Private `WorkerPool`s give\nyour builds access to any single VPC network that you\nadminister, including any on-prem resources connected to that VPC\nnetwork. For an overview of private pools, see\n[Private pools\noverview](https://cloud.google.com/build/docs/private-pools/private-pools-overview).\n\nProtobuf type `google.devtools.cloudbuild.v1.WorkerPool`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v1/WorkerPool}
   [:map {:closed true}
    [:annotations
     {:optional true,
      :doc
        "User specified annotations. See https://google.aip.dev/128#annotations\nfor more details such as format and size limitations.\n\n`map<string, string> annotations = 4;`"}
     [:map-of [:or simple-keyword? [:string {:min 1}]]
      [:string {:min 1, :gen/max 1}]]]
    [:createTime
     {:optional true,
      :read-only true,
      :doc
        "Output only. Time at which the request to create the `WorkerPool` was\nreceived.\n\n`.google.protobuf.Timestamp create_time = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:deleteTime
     {:optional true,
      :read-only true,
      :doc
        "Output only. Time at which the request to delete the `WorkerPool` was\nreceived.\n\n`.google.protobuf.Timestamp delete_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:displayName
     {:optional true,
      :doc
        "A user-specified, human-readable name for the `WorkerPool`. If provided,\nthis value must be 1-63 characters.\n\n`string display_name = 2;`"}
     [:string {:min 1, :gen/max 1}]]
    [:etag
     {:optional true,
      :read-only true,
      :doc
        "Output only. Checksum computed by the server. May be sent on update and\ndelete requests to ensure that the client has an up-to-date value before\nproceeding.\n\n`string etag = 11 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     [:string {:min 1, :gen/max 1}]]
    [:name
     {:optional true,
      :read-only true,
      :doc
        "Output only. The resource name of the `WorkerPool`, with format\n`projects/{project}/locations/{location}/workerPools/{worker_pool}`.\nThe value of `{worker_pool}` is provided by `worker_pool_id` in\n`CreateWorkerPool` request and the value of `{location}` is determined by\nthe endpoint accessed.\n\n`string name = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     [:string {:min 1, :gen/max 1}]]
    [:privatePoolV1Config
     {:optional true,
      :doc
        "Private Pool configuration.\n\n`.google.devtools.cloudbuild.v1.PrivatePoolV1Config private_pool_v1_config = 12;`"}
     :gcp.cloudbuild.v1/PrivatePoolV1Config]
    [:state
     {:optional true,
      :read-only true,
      :doc
        "Output only. `WorkerPool` state.\n\n`.google.devtools.cloudbuild.v1.WorkerPool.State state = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     [:enum {:closed true} "STATE_UNSPECIFIED" "CREATING" "RUNNING" "DELETING"
      "DELETED" "UPDATING"]]
    [:uid
     {:optional true,
      :read-only true,
      :doc
        "Output only. A unique identifier for the `WorkerPool`.\n\n`string uid = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     [:string {:min 1, :gen/max 1}]]
    [:updateTime
     {:optional true,
      :read-only true,
      :doc
        "Output only. Time at which the request to update the `WorkerPool` was\nreceived.\n\n`.google.protobuf.Timestamp update_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     :gcp.foreign.com.google.protobuf/Timestamp]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:privatePoolV1Config}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:privatePoolV1Config})) 1)))]])

(global/include-registry! "gcp.cloudbuild.v1.WorkerPool"
                          {:gcp.cloudbuild.v1/WorkerPool schema,
                           :gcp.cloudbuild.v1/WorkerPool.ConfigCase
                             ConfigCase-schema,
                           :gcp.cloudbuild.v1/WorkerPool.State State-schema})