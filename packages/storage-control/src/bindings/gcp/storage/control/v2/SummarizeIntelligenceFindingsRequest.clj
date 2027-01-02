;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.SummarizeIntelligenceFindingsRequest
  {:doc
     "Request message to summarize the intelligence findings for the specified\nscope (organization, folder or project).\n\nProtobuf type `google.storage.control.v2.SummarizeIntelligenceFindingsRequest`"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.SummarizeIntelligenceFindingsRequest"
   :gcp.dev/certification
     {:base-seed 1798842901372
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842901372 :standard 1798842901373 :stress 1798842901374}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:01.379012150Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 SummarizeIntelligenceFindingsRequest
            SummarizeIntelligenceFindingsRequest$Builder
            SummarizeIntelligenceFindingsRequest$ResourceScope]))

(declare from-edn to-edn ResourceScope-from-edn ResourceScope-to-edn)

(def ResourceScope-schema
  [:enum
   {:closed true,
    :doc
      "The list of resource scopes.\n\nProtobuf enum `google.storage.control.v2.SummarizeIntelligenceFindingsRequest.ResourceScope`",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.storage.control.v2/SummarizeIntelligenceFindingsRequest.ResourceScope}
   "RESOURCE_SCOPE_UNSPECIFIED" "PARENT" "PROJECT"])

(defn ^SummarizeIntelligenceFindingsRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/SummarizeIntelligenceFindingsRequest
                  arg
                  :from-edn)
  (let [builder (SummarizeIntelligenceFindingsRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :resourceScope))
      (.setResourceScope
        builder
        (SummarizeIntelligenceFindingsRequest$ResourceScope/valueOf
          (get arg :resourceScope))))
    (.build builder)))

(defn to-edn
  [^SummarizeIntelligenceFindingsRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (some->> (.getFilter arg)
                         (not= ""))
                  (assoc :filter (.getFilter arg))
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg))
                (.getResourceScope arg) (assoc :resourceScope
                                          (.name (.getResourceScope arg))))]
      (global/strict!
        :gcp.storage.control.v2/SummarizeIntelligenceFindingsRequest
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message to summarize the intelligence findings for the specified\nscope (organization, folder or project).\n\nProtobuf type `google.storage.control.v2.SummarizeIntelligenceFindingsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/SummarizeIntelligenceFindingsRequest}
   [:filter
    {:optional true,
     :doc
       "Optional. The filter expression, following AIP-160.\nSupports filtering by FindingType.\n\n`string filter = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc
       "Optional. The maximum number of findings to return.\n\nThe maximum value is `100`; values above `100` will be coerced to `100`.\nThe default value is `100`.\n\n`int32 page_size = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "Optional. A page token, received from a previous\n`SummarizeIntelligenceFindings` call. Provide this to retrieve the\nsubsequent page.\n\nWhen paginating, all other parameters provided to\n`SummarizeIntelligenceFindings` must match the call that provided the page\ntoken.\n\n`string page_token = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The scope to summarize the findings for.\nFormat:\n- `organizations/{organization}/locations/{location}`\n- `folders/{folder}/locations/{location}`\n- `projects/{project}/locations/{location}`\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:resourceScope
    {:optional true,
     :doc
       "Optional. Determines the granularity of the findings\nwhen the `parent` is an organization or folder.\n\n- `PARENT` (or not set): A single summary is\nreturned for each insight type, aggregated across the entire `parent`\nscope.\n- `PROJECT`: A separate summary is returned for each\ninsight type for every project within the `parent` scope.\n\nThe only supported values are `PARENT` and `PROJECT`.\nIf no value is specified, the API behaviour defaults to the `PARENT`.\n\n`.google.storage.control.v2.SummarizeIntelligenceFindingsRequest.ResourceScope resource_scope = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:enum {:closed true} "RESOURCE_SCOPE_UNSPECIFIED" "PARENT" "PROJECT"]]])

(global/include-registry!
  "gcp.storage.control.v2.SummarizeIntelligenceFindingsRequest"
  {:gcp.storage.control.v2/SummarizeIntelligenceFindingsRequest schema,
   :gcp.storage.control.v2/SummarizeIntelligenceFindingsRequest.ResourceScope
     ResourceScope-schema})