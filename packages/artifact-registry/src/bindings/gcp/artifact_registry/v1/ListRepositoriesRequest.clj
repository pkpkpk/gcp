;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListRepositoriesRequest
  {:doc
     "<pre>\nThe request to list repositories.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListRepositoriesRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListRepositoriesRequest"
   :gcp.dev/certification
     {:base-seed 1798637251012
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637251012 :standard 1798637251013 :stress 1798637251014}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:31.016334255Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListRepositoriesRequest
            ListRepositoriesRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListRepositoriesRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListRepositoriesRequest
                  arg
                  :from-edn)
  (let [builder (ListRepositoriesRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :orderBy)) (.setOrderBy builder (get arg :orderBy)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListRepositoriesRequest arg]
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
      (global/strict! :gcp.artifact-registry.v1/ListRepositoriesRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to list repositories.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListRepositoriesRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListRepositoriesRequest}
   [:filter
    {:optional true,
     :getter-doc
       "<pre>\nOptional. An expression for filtering the results of the request. Filter\nrules are case insensitive. The fields eligible for filtering are:\n\n* `name`\n\nExamples of using a filter:\n\nTo filter the results of your request to repositories with the name\n`my-repo` in project `my-project` in the `us-central` region, append the\nfollowing filter expression to your request:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo\"`\n\nYou can also use wildcards to match any number of characters before or\nafter the value:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-*\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/&#42;repo\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/&#42;repo*\"`\n</pre>\n\n<code>string filter = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The filter.",
     :setter-doc
       "<pre>\nOptional. An expression for filtering the results of the request. Filter\nrules are case insensitive. The fields eligible for filtering are:\n\n* `name`\n\nExamples of using a filter:\n\nTo filter the results of your request to repositories with the name\n`my-repo` in project `my-project` in the `us-central` region, append the\nfollowing filter expression to your request:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo\"`\n\nYou can also use wildcards to match any number of characters before or\nafter the value:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-*\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/&#42;repo\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/&#42;repo*\"`\n</pre>\n\n<code>string filter = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The filter to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:orderBy
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The field to order the results by.\n</pre>\n\n<code>string order_by = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The orderBy.",
     :setter-doc
       "<pre>\nOptional. The field to order the results by.\n</pre>\n\n<code>string order_by = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The orderBy to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nThe maximum number of repositories to return. Maximum page size is 1,000.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nThe maximum number of repositories to return. Maximum page size is 1,000.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe next_page_token value returned from a previous list request, if any.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nThe next_page_token value returned from a previous list request, if any.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The name of the parent resource whose repositories will be\nlisted.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The name of the parent resource whose repositories will be\nlisted.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListRepositoriesRequest"
                          {:gcp.artifact-registry.v1/ListRepositoriesRequest
                             schema})