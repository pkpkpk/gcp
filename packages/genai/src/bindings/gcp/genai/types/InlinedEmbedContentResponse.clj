;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.InlinedEmbedContentResponse
  {:doc "Config for `inlined_embedding_responses` parameter."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.InlinedEmbedContentResponse"
   :gcp.dev/certification
     {:base-seed 1798405946230
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405946230 :standard 1798405946231 :stress 1798405946232}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:12:28.543320343Z"}}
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
      (.metadata builder
                 (into {} (map (fn [[k v]] [(name k) v])) (get arg :metadata))))
    (when (some? (get arg :response))
      (.response builder
                 (SingleEmbedContentResponse/from-edn (get arg :response))))
    (.build builder)))

(defn to-edn
  [^InlinedEmbedContentResponse arg]
  {:post
     [(global/strict! :gcp.genai.types/InlinedEmbedContentResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.error arg)) (assoc :error
                                  (when (.isPresent (.error arg))
                                    (JobError/to-edn (.get (.error arg)))))
      (.isPresent (.metadata arg)) (assoc :metadata
                                     (when (.isPresent (.metadata arg))
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.get (.metadata arg)))))
      (.isPresent (.response arg)) (assoc :response
                                     (when (.isPresent (.response arg))
                                       (SingleEmbedContentResponse/to-edn
                                         (.get (.response arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Config for `inlined_embedding_responses` parameter.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/InlinedEmbedContentResponse}
   [:error
    {:optional true,
     :getter-doc
       "Output only. The error encountered while processing the request.",
     :setter-doc
       "Setter for error.\n\n<p>error: Output only. The error encountered while processing the request."}
    :gcp.genai.types/JobError]
   [:metadata
    {:optional true,
     :getter-doc "Output only. The metadata associated with the request.",
     :setter-doc
       "Setter for metadata.\n\n<p>metadata: Output only. The metadata associated with the request."}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]
   [:response
    {:optional true,
     :getter-doc "Output only. The response to the request.",
     :setter-doc
       "Setter for response.\n\n<p>response: Output only. The response to the request."}
    :gcp.genai.types/SingleEmbedContentResponse]])

(global/include-registry! "gcp.genai.types.InlinedEmbedContentResponse"
                          {:gcp.genai.types/InlinedEmbedContentResponse schema})