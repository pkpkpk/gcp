;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListIntelligenceFindingsRequest
  {:doc
     "<pre>\nRequest message to list `IntelligenceFinding` resources associated with\na project.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListIntelligenceFindingsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListIntelligenceFindingsRequest"
   :gcp.dev/certification
     {:base-seed 1798637270857
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637270857 :standard 1798637270858 :stress 1798637270859}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:50.860954683Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 ListIntelligenceFindingsRequest
            ListIntelligenceFindingsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListIntelligenceFindingsRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/ListIntelligenceFindingsRequest
                  arg
                  :from-edn)
  (let [builder (ListIntelligenceFindingsRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListIntelligenceFindingsRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (some->> (.getFilter arg)
                         (not= ""))
                  (assoc :filter (.getFilter arg))
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.storage.control.v2/ListIntelligenceFindingsRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message to list `IntelligenceFinding` resources associated with\na project.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListIntelligenceFindingsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListIntelligenceFindingsRequest}
   [:filter
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The filter expression to be applied.\nSupports filtering by `type` and `associated_resources`.\n</pre>\n\n<code>string filter = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The filter.",
     :setter-doc
       "<pre>\nOptional. The filter expression to be applied.\nSupports filtering by `type` and `associated_resources`.\n</pre>\n\n<code>string filter = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The filter to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The maximum number of `IntelligenceFinding` resources to return.\n\nThe maximum value is `100`; values above `100` will be coerced to `100`.\nThe default value is `100`.\n</pre>\n\n<code>int32 page_size = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nOptional. The maximum number of `IntelligenceFinding` resources to return.\n\nThe maximum value is `100`; values above `100` will be coerced to `100`.\nThe default value is `100`.\n</pre>\n\n<code>int32 page_size = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A page token, received from a previous `ListIntelligenceFindings`\ncall. Provide this to retrieve the subsequent page.\n\nWhen paginating, all other parameters provided to\n`ListIntelligenceFindings` must match the call that provided the page\ntoken.\n</pre>\n\n<code>string page_token = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nOptional. A page token, received from a previous `ListIntelligenceFindings`\ncall. Provide this to retrieve the subsequent page.\n\nWhen paginating, all other parameters provided to\n`ListIntelligenceFindings` must match the call that provided the page\ntoken.\n</pre>\n\n<code>string page_token = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The parent of the `IntelligenceFinding` resource.\n\nFormat: `projects/{project}/locations/{location}`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The parent of the `IntelligenceFinding` resource.\n\nFormat: `projects/{project}/locations/{location}`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.storage.control.v2.ListIntelligenceFindingsRequest"
  {:gcp.storage.control.v2/ListIntelligenceFindingsRequest schema})