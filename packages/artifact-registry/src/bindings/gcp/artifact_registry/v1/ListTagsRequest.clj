;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListTagsRequest
  {:doc
     "The request to list tags.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListTagsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListTagsRequest"
   :gcp.dev/certification
     {:base-seed 1798842796697
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842796697 :standard 1798842796698 :stress 1798842796699}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:16.703754077Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListTagsRequest
            ListTagsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListTagsRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListTagsRequest arg :from-edn)
  (let [builder (ListTagsRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListTagsRequest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getFilter arg)
                         (not= ""))
                  (assoc :filter (.getFilter arg))
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg))
                (some->> (.getParent arg)
                         (not= ""))
                  (assoc :parent (.getParent arg)))]
      (global/strict! :gcp.artifact-registry.v1/ListTagsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The request to list tags.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListTagsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListTagsRequest}
   [:filter
    {:optional true,
     :doc
       "An expression for filtering the results of the request. Filter rules are\ncase insensitive. The fields eligible for filtering are:\n\n* `name`\n* `version`\n\nExamples of using a filter:\n\nTo filter the results of your request to tags with the name `my-tag` in\npackage `my-package` in repository `my-repo` in project \"`y-project` in\nthe us-central region, append the following filter expression to your\nrequest:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/tags/my-tag\"`\n\nYou can also use wildcards to match any number of characters before or\nafter the value:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/tags/my*\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/tags/*tag\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/tags/*tag*\"`\n\nTo filter the results of your request to tags applied to the version\n`1.0` in package `my-package`, append the following filter expression to\nyour request:\n\n* `version=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/versions/1.0\"`\n\n`string filter = 4;`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc
       "The maximum number of tags to return. Maximum page size is 1,000.\n\n`int32 page_size = 2;`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "The next_page_token value returned from a previous list request, if any.\n\n`string page_token = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:optional true,
     :doc
       "The name of the parent package whose tags will be listed.\nFor example:\n`projects/p1/locations/us-central1/repositories/repo1/packages/pkg1`.\n\n`string parent = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListTagsRequest"
                          {:gcp.artifact-registry.v1/ListTagsRequest schema})