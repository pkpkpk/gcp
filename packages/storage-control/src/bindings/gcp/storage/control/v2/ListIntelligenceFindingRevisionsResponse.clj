;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListIntelligenceFindingRevisionsResponse
  {:doc
     "<pre>\nResponse message to list `IntelligenceFindingRevision` resources associated\nwith a project.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListIntelligenceFindingRevisionsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListIntelligenceFindingRevisionsResponse"
   :gcp.dev/certification
     {:base-seed 1797180007403
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797180007403 :standard 1797180007404 :stress 1797180007405}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T16:40:08.881097568Z"}}
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.IntelligenceFindingRevision :as
             IntelligenceFindingRevision])
  (:import [com.google.storage.control.v2
            ListIntelligenceFindingRevisionsResponse
            ListIntelligenceFindingRevisionsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListIntelligenceFindingRevisionsResponse from-edn
  [arg]
  (global/strict!
    :gcp.storage.control.v2/ListIntelligenceFindingRevisionsResponse
    arg
    :from-edn)
  (let [builder (ListIntelligenceFindingRevisionsResponse/newBuilder)]
    (when (seq (get arg :intelligenceFindingRevisions))
      (.addAllIntelligenceFindingRevisions
        builder
        (mapv IntelligenceFindingRevision/from-edn
          (get arg :intelligenceFindingRevisions))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^ListIntelligenceFindingRevisionsResponse arg]
  {:post [(global/strict!
            :gcp.storage.control.v2/ListIntelligenceFindingRevisionsResponse
            %
            :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getIntelligenceFindingRevisionsList arg))
        (assoc :intelligenceFindingRevisions
          (mapv IntelligenceFindingRevision/to-edn
            (.getIntelligenceFindingRevisionsList arg)))
      (some->> (.getNextPageToken arg)
               (not= ""))
        (assoc :nextPageToken (.getNextPageToken arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message to list `IntelligenceFindingRevision` resources associated\nwith a project.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListIntelligenceFindingRevisionsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListIntelligenceFindingRevisionsResponse}
   [:intelligenceFindingRevisions
    {:optional true,
     :getter-doc
       "<pre>\nThe `IntelligenceFindingRevision` resources from the specified project.\n</pre>\n\n<code>\nrepeated .google.storage.control.v2.IntelligenceFindingRevision intelligence_finding_revisions = 1;\n</code>",
     :setter-doc
       "<pre>\nThe `IntelligenceFindingRevision` resources from the specified project.\n</pre>\n\n<code>\nrepeated .google.storage.control.v2.IntelligenceFindingRevision intelligence_finding_revisions = 1;\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.storage.control.v2/IntelligenceFindingRevision]]
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token that can be sent as `page_token` to retrieve the next page.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nA token that can be sent as `page_token` to retrieve the next page.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.storage.control.v2.ListIntelligenceFindingRevisionsResponse"
  {:gcp.storage.control.v2/ListIntelligenceFindingRevisionsResponse schema})