;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.InlinedEmbedContentResponse
  {:doc "Config for `inlined_embedding_responses` parameter."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.InlinedEmbedContentResponse"
   :gcp.dev/certification
     {:base-seed 1798842850729
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842850729 :standard 1798842850730 :stress 1798842850731}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:10.776829290Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.genai.types.JobError :as JobError]
            [gcp.genai.types.SingleEmbedContentResponse :as
             SingleEmbedContentResponse]
            [gcp.global :as global])
  (:import [com.google.genai.types InlinedEmbedContentResponse
            InlinedEmbedContentResponse$Builder]))

(declare from-edn to-edn)

(defn ^InlinedEmbedContentResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/InlinedEmbedContentResponse arg :from-edn)
  (let [builder (InlinedEmbedContentResponse/builder)]
    (when (some? (get arg :error))
      (.error builder (JobError/from-edn (get arg :error))))
    (when (seq (get arg :metadata))
      (.metadata builder (global/stringify-keys (get arg :metadata))))
    (when (some? (get arg :response))
      (.response builder
                 (SingleEmbedContentResponse/from-edn (get arg :response))))
    (.build builder)))

(defn to-edn
  [^InlinedEmbedContentResponse arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.error arg)) (assoc :error
                                            (when (.isPresent (.error arg))
                                              (JobError/to-edn (.get (.error
                                                                       arg)))))
                (.isPresent (.metadata arg))
                  (assoc :metadata
                    (when (.isPresent (.metadata arg))
                      (global/keywordize-keys (.get (.metadata arg)))))
                (.isPresent (.response arg))
                  (assoc :response
                    (when (.isPresent (.response arg))
                      (SingleEmbedContentResponse/to-edn (.get (.response
                                                                 arg))))))]
      (global/strict! :gcp.genai.types/InlinedEmbedContentResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for `inlined_embedding_responses` parameter.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/InlinedEmbedContentResponse}
   [:error
    {:optional true,
     :doc
       "Setter for error.\n\nerror: Output only. The error encountered while processing the request."}
    :gcp.genai.types/JobError]
   [:metadata
    {:optional true,
     :doc
       "Setter for metadata.\n\nmetadata: Output only. The metadata associated with the request."}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]
   [:response
    {:optional true,
     :doc
       "Setter for response.\n\nresponse: Output only. The response to the request."}
    :gcp.genai.types/SingleEmbedContentResponse]])

(global/include-registry! "gcp.genai.types.InlinedEmbedContentResponse"
                          {:gcp.genai.types/InlinedEmbedContentResponse schema})