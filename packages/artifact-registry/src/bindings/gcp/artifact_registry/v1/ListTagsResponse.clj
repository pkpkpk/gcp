;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListTagsResponse
  {:doc
     "The response from listing tags.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListTagsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListTagsResponse"
   :gcp.dev/certification
     {:base-seed 1798842799801
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842799801 :standard 1798842799802 :stress 1798842799803}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:19.808586138Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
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
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getTagsList arg))
                  (assoc :tags (mapv Tag/to-edn (.getTagsList arg))))]
      (global/strict! :gcp.artifact-registry.v1/ListTagsResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The response from listing tags.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListTagsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListTagsResponse}
   [:nextPageToken
    {:optional true,
     :doc
       "The token to retrieve the next page of tags, or empty if there are no\nmore tags to return.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:tags
    {:optional true,
     :doc
       "The tags returned.\n\n`repeated .google.devtools.artifactregistry.v1.Tag tags = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Tag]]])

(global/include-registry! "gcp.artifact-registry.v1.ListTagsResponse"
                          {:gcp.artifact-registry.v1/ListTagsResponse schema})