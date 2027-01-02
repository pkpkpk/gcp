;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.SummarizeIntelligenceFindingsResponse
  {:doc
     "Response message to summarize the intelligence findings for a specified\nscope (organization, folder or project).\n\nProtobuf type `google.storage.control.v2.SummarizeIntelligenceFindingsResponse`"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.SummarizeIntelligenceFindingsResponse"
   :gcp.dev/certification
     {:base-seed 1798842900240
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842900240 :standard 1798842900241 :stress 1798842900242}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:00.261613014Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.FindingSummary :as FindingSummary])
  (:import [com.google.storage.control.v2 SummarizeIntelligenceFindingsResponse
            SummarizeIntelligenceFindingsResponse$Builder]))

(declare from-edn to-edn)

(defn ^SummarizeIntelligenceFindingsResponse from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/SummarizeIntelligenceFindingsResponse
                  arg
                  :from-edn)
  (let [builder (SummarizeIntelligenceFindingsResponse/newBuilder)]
    (when (seq (get arg :findingSummaries))
      (.addAllFindingSummaries builder
                               (mapv FindingSummary/from-edn
                                 (get arg :findingSummaries))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^SummarizeIntelligenceFindingsResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getFindingSummariesList arg))
                  (assoc :findingSummaries
                    (mapv FindingSummary/to-edn (.getFindingSummariesList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict!
        :gcp.storage.control.v2/SummarizeIntelligenceFindingsResponse
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message to summarize the intelligence findings for a specified\nscope (organization, folder or project).\n\nProtobuf type `google.storage.control.v2.SummarizeIntelligenceFindingsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/SummarizeIntelligenceFindingsResponse}
   [:findingSummaries
    {:optional true,
     :doc
       "The list of `FindingSummary` summaries.\n\n`repeated .google.storage.control.v2.FindingSummary finding_summaries = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.storage.control.v2/FindingSummary]]
   [:nextPageToken
    {:optional true,
     :doc
       "A token to retrieve the next page of results.\nPass this value in the `page_token` field in the subsequent call to\n`SummarizeIntelligenceFindings` to retrieve the next page of results.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.storage.control.v2.SummarizeIntelligenceFindingsResponse"
  {:gcp.storage.control.v2/SummarizeIntelligenceFindingsResponse schema})