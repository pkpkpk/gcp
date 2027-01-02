;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListIntelligenceFindingsRequest
  {:doc
     "Request message to list `IntelligenceFinding` resources associated with\na project.\n\nProtobuf type `google.storage.control.v2.ListIntelligenceFindingsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListIntelligenceFindingsRequest"
   :gcp.dev/certification
     {:base-seed 1798842902232
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842902232 :standard 1798842902233 :stress 1798842902234}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:02.237565045Z"}}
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
      "Request message to list `IntelligenceFinding` resources associated with\na project.\n\nProtobuf type `google.storage.control.v2.ListIntelligenceFindingsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListIntelligenceFindingsRequest}
   [:filter
    {:optional true,
     :doc
       "Optional. The filter expression to be applied.\nSupports filtering by `type` and `associated_resources`.\n\n`string filter = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc
       "Optional. The maximum number of `IntelligenceFinding` resources to return.\n\nThe maximum value is `100`; values above `100` will be coerced to `100`.\nThe default value is `100`.\n\n`int32 page_size = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "Optional. A page token, received from a previous `ListIntelligenceFindings`\ncall. Provide this to retrieve the subsequent page.\n\nWhen paginating, all other parameters provided to\n`ListIntelligenceFindings` must match the call that provided the page\ntoken.\n\n`string page_token = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The parent of the `IntelligenceFinding` resource.\n\nFormat: `projects/{project}/locations/{location}`\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.storage.control.v2.ListIntelligenceFindingsRequest"
  {:gcp.storage.control.v2/ListIntelligenceFindingsRequest schema})