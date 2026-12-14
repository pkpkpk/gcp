;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.SummarizeIntelligenceFindingsResponse
  {:doc
     "<pre>\nResponse message to summarize the intelligence findings for a specified\nscope (organization, folder or project).\n</pre>\n\nProtobuf type {@code google.storage.control.v2.SummarizeIntelligenceFindingsResponse}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.SummarizeIntelligenceFindingsResponse"
   :gcp.dev/certification
     {:base-seed 1797254203118
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797254203118 :standard 1797254203119 :stress 1797254203120}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-14T13:16:43.983935834Z"}}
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
  {:post [(global/strict!
            :gcp.storage.control.v2/SummarizeIntelligenceFindingsResponse
            %
            :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getFindingSummariesList arg)) (assoc :findingSummaries
                                             (mapv FindingSummary/to-edn
                                               (.getFindingSummariesList arg)))
      (some->> (.getNextPageToken arg)
               (not= ""))
        (assoc :nextPageToken (.getNextPageToken arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message to summarize the intelligence findings for a specified\nscope (organization, folder or project).\n</pre>\n\nProtobuf type {@code google.storage.control.v2.SummarizeIntelligenceFindingsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/SummarizeIntelligenceFindingsResponse}
   [:findingSummaries
    {:optional true,
     :getter-doc
       "<pre>\nThe list of `FindingSummary` summaries.\n</pre>\n\n<code>repeated .google.storage.control.v2.FindingSummary finding_summaries = 1;</code>",
     :setter-doc
       "<pre>\nThe list of `FindingSummary` summaries.\n</pre>\n\n<code>repeated .google.storage.control.v2.FindingSummary finding_summaries = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.storage.control.v2/FindingSummary]]
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token to retrieve the next page of results.\nPass this value in the `page_token` field in the subsequent call to\n`SummarizeIntelligenceFindings` to retrieve the next page of results.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nA token to retrieve the next page of results.\nPass this value in the `page_token` field in the subsequent call to\n`SummarizeIntelligenceFindings` to retrieve the next page of results.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.storage.control.v2.SummarizeIntelligenceFindingsResponse"
  {:gcp.storage.control.v2/SummarizeIntelligenceFindingsResponse schema})