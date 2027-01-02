;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.RapidCache
  {:doc
     "A Rapid Cache Instance.\n\nProtobuf type `google.storage.control.v2.RapidCache`"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.RapidCache"
   :gcp.dev/certification
     {:base-seed 1798842899291
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842899291 :standard 1798842899292 :stress 1798842899293}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:59.299334547Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf Duration Timestamp]
           [com.google.storage.control.v2 RapidCache RapidCache$Builder]))

(declare from-edn to-edn)

(defn ^RapidCache from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/RapidCache arg :from-edn)
  (let [builder (RapidCache/newBuilder)]
    (when (some? (get arg :admissionPolicy))
      (.setAdmissionPolicy builder (get arg :admissionPolicy)))
    (when (some? (get arg :cacheType))
      (.setCacheType builder (get arg :cacheType)))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :pendingUpdate))
      (.setPendingUpdate builder (get arg :pendingUpdate)))
    (when (some? (get arg :state)) (.setState builder (get arg :state)))
    (when (some? (get arg :ttl))
      (.setTtl builder (protobuf/Duration-from-edn (get arg :ttl))))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^RapidCache arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getAdmissionPolicy arg)
                         (not= ""))
                  (assoc :admissionPolicy (.getAdmissionPolicy arg))
                (some->> (.getCacheType arg)
                         (not= ""))
                  (assoc :cacheType (.getCacheType arg))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.getPendingUpdate arg) (assoc :pendingUpdate
                                          (.getPendingUpdate arg))
                (some->> (.getState arg)
                         (not= ""))
                  (assoc :state (.getState arg))
                (.hasTtl arg) (assoc :ttl
                                (protobuf/Duration-to-edn (.getTtl arg)))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg)))
                (some->> (.getZone arg)
                         (not= ""))
                  (assoc :zone (.getZone arg)))]
      (global/strict! :gcp.storage.control.v2/RapidCache res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A Rapid Cache Instance.\n\nProtobuf type `google.storage.control.v2.RapidCache`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/RapidCache}
   [:admissionPolicy
    {:optional true,
     :doc
       "Cache admission policy. Valid policies includes:\nno_read_admission, admit-on-first-miss and admit-on-second-miss. Defaults\nto admit-on-first-miss for both AC and RCU. Default value is applied if not\nspecified in the create request.\n\n`string admission_policy = 5;`"}
    [:string {:min 1, :gen/max 1}]]
   [:cacheType
    {:optional true,
     :doc
       "Immutable. The type of Rapid Cache this represents. Valid values include:\n'rapid-cache' and 'rapid-cache-ultra'.\n\n`string cache_type = 3 [(.google.api.field_behavior) = IMMUTABLE];`"}
    [:string {:min 1, :gen/max 1}]]
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Time when Rapid cache instance is allocated.\n\n`.google.protobuf.Timestamp create_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:name
    {:optional true,
     :doc
       "Immutable. The resource name of this RapidCache.\nFormat:\nprojects/{project}/buckets/{bucket}/rapidCaches/{rapid_cache}\n\n`string name = 1 [(.google.api.field_behavior) = IMMUTABLE];`"}
    [:string {:min 1, :gen/max 1}]]
   [:pendingUpdate
    {:optional true,
     :read-only true,
     :doc
       "Output only. True if there is an active update operation against this cache\ninstance. Subsequential update requests will be rejected if this field is\ntrue. Output only.\n\n`bool pending_update = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :boolean]
   [:state
    {:optional true,
     :read-only true,
     :doc
       "Output only. Cache state including running, creating, and disabled.\n\n`string state = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:ttl
    {:optional true,
     :doc
       "Cache entry TTL (ranges between 1h to 7d). This is a cache-level config\nthat defines how long a cache entry can live. Default ttl value (24hrs)\nis applied if not specified in the create request. TTL must be in whole\nseconds.\n\n`.google.protobuf.Duration ttl = 4;`"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Time when Rapid cache instance is last updated, including\ncreation.\n\n`.google.protobuf.Timestamp update_time = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:zone
    {:optional true,
     :doc
       "Immutable. The zone in which the cache instance is running. For example,\nus-central1-a.\n\n`string zone = 2 [(.google.api.field_behavior) = IMMUTABLE];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.RapidCache"
                          {:gcp.storage.control.v2/RapidCache schema})