;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListAttachmentsRequest
  {:doc
     "<pre>\nThe request to list attachments.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListAttachmentsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListAttachmentsRequest"
   :gcp.dev/certification
     {:base-seed 1798404360689
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404360689 :standard 1798404360690 :stress 1798404360691}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:46:02.068969390Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListAttachmentsRequest
            ListAttachmentsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListAttachmentsRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListAttachmentsRequest
                  arg
                  :from-edn)
  (let [builder (ListAttachmentsRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListAttachmentsRequest arg]
  {:post [(global/strict! :gcp.artifact-registry.v1/ListAttachmentsRequest
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:parent (.getParent arg)}
      (some->> (.getFilter arg)
               (not= ""))
        (assoc :filter (.getFilter arg))
      (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
      (some->> (.getPageToken arg)
               (not= ""))
        (assoc :pageToken (.getPageToken arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to list attachments.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListAttachmentsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListAttachmentsRequest}
   [:filter
    {:optional true,
     :getter-doc
       "<pre>\nOptional. An expression for filtering the results of the request. Filter\nrules are case insensitive. The fields eligible for filtering are:\n\n* `target`\n* `type`\n* `attachment_namespace`\n</pre>\n\n<code>string filter = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The filter.",
     :setter-doc
       "<pre>\nOptional. An expression for filtering the results of the request. Filter\nrules are case insensitive. The fields eligible for filtering are:\n\n* `target`\n* `type`\n* `attachment_namespace`\n</pre>\n\n<code>string filter = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The filter to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nThe maximum number of attachments to return. Maximum page size is 1,000.\n</pre>\n\n<code>int32 page_size = 3;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nThe maximum number of attachments to return. Maximum page size is 1,000.\n</pre>\n\n<code>int32 page_size = 3;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe next_page_token value returned from a previous list request, if any.\n</pre>\n\n<code>string page_token = 4;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nThe next_page_token value returned from a previous list request, if any.\n</pre>\n\n<code>string page_token = 4;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The name of the parent resource whose attachments will be listed.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The name of the parent resource whose attachments will be listed.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListAttachmentsRequest"
                          {:gcp.artifact-registry.v1/ListAttachmentsRequest
                             schema})