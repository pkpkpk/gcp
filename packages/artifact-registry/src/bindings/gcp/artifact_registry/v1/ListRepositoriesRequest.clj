;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListRepositoriesRequest
  {:doc
     "The request to list repositories.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListRepositoriesRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListRepositoriesRequest"
   :gcp.dev/certification
     {:base-seed 1798842799534
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842799534 :standard 1798842799535 :stress 1798842799536}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:19.540030193Z"}}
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
      "The request to list repositories.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListRepositoriesRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListRepositoriesRequest}
   [:filter
    {:optional true,
     :doc
       "Optional. An expression for filtering the results of the request. Filter\nrules are case insensitive. The fields eligible for filtering are:\n\n* `name`\n\nExamples of using a filter:\n\nTo filter the results of your request to repositories with the name\n`my-repo` in project `my-project` in the `us-central` region, append the\nfollowing filter expression to your request:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo\"`\n\nYou can also use wildcards to match any number of characters before or\nafter the value:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-*\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/*repo\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/*repo*\"`\n\n`string filter = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:orderBy
    {:optional true,
     :doc
       "Optional. The field to order the results by.\n\n`string order_by = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc
       "The maximum number of repositories to return. Maximum page size is 1,000.\n\n`int32 page_size = 2;`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "The next_page_token value returned from a previous list request, if any.\n\n`string page_token = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The name of the parent resource whose repositories will be\nlisted.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListRepositoriesRequest"
                          {:gcp.artifact-registry.v1/ListRepositoriesRequest
                             schema})