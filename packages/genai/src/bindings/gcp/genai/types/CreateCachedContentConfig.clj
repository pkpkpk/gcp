;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CreateCachedContentConfig
  {:doc "Optional configuration for cached content creation."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CreateCachedContentConfig"
   :gcp.dev/certification
     {:base-seed 1797599791127
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599791127 :standard 1797599791128 :stress 1797599791129}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:16:33.263406619Z"}}
  (:require [gcp.genai.types.Content :as Content]
            [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.genai.types.Tool :as Tool]
            [gcp.genai.types.ToolConfig :as ToolConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types CreateCachedContentConfig
            CreateCachedContentConfig$Builder]))

(declare from-edn to-edn)

(defn ^CreateCachedContentConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/CreateCachedContentConfig arg :from-edn)
  (let [builder (CreateCachedContentConfig/builder)]
    (when (seq (get arg :contents))
      (.contents builder (mapv Content/from-edn (get arg :contents))))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :expireTime))
      (.expireTime builder
                   (if (instance? java.time.Instant (get arg :expireTime))
                     (get arg :expireTime)
                     (.toInstant (get arg :expireTime)))))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :kmsKeyName))
      (.kmsKeyName builder (get arg :kmsKeyName)))
    (when (some? (get arg :systemInstruction))
      (.systemInstruction builder
                          (Content/from-edn (get arg :systemInstruction))))
    (when (some? (get arg :toolConfig))
      (.toolConfig builder (ToolConfig/from-edn (get arg :toolConfig))))
    (when (seq (get arg :tools))
      (.tools builder (mapv Tool/from-edn (get arg :tools))))
    (when (some? (get arg :ttl)) (.ttl builder (get arg :ttl)))
    (.build builder)))

(defn to-edn
  [^CreateCachedContentConfig arg]
  {:post
     [(global/strict! :gcp.genai.types/CreateCachedContentConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.contents arg)) (assoc :contents
                                     (when (.isPresent (.contents arg))
                                       (mapv Content/to-edn
                                         (.get (.contents arg)))))
      (.isPresent (.displayName arg)) (assoc :displayName
                                        (when (.isPresent (.displayName arg))
                                          (.get (.displayName arg))))
      (.isPresent (.expireTime arg)) (assoc :expireTime
                                       (when (.isPresent (.expireTime arg))
                                         (.get (.expireTime arg))))
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg)))))
      (.isPresent (.kmsKeyName arg)) (assoc :kmsKeyName
                                       (when (.isPresent (.kmsKeyName arg))
                                         (.get (.kmsKeyName arg))))
      (.isPresent (.systemInstruction arg))
        (assoc :systemInstruction
          (when (.isPresent (.systemInstruction arg))
            (Content/to-edn (.get (.systemInstruction arg)))))
      (.isPresent (.toolConfig arg)) (assoc :toolConfig
                                       (when (.isPresent (.toolConfig arg))
                                         (ToolConfig/to-edn (.get (.toolConfig
                                                                    arg)))))
      (.isPresent (.tools arg)) (assoc :tools
                                  (when (.isPresent (.tools arg))
                                    (mapv Tool/to-edn (.get (.tools arg)))))
      (.isPresent (.ttl arg))
        (assoc :ttl (when (.isPresent (.ttl arg)) (.get (.ttl arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Optional configuration for cached content creation.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CreateCachedContentConfig}
   [:contents
    {:optional true,
     :getter-doc "The content to cache.",
     :setter-doc "Setter for contents.\n\n<p>contents: The content to cache."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Content]]
   [:displayName
    {:optional true,
     :getter-doc
       "The user-generated meaningful display name of the cached content.",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: The user-generated meaningful display name of the cached content."}
    [:string {:min 1, :gen/max 1}]]
   [:expireTime
    {:optional true,
     :getter-doc
       "Timestamp of when this resource is considered expired. Uses RFC 3339 format, Example:\n2014-10-02T15:01:23Z.",
     :setter-doc
       "Setter for expireTime.\n\n<p>expireTime: Timestamp of when this resource is considered expired. Uses RFC 3339 format,\nExample: 2014-10-02T15:01:23Z."}
    :inst]
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:kmsKeyName
    {:optional true,
     :getter-doc
       "The Cloud KMS resource identifier of the customer managed encryption key used to protect a\nresource. The key needs to be in the same region as where the compute resource is created. See\nhttps://cloud.google.com/vertex-ai/docs/general/cmek for more details. If this is set, then all\ncreated CachedContent objects will be encrypted with the provided encryption key. Allowed\nformats: projects/{project}/locations/{location}/keyRings/{key_ring}/cryptoKeys/{crypto_key}",
     :setter-doc
       "Setter for kmsKeyName.\n\n<p>kmsKeyName: The Cloud KMS resource identifier of the customer managed encryption key used\nto protect a resource. The key needs to be in the same region as where the compute resource\nis created. See https://cloud.google.com/vertex-ai/docs/general/cmek for more details. If\nthis is set, then all created CachedContent objects will be encrypted with the provided\nencryption key. Allowed formats:\nprojects/{project}/locations/{location}/keyRings/{key_ring}/cryptoKeys/{crypto_key}"}
    [:string {:min 1, :gen/max 1}]]
   [:systemInstruction
    {:optional true,
     :getter-doc "Developer set system instruction.",
     :setter-doc
       "Setter for systemInstruction.\n\n<p>systemInstruction: Developer set system instruction."}
    :gcp.genai.types/Content]
   [:toolConfig
    {:optional true,
     :getter-doc
       "Configuration for the tools to use. This config is shared for all tools.",
     :setter-doc
       "Setter for toolConfig.\n\n<p>toolConfig: Configuration for the tools to use. This config is shared for all tools."}
    :gcp.genai.types/ToolConfig]
   [:tools
    {:optional true,
     :getter-doc
       "A list of `Tools` the model may use to generate the next response.",
     :setter-doc
       "Setter for tools.\n\n<p>tools: A list of `Tools` the model may use to generate the next response."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Tool]]
   [:ttl
    {:optional true,
     :getter-doc
       "The TTL for this resource. The expiration time is computed: now + TTL. It is a duration string,\nwith up to nine fractional digits, terminated by 's'. Example: \"3.5s\".",
     :setter-doc
       "Setter for ttl.\n\n<p>ttl: The TTL for this resource. The expiration time is computed: now + TTL. It is a\nduration string, with up to nine fractional digits, terminated by 's'. Example: \"3.5s\"."}
    :Duration]])

(global/include-registry! "gcp.genai.types.CreateCachedContentConfig"
                          {:gcp.genai.types/CreateCachedContentConfig schema})