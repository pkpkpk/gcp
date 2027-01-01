;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListFilesRequest
  {:doc
     "<pre>\nThe request to list files.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListFilesRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListFilesRequest"
   :gcp.dev/certification
     {:base-seed 1798637252559
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637252559 :standard 1798637252560 :stress 1798637252561}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:32.563837081Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListFilesRequest
            ListFilesRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListFilesRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListFilesRequest arg :from-edn)
  (let [builder (ListFilesRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :orderBy)) (.setOrderBy builder (get arg :orderBy)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListFilesRequest arg]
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
      (global/strict! :gcp.artifact-registry.v1/ListFilesRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to list files.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListFilesRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListFilesRequest}
   [:filter
    {:optional true,
     :getter-doc
       "<pre>\nAn expression for filtering the results of the request. Filter rules are\ncase insensitive. The fields eligible for filtering are:\n\n* `name`\n* `owner`\n* `annotations`\n\nExamples of using a filter:\n\nTo filter the results of your request to files with the name `my_file.txt`\nin project `my-project` in the `us-central` region, in repository\n`my-repo`, append the following filter expression to your request:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/files/my-file.txt\"`\n\nYou can also use wildcards to match any number of characters before or\nafter the value:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/files/my-*\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/files/&#42;file.txt\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/files/&#42;file*\"`\n\nTo filter the results of your request to files owned by the version `1.0`\nin package `pkg1`, append the following filter expression to your request:\n\n* `owner=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/versions/1.0\"`\n\nTo filter the results of your request to files with the annotation\nkey-value pair [`external_link`: `external_link_value`], append the\nfollowing filter expression to your request:\n\n* `\"annotations.external_link:external_link_value\"`\n\nTo filter just for a specific annotation key `external_link`, append the\nfollowing filter expression to your request:\n\n* `\"annotations.external_link\"`\n\nIf the annotation key or value contains special characters, you can escape\nthem by surrounding the value with backticks. For example, to filter the\nresults of your request to files with the annotation key-value pair\n[`external.link`:`https://example.com/my-file`], append the following\nfilter expression to your request:\n\n* `` \"annotations.`external.link`:`https://example.com/my-file`\" ``\n\nYou can also filter with annotations with a wildcard to\nmatch any number of characters before or after the value:\n\n* `` \"annotations.*_link:`*example.com*`\" ``\n</pre>\n\n<code>string filter = 4;</code>\n\n@return The filter.",
     :setter-doc
       "<pre>\nAn expression for filtering the results of the request. Filter rules are\ncase insensitive. The fields eligible for filtering are:\n\n* `name`\n* `owner`\n* `annotations`\n\nExamples of using a filter:\n\nTo filter the results of your request to files with the name `my_file.txt`\nin project `my-project` in the `us-central` region, in repository\n`my-repo`, append the following filter expression to your request:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/files/my-file.txt\"`\n\nYou can also use wildcards to match any number of characters before or\nafter the value:\n\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/files/my-*\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/files/&#42;file.txt\"`\n* `name=\"projects/my-project/locations/us-central1/repositories/my-repo/files/&#42;file*\"`\n\nTo filter the results of your request to files owned by the version `1.0`\nin package `pkg1`, append the following filter expression to your request:\n\n* `owner=\"projects/my-project/locations/us-central1/repositories/my-repo/packages/my-package/versions/1.0\"`\n\nTo filter the results of your request to files with the annotation\nkey-value pair [`external_link`: `external_link_value`], append the\nfollowing filter expression to your request:\n\n* `\"annotations.external_link:external_link_value\"`\n\nTo filter just for a specific annotation key `external_link`, append the\nfollowing filter expression to your request:\n\n* `\"annotations.external_link\"`\n\nIf the annotation key or value contains special characters, you can escape\nthem by surrounding the value with backticks. For example, to filter the\nresults of your request to files with the annotation key-value pair\n[`external.link`:`https://example.com/my-file`], append the following\nfilter expression to your request:\n\n* `` \"annotations.`external.link`:`https://example.com/my-file`\" ``\n\nYou can also filter with annotations with a wildcard to\nmatch any number of characters before or after the value:\n\n* `` \"annotations.*_link:`*example.com*`\" ``\n</pre>\n\n<code>string filter = 4;</code>\n\n@param value The filter to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:orderBy
    {:optional true,
     :getter-doc
       "<pre>\nThe field to order the results by.\n</pre>\n\n<code>string order_by = 5;</code>\n\n@return The orderBy.",
     :setter-doc
       "<pre>\nThe field to order the results by.\n</pre>\n\n<code>string order_by = 5;</code>\n\n@param value The orderBy to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nThe maximum number of files to return. Maximum page size is 1,000.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nThe maximum number of files to return. Maximum page size is 1,000.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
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
       "<pre>\nRequired. The name of the repository whose files will be listed. For\nexample: \"projects/p1/locations/us-central1/repositories/repo1\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The name of the repository whose files will be listed. For\nexample: \"projects/p1/locations/us-central1/repositories/repo1\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListFilesRequest"
                          {:gcp.artifact-registry.v1/ListFilesRequest schema})