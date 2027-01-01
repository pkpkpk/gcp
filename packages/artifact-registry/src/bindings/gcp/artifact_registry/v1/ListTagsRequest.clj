;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListTagsRequest
  {:doc
     "<pre>\nThe request to list tags.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListTagsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListTagsRequest"
   :gcp.dev/certification
     {:base-seed 1798637248979
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637248979 :standard 1798637248980 :stress 1798637248981}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:28.983640177Z"}}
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
      "<pre>\nThe request to list tags.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListTagsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListTagsRequest}
   [:filter
    {:optional true,
     :getter-doc
       "<pre>\nAn expression for filtering the results of the request. Filter rules are\ncase insensitive. The fields eligible for filtering are:\n\n* `name`\n* `version`\n\nExamples of using a filter:\n\nTo filter the results of your request to tags with the name `my-tag` in\npackage `my-package` in repository `my-repo` in project \"`y-project` in\nthe us-central region, append the following filter expression to your\nrequest:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/tags/my-tag\"`\n\nYou can also use wildcards to match any number of characters before or\nafter the value:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/tags/my*\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/tags/&#42;tag\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/tags/&#42;tag*\"`\n\nTo filter the results of your request to tags applied to the version\n`1.0` in package `my-package`, append the following filter expression to\nyour request:\n\n* `version=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/versions/1.0\"`\n</pre>\n\n<code>string filter = 4;</code>\n\n@return The filter.",
     :setter-doc
       "<pre>\nAn expression for filtering the results of the request. Filter rules are\ncase insensitive. The fields eligible for filtering are:\n\n* `name`\n* `version`\n\nExamples of using a filter:\n\nTo filter the results of your request to tags with the name `my-tag` in\npackage `my-package` in repository `my-repo` in project \"`y-project` in\nthe us-central region, append the following filter expression to your\nrequest:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/tags/my-tag\"`\n\nYou can also use wildcards to match any number of characters before or\nafter the value:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/tags/my*\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/tags/&#42;tag\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/tags/&#42;tag*\"`\n\nTo filter the results of your request to tags applied to the version\n`1.0` in package `my-package`, append the following filter expression to\nyour request:\n\n* `version=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/versions/1.0\"`\n</pre>\n\n<code>string filter = 4;</code>\n\n@param value The filter to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nThe maximum number of tags to return. Maximum page size is 1,000.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nThe maximum number of tags to return. Maximum page size is 1,000.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe next_page_token value returned from a previous list request, if any.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nThe next_page_token value returned from a previous list request, if any.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the parent package whose tags will be listed.\nFor example:\n`projects/p1/locations/us-central1/repositories/repo1/packages/pkg1`.\n</pre>\n\n<code>string parent = 1;</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nThe name of the parent package whose tags will be listed.\nFor example:\n`projects/p1/locations/us-central1/repositories/repo1/packages/pkg1`.\n</pre>\n\n<code>string parent = 1;</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListTagsRequest"
                          {:gcp.artifact-registry.v1/ListTagsRequest schema})