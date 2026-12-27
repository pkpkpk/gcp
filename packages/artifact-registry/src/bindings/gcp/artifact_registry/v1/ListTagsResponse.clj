;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListTagsResponse
  {:doc
     "<pre>\nThe response from listing tags.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListTagsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListTagsResponse"
   :gcp.dev/certification
     {:base-seed 1798404245889
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404245889 :standard 1798404245890 :stress 1798404245891}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:44:07.252078030Z"}}
  (:require [gcp.artifact-registry.v1.Tag :as Tag]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListTagsResponse
            ListTagsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListTagsResponse from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListTagsResponse arg :from-edn)
  (let [builder (ListTagsResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :tags))
      (.addAllTags builder (mapv Tag/from-edn (get arg :tags))))
    (.build builder)))

(defn to-edn
  [^ListTagsResponse arg]
  {:post
     [(global/strict! :gcp.artifact-registry.v1/ListTagsResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getNextPageToken arg)
               (not= ""))
        (assoc :nextPageToken (.getNextPageToken arg))
      (seq (.getTagsList arg)) (assoc :tags
                                 (mapv Tag/to-edn (.getTagsList arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe response from listing tags.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListTagsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListTagsResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe token to retrieve the next page of tags, or empty if there are no\nmore tags to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nThe token to retrieve the next page of tags, or empty if there are no\nmore tags to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:tags
    {:optional true,
     :getter-doc
       "<pre>\nThe tags returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.Tag tags = 1;</code>",
     :setter-doc
       "<pre>\nThe tags returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.Tag tags = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Tag]]])

(global/include-registry! "gcp.artifact-registry.v1.ListTagsResponse"
                          {:gcp.artifact-registry.v1/ListTagsResponse schema})