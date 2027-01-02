;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListVersionsRequest
  {:doc
     "The request to list versions.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListVersionsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListVersionsRequest"
   :gcp.dev/certification
     {:base-seed 1798842800718
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842800718 :standard 1798842800719 :stress 1798842800720}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:20.726985868Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListVersionsRequest
            ListVersionsRequest$Builder VersionView]))

(declare from-edn to-edn)

(defn ^ListVersionsRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListVersionsRequest arg :from-edn)
  (let [builder (ListVersionsRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :orderBy)) (.setOrderBy builder (get arg :orderBy)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :view))
      (.setView builder (VersionView/valueOf (get arg :view))))
    (.build builder)))

(defn to-edn
  [^ListVersionsRequest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getFilter arg)
                         (not= ""))
                  (assoc :filter (.getFilter arg))
                (some->> (.getOrderBy arg)
                         (not= ""))
                  (assoc :orderBy (.getOrderBy arg))
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg))
                (some->> (.getParent arg)
                         (not= ""))
                  (assoc :parent (.getParent arg))
                (.getView arg) (assoc :view (.name (.getView arg))))]
      (global/strict! :gcp.artifact-registry.v1/ListVersionsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The request to list versions.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListVersionsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListVersionsRequest}
   [:filter
    {:optional true,
     :doc
       "Optional. An expression for filtering the results of the request. Filter\nrules are case insensitive. The fields eligible for filtering are:\n\n* `name`\n* `annotations`\n\nExamples of using a filter:\n\nTo filter the results of your request to versions with the name\n`my-version` in project `my-project` in the `us-central` region, in\nrepository `my-repo`, append the following filter expression to your\nrequest:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/versions/my-version\"`\n\nYou can also use wildcards to match any number of characters before or\nafter the value:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/versions/*version\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/versions/my*\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/versions/*version*\"`\n\nTo filter the results of your request to versions with the annotation\nkey-value pair [`external_link`: `external_link_value`], append the\nfollowing filter expression to your request:\n\n* `\"annotations.external_link:external_link_value\"`\n\nTo filter just for a specific annotation key `external_link`, append the\nfollowing filter expression to your request:\n\n* `\"annotations.external_link\"`\n\nIf the annotation key or value contains special characters, you can escape\nthem by surrounding the value with backticks. For example, to filter the\nresults of your request to versions with the annotation key-value pair\n[`external.link`:`https://example.com/my-version`], append the following\nfilter expression to your request:\n\n* `` \"annotations.`external.link`:`https://example.com/my-version`\" ``\n\nYou can also filter with annotations with a wildcard to\nmatch any number of characters before or after the value:\n\n* `` \"annotations.*_link:`*example.com*`\" ``\n\n`string filter = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:orderBy
    {:optional true,
     :doc
       "Optional. The field to order the results by.\n\n`string order_by = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc
       "The maximum number of versions to return. Maximum page size is 1,000.\n\n`int32 page_size = 2;`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "The next_page_token value returned from a previous list request, if any.\n\n`string page_token = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:optional true,
     :doc
       "The name of the parent resource whose versions will be listed.\n\n`string parent = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:view
    {:optional true,
     :doc
       "The view that should be returned in the response.\n\n`.google.devtools.artifactregistry.v1.VersionView view = 4;`"}
    [:enum {:closed true} "VERSION_VIEW_UNSPECIFIED" "BASIC" "FULL"]]])

(global/include-registry! "gcp.artifact-registry.v1.ListVersionsRequest"
                          {:gcp.artifact-registry.v1/ListVersionsRequest
                             schema})