;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UpdateCachedContentConfig
  {:doc "Optional parameters for caches.update method."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.UpdateCachedContentConfig"
   :gcp.dev/certification
     {:base-seed 1797600167366
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600167366 :standard 1797600167367 :stress 1797600167368}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:22:48.350522727Z"}}
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types UpdateCachedContentConfig
            UpdateCachedContentConfig$Builder]))

(declare from-edn to-edn)

(defn ^UpdateCachedContentConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/UpdateCachedContentConfig arg :from-edn)
  (let [builder (UpdateCachedContentConfig/builder)]
    (when (some? (get arg :expireTime))
      (.expireTime builder
                   (if (instance? java.time.Instant (get arg :expireTime))
                     (get arg :expireTime)
                     (.toInstant (get arg :expireTime)))))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :ttl)) (.ttl builder (get arg :ttl)))
    (.build builder)))

(defn to-edn
  [^UpdateCachedContentConfig arg]
  {:post
     [(global/strict! :gcp.genai.types/UpdateCachedContentConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.expireTime arg)) (assoc :expireTime
                                       (when (.isPresent (.expireTime arg))
                                         (.get (.expireTime arg))))
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg)))))
      (.isPresent (.ttl arg))
        (assoc :ttl (when (.isPresent (.ttl arg)) (.get (.ttl arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters for caches.update method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/UpdateCachedContentConfig}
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
   [:ttl
    {:optional true,
     :getter-doc
       "The TTL for this resource. The expiration time is computed: now + TTL. It is a duration string,\nwith up to nine fractional digits, terminated by 's'. Example: \"3.5s\".",
     :setter-doc
       "Setter for ttl.\n\n<p>ttl: The TTL for this resource. The expiration time is computed: now + TTL. It is a\nduration string, with up to nine fractional digits, terminated by 's'. Example: \"3.5s\"."}
    :Duration]])

(global/include-registry! "gcp.genai.types.UpdateCachedContentConfig"
                          {:gcp.genai.types/UpdateCachedContentConfig schema})