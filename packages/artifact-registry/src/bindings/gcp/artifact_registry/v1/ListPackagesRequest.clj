;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListPackagesRequest
  {:doc
     "The request to list packages.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListPackagesRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListPackagesRequest"
   :gcp.dev/certification
     {:base-seed 1798842802132
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842802132 :standard 1798842802133 :stress 1798842802134}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:22.137461357Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListPackagesRequest
            ListPackagesRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListPackagesRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListPackagesRequest arg :from-edn)
  (let [builder (ListPackagesRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :orderBy)) (.setOrderBy builder (get arg :orderBy)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListPackagesRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (some->> (.getFilter arg)
                         (not= ""))
                  (assoc :filter (.getFilter arg))
                (some->> (.getOrderBy arg)
                         (not= ""))
                  (assoc :orderBy (.getOrderBy arg))
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.artifact-registry.v1/ListPackagesRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The request to list packages.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListPackagesRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListPackagesRequest}
   [:filter
    {:optional true,
     :doc
       "Optional. An expression for filtering the results of the request. Filter\nrules are case insensitive. The fields eligible for filtering are:\n\n* `name`\n* `annotations`\n\nExamples of using a filter:\n\nTo filter the results of your request to packages with the name\n`my-package` in project `my-project` in the `us-central` region, in\nrepository `my-repo`, append the following filter expression to your\nrequest:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package\"`\n\nYou can also use wildcards to match any number of characters before or\nafter the value:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-*\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/*package\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/*pack*\"`\n\nTo filter the results of your request to packages with the annotation\nkey-value pair [`external_link`: `external_link_value`], append the\nfollowing filter expression to your request\":\n\n* `\"annotations.external_link:external_link_value\"`\n\nTo filter the results just for a specific annotation key `external_link`,\nappend the following filter expression to your request:\n\n* `\"annotations.external_link\"`\n\nIf the annotation key or value contains special characters, you can escape\nthem by surrounding the value with backticks. For example, to filter the\nresults of your request to packages with the annotation key-value pair\n[`external.link`:`https://example.com/my-package`], append the following\nfilter expression to your request:\n\n* `` \"annotations.`external.link`:`https://example.com/my-package`\" ``\n\nYou can also filter with annotations with a wildcard to\nmatch any number of characters before or after the value:\n\n* `` \"annotations.*_link:`*example.com*`\" ``\n\n`string filter = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:orderBy
    {:optional true,
     :doc
       "Optional. The field to order the results by.\n\n`string order_by = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc
       "The maximum number of packages to return. Maximum page size is 1,000.\n\n`int32 page_size = 2;`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "The next_page_token value returned from a previous list request, if any.\n\n`string page_token = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The name of the parent resource whose packages will be listed.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListPackagesRequest"
                          {:gcp.artifact-registry.v1/ListPackagesRequest
                             schema})