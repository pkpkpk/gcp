;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.AnywhereCache
  {:doc
     "<pre>\nAn Anywhere Cache Instance.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.AnywhereCache}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.AnywhereCache"
   :gcp.dev/certification
     {:base-seed 1798637268736
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637268736 :standard 1798637268737 :stress 1798637268738}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:48.743476821Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf Duration Timestamp]
           [com.google.storage.control.v2 AnywhereCache AnywhereCache$Builder]))

(declare from-edn to-edn)

(defn ^AnywhereCache from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/AnywhereCache arg :from-edn)
  (let [builder (AnywhereCache/newBuilder)]
    (when (some? (get arg :admissionPolicy))
      (.setAdmissionPolicy builder (get arg :admissionPolicy)))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :ingestOnWrite))
      (.setIngestOnWrite builder (get arg :ingestOnWrite)))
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
  [^AnywhereCache arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getAdmissionPolicy arg)
                         (not= ""))
                  (assoc :admissionPolicy (.getAdmissionPolicy arg))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (.hasIngestOnWrite arg) (assoc :ingestOnWrite
                                          (.getIngestOnWrite arg))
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
      (global/strict! :gcp.storage.control.v2/AnywhereCache res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nAn Anywhere Cache Instance.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.AnywhereCache}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/AnywhereCache}
   [:admissionPolicy
    {:optional true,
     :getter-doc
       "<pre>\nCache admission policy. Valid policies includes:\n`admit-on-first-miss` and `admit-on-second-miss`. Defaults to\n`admit-on-first-miss`. Default value is applied if not specified in the\ncreate request.\n</pre>\n\n<code>string admission_policy = 9;</code>\n\n@return The admissionPolicy.",
     :setter-doc
       "<pre>\nCache admission policy. Valid policies includes:\n`admit-on-first-miss` and `admit-on-second-miss`. Defaults to\n`admit-on-first-miss`. Default value is applied if not specified in the\ncreate request.\n</pre>\n\n<code>string admission_policy = 9;</code>\n\n@param value The admissionPolicy to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Time when Anywhere cache instance is allocated.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:ingestOnWrite
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Specifies whether objects are ingested into the cache upon write.\nDefaults to false.\n</pre>\n\n<code>optional bool ingest_on_write = 11 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The ingestOnWrite.",
     :setter-doc
       "<pre>\nOptional. Specifies whether objects are ingested into the cache upon write.\nDefaults to false.\n</pre>\n\n<code>optional bool ingest_on_write = 11 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The ingestOnWrite to set.\n@return This builder for chaining."}
    :boolean]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nImmutable. The resource name of this AnywhereCache.\nFormat:\n`projects/{project}/buckets/{bucket}/anywhereCaches/{anywhere_cache}`\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IMMUTABLE];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nImmutable. The resource name of this AnywhereCache.\nFormat:\n`projects/{project}/buckets/{bucket}/anywhereCaches/{anywhere_cache}`\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IMMUTABLE];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pendingUpdate
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. True if there is an active update operation against this cache\ninstance. Subsequential update requests will be rejected if this field is\ntrue. Output only.\n</pre>\n\n<code>bool pending_update = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The pendingUpdate."}
    :boolean]
   [:state
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Cache state including `running`, `creating`, `disabled` and\n`paused`.\n</pre>\n\n<code>string state = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The state."}
    [:string {:min 1, :gen/max 1}]]
   [:ttl
    {:optional true,
     :getter-doc
       "<pre>\nCache entry TTL (ranges between 1h to 7d). This is a cache-level config\nthat defines how long a cache entry can live. Default ttl value (24hrs)\nis applied if not specified in the create request. TTL must be in whole\nseconds.\n</pre>\n\n<code>.google.protobuf.Duration ttl = 3;</code>\n\n@return The ttl.",
     :setter-doc
       "<pre>\nCache entry TTL (ranges between 1h to 7d). This is a cache-level config\nthat defines how long a cache entry can live. Default ttl value (24hrs)\nis applied if not specified in the create request. TTL must be in whole\nseconds.\n</pre>\n\n<code>.google.protobuf.Duration ttl = 3;</code>"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Time when Anywhere cache instance is last updated, including\ncreation.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:zone
    {:optional true,
     :getter-doc
       "<pre>\nImmutable. The zone in which the cache instance is running. For example,\nus-central1-a.\n</pre>\n\n<code>string zone = 10 [(.google.api.field_behavior) = IMMUTABLE];</code>\n\n@return The zone.",
     :setter-doc
       "<pre>\nImmutable. The zone in which the cache instance is running. For example,\nus-central1-a.\n</pre>\n\n<code>string zone = 10 [(.google.api.field_behavior) = IMMUTABLE];</code>\n\n@param value The zone to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.AnywhereCache"
                          {:gcp.storage.control.v2/AnywhereCache schema})