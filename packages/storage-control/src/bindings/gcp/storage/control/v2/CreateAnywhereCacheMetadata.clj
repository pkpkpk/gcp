;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.CreateAnywhereCacheMetadata
  {:doc
     "Message returned in the metadata field of the Operation resource for\nCreateAnywhereCache operations.\n\nProtobuf type `google.storage.control.v2.CreateAnywhereCacheMetadata`"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.CreateAnywhereCacheMetadata"
   :gcp.dev/certification
     {:base-seed 1798842900299
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842900299 :standard 1798842900300 :stress 1798842900301}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:00.308682007Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.storage.control.v2.CommonLongRunningOperationMetadata :as
             CommonLongRunningOperationMetadata])
  (:import [com.google.protobuf Duration]
           [com.google.storage.control.v2 CreateAnywhereCacheMetadata
            CreateAnywhereCacheMetadata$Builder]))

(declare from-edn to-edn)

(defn ^CreateAnywhereCacheMetadata from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/CreateAnywhereCacheMetadata
                  arg
                  :from-edn)
  (let [builder (CreateAnywhereCacheMetadata/newBuilder)]
    (when (some? (get arg :admissionPolicy))
      (.setAdmissionPolicy builder (get arg :admissionPolicy)))
    (when (some? (get arg :anywhereCacheId))
      (.setAnywhereCacheId builder (get arg :anywhereCacheId)))
    (when (some? (get arg :commonMetadata))
      (.setCommonMetadata builder
                          (CommonLongRunningOperationMetadata/from-edn
                            (get arg :commonMetadata))))
    (when (some? (get arg :ingestOnWrite))
      (.setIngestOnWrite builder (get arg :ingestOnWrite)))
    (when (some? (get arg :ttl))
      (.setTtl builder (protobuf/Duration-from-edn (get arg :ttl))))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^CreateAnywhereCacheMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.hasAdmissionPolicy arg) (assoc :admissionPolicy
                                            (.getAdmissionPolicy arg))
                (.hasAnywhereCacheId arg) (assoc :anywhereCacheId
                                            (.getAnywhereCacheId arg))
                (.hasCommonMetadata arg)
                  (assoc :commonMetadata
                    (CommonLongRunningOperationMetadata/to-edn
                      (.getCommonMetadata arg)))
                (.hasIngestOnWrite arg) (assoc :ingestOnWrite
                                          (.getIngestOnWrite arg))
                (.hasTtl arg) (assoc :ttl
                                (protobuf/Duration-to-edn (.getTtl arg)))
                (.hasZone arg) (assoc :zone (.getZone arg)))]
      (global/strict! :gcp.storage.control.v2/CreateAnywhereCacheMetadata
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message returned in the metadata field of the Operation resource for\nCreateAnywhereCache operations.\n\nProtobuf type `google.storage.control.v2.CreateAnywhereCacheMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/CreateAnywhereCacheMetadata}
   [:admissionPolicy
    {:optional true,
     :doc
       "Anywhere Cache entry Admission Policy in kebab-case (e.g.,\n\"admit-on-first-miss\"). Default admission policy (admit-on-first-miss) is\napplied if not specified in the create request.\n\n`optional string admission_policy = 5;`"}
    [:string {:gen/max 1}]]
   [:anywhereCacheId
    {:optional true,
     :doc "Anywhere Cache ID.\n\n`optional string anywhere_cache_id = 2;`"}
    [:string {:gen/max 1}]]
   [:commonMetadata
    {:optional true,
     :doc
       "Generic metadata for the long running operation.\n\n`.google.storage.control.v2.CommonLongRunningOperationMetadata common_metadata = 1;`"}
    :gcp.storage.control.v2/CommonLongRunningOperationMetadata]
   [:ingestOnWrite
    {:optional true,
     :doc
       "Optional. Specifies whether objects are ingested into the cache upon write.\nDefaults to false.\n\n`optional bool ingest_on_write = 7 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:ttl
    {:optional true,
     :doc
       "Anywhere Cache entry's TTL. A cache-level config that is applied to all new\ncache entries on admission. Default ttl value (24hrs) is applied if not\nspecified in the create request.\n\n`optional .google.protobuf.Duration ttl = 3;`"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:zone
    {:optional true,
     :doc
       "The zone in which the cache instance is running. For example,\nus-central1-a.\n\n`optional string zone = 6;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.CreateAnywhereCacheMetadata"
                          {:gcp.storage.control.v2/CreateAnywhereCacheMetadata
                             schema})