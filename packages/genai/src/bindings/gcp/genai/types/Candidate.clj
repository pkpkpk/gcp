;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Candidate
  {:doc "A response candidate generated from the model."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.Candidate"
   :gcp.dev/certification
     {:base-seed 1798842851338
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842851338 :standard 1798842851339 :stress 1798842851340}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:11.708811038Z"}}
  (:refer-clojure :only
                  [assoc byte-array cond-> declare defn double get int let mapv
                   seq some? when])
  (:require [gcp.genai.types.CitationMetadata :as CitationMetadata]
            [gcp.genai.types.Content :as Content]
            [gcp.genai.types.FinishReason :as FinishReason]
            [gcp.genai.types.GroundingMetadata :as GroundingMetadata]
            [gcp.genai.types.LogprobsResult :as LogprobsResult]
            [gcp.genai.types.SafetyRating :as SafetyRating]
            [gcp.genai.types.UrlContextMetadata :as UrlContextMetadata]
            [gcp.global :as global])
  (:import [com.google.genai.types Candidate Candidate$Builder]))

(declare from-edn to-edn)

(defn ^Candidate from-edn
  [arg]
  (global/strict! :gcp.genai.types/Candidate arg :from-edn)
  (let [builder (Candidate/builder)]
    (when (some? (get arg :avgLogprobs))
      (.avgLogprobs builder (double (get arg :avgLogprobs))))
    (when (some? (get arg :citationMetadata))
      (.citationMetadata builder
                         (CitationMetadata/from-edn (get arg
                                                         :citationMetadata))))
    (when (some? (get arg :content))
      (.content builder (Content/from-edn (get arg :content))))
    (when (some? (get arg :continuationToken))
      (.continuationToken builder (byte-array (get arg :continuationToken))))
    (when (some? (get arg :finishMessage))
      (.finishMessage builder (get arg :finishMessage)))
    (when (some? (get arg :finishReason))
      (.finishReason builder (FinishReason/from-edn (get arg :finishReason))))
    (when (some? (get arg :groundingMetadata))
      (.groundingMetadata builder
                          (GroundingMetadata/from-edn
                            (get arg :groundingMetadata))))
    (when (some? (get arg :index)) (.index builder (int (get arg :index))))
    (when (some? (get arg :logprobsResult))
      (.logprobsResult builder
                       (LogprobsResult/from-edn (get arg :logprobsResult))))
    (when (seq (get arg :safetyRatings))
      (.safetyRatings builder
                      (mapv SafetyRating/from-edn (get arg :safetyRatings))))
    (when (some? (get arg :tokenCount))
      (.tokenCount builder (int (get arg :tokenCount))))
    (when (some? (get arg :urlContextMetadata))
      (.urlContextMetadata builder
                           (UrlContextMetadata/from-edn
                             (get arg :urlContextMetadata))))
    (.build builder)))

(defn to-edn
  [^Candidate arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.avgLogprobs arg)) (assoc :avgLogprobs
                                                  (when (.isPresent
                                                          (.avgLogprobs arg))
                                                    (.get (.avgLogprobs arg))))
                (.isPresent (.citationMetadata arg))
                  (assoc :citationMetadata
                    (when (.isPresent (.citationMetadata arg))
                      (CitationMetadata/to-edn (.get (.citationMetadata arg)))))
                (.isPresent (.content arg)) (assoc :content
                                              (when (.isPresent (.content arg))
                                                (Content/to-edn (.get (.content
                                                                        arg)))))
                (.isPresent (.continuationToken arg))
                  (assoc :continuationToken
                    (when (.isPresent (.continuationToken arg))
                      (seq (.get (.continuationToken arg)))))
                (.isPresent (.finishMessage arg))
                  (assoc :finishMessage
                    (when (.isPresent (.finishMessage arg))
                      (.get (.finishMessage arg))))
                (.isPresent (.finishReason arg))
                  (assoc :finishReason
                    (when (.isPresent (.finishReason arg))
                      (FinishReason/to-edn (.get (.finishReason arg)))))
                (.isPresent (.groundingMetadata arg))
                  (assoc :groundingMetadata
                    (when (.isPresent (.groundingMetadata arg))
                      (GroundingMetadata/to-edn (.get (.groundingMetadata
                                                        arg)))))
                (.isPresent (.index arg)) (assoc :index
                                            (when (.isPresent (.index arg))
                                              (.get (.index arg))))
                (.isPresent (.logprobsResult arg))
                  (assoc :logprobsResult
                    (when (.isPresent (.logprobsResult arg))
                      (LogprobsResult/to-edn (.get (.logprobsResult arg)))))
                (.isPresent (.safetyRatings arg))
                  (assoc :safetyRatings
                    (when (.isPresent (.safetyRatings arg))
                      (mapv SafetyRating/to-edn (.get (.safetyRatings arg)))))
                (.isPresent (.tokenCount arg)) (assoc :tokenCount
                                                 (when (.isPresent (.tokenCount
                                                                     arg))
                                                   (.get (.tokenCount arg))))
                (.isPresent (.urlContextMetadata arg))
                  (assoc :urlContextMetadata
                    (when (.isPresent (.urlContextMetadata arg))
                      (UrlContextMetadata/to-edn (.get (.urlContextMetadata
                                                         arg))))))]
      (global/strict! :gcp.genai.types/Candidate res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A response candidate generated from the model.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Candidate}
   [:avgLogprobs
    {:optional true,
     :doc
       "Setter for avgLogprobs.\n\navgLogprobs: Output only. The average log probability of the tokens in this candidate.\nThis is a length-normalized score that can be used to compare the quality of candidates of\ndifferent lengths. A higher average log probability suggests a more confident and coherent\nresponse."}
    :f64]
   [:citationMetadata
    {:optional true,
     :doc
       "Setter for citationMetadata.\n\ncitationMetadata: Source attribution of the generated content."}
    :gcp.genai.types/CitationMetadata]
   [:content
    {:optional true,
     :doc
       "Setter for content.\n\ncontent: Contains the multi-part content of the response."}
    :gcp.genai.types/Content]
   [:continuationToken
    {:optional true,
     :doc
       "Setter for continuationToken.\n\ncontinuationToken: Output only. An optional opaque continuation token returned when\n`finish_reason` is `CONTINUATION`. Clients can pass this token in a subsequent\n`GenerateContentRequest` to continue generation."}
    [:sequential {:min 1, :gen/max 2} :byte]]
   [:finishMessage
    {:optional true,
     :doc
       "Setter for finishMessage.\n\nfinishMessage: Output only. Describes the reason the model stopped generating tokens in\nmore detail. This field is returned only when `finish_reason` is set."}
    [:string {:min 1, :gen/max 1}]]
   [:finishReason
    {:optional true,
     :doc
       "Setter for finishReason.\n\nfinishReason: Output only. The reason why the model stopped generating tokens. If empty,\nthe model has not stopped generating."}
    :gcp.genai.types/FinishReason]
   [:groundingMetadata
    {:optional true,
     :doc
       "Setter for groundingMetadata.\n\ngroundingMetadata: Output only. Metadata returned when grounding is enabled. It contains\nthe sources used to ground the generated content."}
    :gcp.genai.types/GroundingMetadata]
   [:index
    {:optional true,
     :doc
       "Setter for index.\n\nindex: Output only. The 0-based index of this candidate in the list of generated\nresponses. This is useful for distinguishing between multiple candidates when\n`candidate_count` > 1."}
    :i32]
   [:logprobsResult
    {:optional true,
     :doc
       "Setter for logprobsResult.\n\nlogprobsResult: Output only. The detailed log probability information for the tokens in\nthis candidate. This is useful for debugging, understanding model uncertainty, and\nidentifying potential \"hallucinations\"."}
    :gcp.genai.types/LogprobsResult]
   [:safetyRatings
    {:optional true,
     :doc
       "Setter for safetyRatings.\n\nsafetyRatings: Output only. A list of ratings for the safety of a response candidate.\nThere is at most one rating per category."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/SafetyRating]]
   [:tokenCount
    {:optional true,
     :doc
       "Setter for tokenCount.\n\ntokenCount: Output only. Token count for this candidate. This field is not supported in\nGemini platform."}
    :i32]
   [:urlContextMetadata
    {:optional true,
     :doc
       "Setter for urlContextMetadata.\n\nurlContextMetadata: Output only. Metadata returned when the model uses the `url_context`\ntool to get information from a user-provided URL."}
    :gcp.genai.types/UrlContextMetadata]])

(global/include-registry! "gcp.genai.types.Candidate"
                          {:gcp.genai.types/Candidate schema})