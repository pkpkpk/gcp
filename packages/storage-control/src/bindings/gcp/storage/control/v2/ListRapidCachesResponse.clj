;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListRapidCachesResponse
  {:doc
     "<pre>\nResponse message for ListRapidCaches.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListRapidCachesResponse}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.ListRapidCachesResponse"
   :gcp.dev/certification
     {:base-seed 1798410630988
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798410630988 :standard 1798410630989 :stress 1798410630990}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:30:34.478493622Z"}}
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.RapidCache :as RapidCache])
  (:import [com.google.storage.control.v2 ListRapidCachesResponse
            ListRapidCachesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListRapidCachesResponse from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/ListRapidCachesResponse arg :from-edn)
  (let [builder (ListRapidCachesResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :rapidCaches))
      (.addAllRapidCaches builder
                          (mapv RapidCache/from-edn (get arg :rapidCaches))))
    (.build builder)))

(defn to-edn
  [^ListRapidCachesResponse arg]
  {:post [(global/strict! :gcp.storage.control.v2/ListRapidCachesResponse
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getNextPageToken arg)
               (not= ""))
        (assoc :nextPageToken (.getNextPageToken arg))
      (seq (.getRapidCachesList arg)) (assoc :rapidCaches
                                        (mapv RapidCache/to-edn
                                          (.getRapidCachesList arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for ListRapidCaches.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListRapidCachesResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListRapidCachesResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token, which can be sent as `page_token` to retrieve the next page.\nIf this field is omitted, there are no subsequent pages.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nA token, which can be sent as `page_token` to retrieve the next page.\nIf this field is omitted, there are no subsequent pages.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:rapidCaches
    {:optional true,
     :getter-doc
       "<pre>\nThe list of rapid caches.\n</pre>\n\n<code>repeated .google.storage.control.v2.RapidCache rapid_caches = 1;</code>",
     :setter-doc
       "<pre>\nThe list of rapid caches.\n</pre>\n\n<code>repeated .google.storage.control.v2.RapidCache rapid_caches = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.storage.control.v2/RapidCache]]])

(global/include-registry! "gcp.storage.control.v2.ListRapidCachesResponse"
                          {:gcp.storage.control.v2/ListRapidCachesResponse
                             schema})