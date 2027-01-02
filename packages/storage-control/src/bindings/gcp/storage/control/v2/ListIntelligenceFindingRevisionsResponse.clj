;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListIntelligenceFindingRevisionsResponse
  {:doc
     "Response message to list `IntelligenceFindingRevision` resources associated\nwith a project.\n\nProtobuf type `google.storage.control.v2.ListIntelligenceFindingRevisionsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListIntelligenceFindingRevisionsResponse"
   :gcp.dev/certification
     {:base-seed 1798842902435
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842902435 :standard 1798842902436 :stress 1798842902437}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:02.481254963Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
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
  (when arg
    (let [res (cond-> {}
                (seq (.getIntelligenceFindingRevisionsList arg))
                  (assoc :intelligenceFindingRevisions
                    (mapv IntelligenceFindingRevision/to-edn
                      (.getIntelligenceFindingRevisionsList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict!
        :gcp.storage.control.v2/ListIntelligenceFindingRevisionsResponse
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message to list `IntelligenceFindingRevision` resources associated\nwith a project.\n\nProtobuf type `google.storage.control.v2.ListIntelligenceFindingRevisionsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListIntelligenceFindingRevisionsResponse}
   [:intelligenceFindingRevisions
    {:optional true,
     :doc
       "The `IntelligenceFindingRevision` resources from the specified project.\n\n`repeated .google.storage.control.v2.IntelligenceFindingRevision intelligence_finding_revisions = 1;`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.storage.control.v2/IntelligenceFindingRevision]]
   [:nextPageToken
    {:optional true,
     :doc
       "A token that can be sent as `page_token` to retrieve the next page.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.storage.control.v2.ListIntelligenceFindingRevisionsResponse"
  {:gcp.storage.control.v2/ListIntelligenceFindingRevisionsResponse schema})