;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListIntelligenceFindingsResponse
  {:doc
     "Response message to list the `IntelligenceFinding` resources associated with\na project.\n\nProtobuf type `google.storage.control.v2.ListIntelligenceFindingsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListIntelligenceFindingsResponse"
   :gcp.dev/certification
     {:base-seed 1798842902799
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842902799 :standard 1798842902800 :stress 1798842902801}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:02.856989192Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.IntelligenceFinding :as
             IntelligenceFinding])
  (:import [com.google.storage.control.v2 ListIntelligenceFindingsResponse
            ListIntelligenceFindingsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListIntelligenceFindingsResponse from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/ListIntelligenceFindingsResponse
                  arg
                  :from-edn)
  (let [builder (ListIntelligenceFindingsResponse/newBuilder)]
    (when (seq (get arg :intelligenceFindings))
      (.addAllIntelligenceFindings builder
                                   (mapv IntelligenceFinding/from-edn
                                     (get arg :intelligenceFindings))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^ListIntelligenceFindingsResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getIntelligenceFindingsList arg))
                  (assoc :intelligenceFindings
                    (mapv IntelligenceFinding/to-edn
                      (.getIntelligenceFindingsList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict! :gcp.storage.control.v2/ListIntelligenceFindingsResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message to list the `IntelligenceFinding` resources associated with\na project.\n\nProtobuf type `google.storage.control.v2.ListIntelligenceFindingsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListIntelligenceFindingsResponse}
   [:intelligenceFindings
    {:optional true,
     :doc
       "The `IntelligenceFinding` resources from the specified project.\n\n`repeated .google.storage.control.v2.IntelligenceFinding intelligence_findings = 1;`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.storage.control.v2/IntelligenceFinding]]
   [:nextPageToken
    {:optional true,
     :doc
       "A token to retrieve the next page of results.\nPass this value in the `page_token` field in the subsequent call.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.storage.control.v2.ListIntelligenceFindingsResponse"
  {:gcp.storage.control.v2/ListIntelligenceFindingsResponse schema})