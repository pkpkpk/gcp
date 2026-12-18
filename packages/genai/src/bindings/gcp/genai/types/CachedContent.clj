;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CachedContent
  {:doc
     "A resource used in LLM queries for users to explicitly specify what to cache."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CachedContent"
   :gcp.dev/certification
     {:base-seed 1797600287072
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600287072 :standard 1797600287073 :stress 1797600287074}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:24:48.019652441Z"}}
  (:require [gcp.genai.types.CachedContentUsageMetadata :as
             CachedContentUsageMetadata]
            [gcp.global :as global])
  (:import [com.google.genai.types CachedContent CachedContent$Builder]))

(declare from-edn to-edn)

(defn ^CachedContent from-edn
  [arg]
  (global/strict! :gcp.genai.types/CachedContent arg :from-edn)
  (let [builder (CachedContent/builder)]
    (when (some? (get arg :createTime))
      (.createTime builder
                   (if (instance? java.time.Instant (get arg :createTime))
                     (get arg :createTime)
                     (.toInstant (get arg :createTime)))))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :expireTime))
      (.expireTime builder
                   (if (instance? java.time.Instant (get arg :expireTime))
                     (get arg :expireTime)
                     (.toInstant (get arg :expireTime)))))
    (when (some? (get arg :model)) (.model builder (get arg :model)))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :updateTime))
      (.updateTime builder
                   (if (instance? java.time.Instant (get arg :updateTime))
                     (get arg :updateTime)
                     (.toInstant (get arg :updateTime)))))
    (when (some? (get arg :usageMetadata))
      (.usageMetadata builder
                      (CachedContentUsageMetadata/from-edn
                        (get arg :usageMetadata))))
    (.build builder)))

(defn to-edn
  [^CachedContent arg]
  {:post [(global/strict! :gcp.genai.types/CachedContent % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.createTime arg)) (assoc :createTime
                                       (when (.isPresent (.createTime arg))
                                         (.get (.createTime arg))))
      (.isPresent (.displayName arg)) (assoc :displayName
                                        (when (.isPresent (.displayName arg))
                                          (.get (.displayName arg))))
      (.isPresent (.expireTime arg)) (assoc :expireTime
                                       (when (.isPresent (.expireTime arg))
                                         (.get (.expireTime arg))))
      (.isPresent (.model arg))
        (assoc :model (when (.isPresent (.model arg)) (.get (.model arg))))
      (.isPresent (.name arg))
        (assoc :name (when (.isPresent (.name arg)) (.get (.name arg))))
      (.isPresent (.updateTime arg)) (assoc :updateTime
                                       (when (.isPresent (.updateTime arg))
                                         (.get (.updateTime arg))))
      (.isPresent (.usageMetadata arg))
        (assoc :usageMetadata
          (when (.isPresent (.usageMetadata arg))
            (CachedContentUsageMetadata/to-edn (.get (.usageMetadata arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "A resource used in LLM queries for users to explicitly specify what to cache.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CachedContent}
   [:createTime
    {:optional true,
     :getter-doc "Creation time of the cache entry.",
     :setter-doc
       "Setter for createTime.\n\n<p>createTime: Creation time of the cache entry."}
    :inst]
   [:displayName
    {:optional true,
     :getter-doc
       "The user-generated meaningful display name of the cached content.",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: The user-generated meaningful display name of the cached content."}
    [:string {:min 1, :gen/max 1}]]
   [:expireTime
    {:optional true,
     :getter-doc "Expiration time of the cached content.",
     :setter-doc
       "Setter for expireTime.\n\n<p>expireTime: Expiration time of the cached content."}
    :inst]
   [:model
    {:optional true,
     :getter-doc "The name of the publisher model to use for cached content.",
     :setter-doc
       "Setter for model.\n\n<p>model: The name of the publisher model to use for cached content."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc "The server-generated resource name of the cached content.",
     :setter-doc
       "Setter for name.\n\n<p>name: The server-generated resource name of the cached content."}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :getter-doc "When the cache entry was last updated in UTC time.",
     :setter-doc
       "Setter for updateTime.\n\n<p>updateTime: When the cache entry was last updated in UTC time."}
    :inst]
   [:usageMetadata
    {:optional true,
     :getter-doc "Metadata on the usage of the cached content.",
     :setter-doc
       "Setter for usageMetadata.\n\n<p>usageMetadata: Metadata on the usage of the cached content."}
    :gcp.genai.types/CachedContentUsageMetadata]])

(global/include-registry! "gcp.genai.types.CachedContent"
                          {:gcp.genai.types/CachedContent schema})