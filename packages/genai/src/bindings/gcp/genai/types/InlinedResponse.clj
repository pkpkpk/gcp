;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.InlinedResponse
  {:doc "Config for `inlined_responses` parameter."
   :file-git-sha "c80dd070d9f23ec6463e7e704f003ffb4dba354c"
   :fqcn "com.google.genai.types.InlinedResponse"
   :gcp.dev/certification
     {:base-seed 1798406007395
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406007395 :standard 1798406007396 :stress 1798406007397}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:13:31.027545553Z"}}
  (:require [gcp.genai.types.GenerateContentResponse :as
             GenerateContentResponse]
            [gcp.genai.types.JobError :as JobError]
            [gcp.global :as global])
  (:import [com.google.genai.types InlinedResponse InlinedResponse$Builder]))

(declare from-edn to-edn)

(defn ^InlinedResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/InlinedResponse arg :from-edn)
  (let [builder (InlinedResponse/builder)]
    (when (some? (get arg :error))
      (.error builder (JobError/from-edn (get arg :error))))
    (when (seq (get arg :metadata))
      (.metadata builder
                 (into {} (map (fn [[k v]] [(name k) v])) (get arg :metadata))))
    (when (some? (get arg :response))
      (.response builder
                 (GenerateContentResponse/from-edn (get arg :response))))
    (.build builder)))

(defn to-edn
  [^InlinedResponse arg]
  {:post [(global/strict! :gcp.genai.types/InlinedResponse % :to-edn)]}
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
                                       (GenerateContentResponse/to-edn
                                         (.get (.response arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Config for `inlined_responses` parameter.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/InlinedResponse}
   [:error
    {:optional true,
     :getter-doc "The error encountered while processing the request.",
     :setter-doc
       "Setter for error.\n\n<p>error: The error encountered while processing the request."}
    :gcp.genai.types/JobError]
   [:metadata
    {:optional true,
     :getter-doc "The metadata to be associated with the request.",
     :setter-doc
       "Setter for metadata.\n\n<p>metadata: The metadata to be associated with the request."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:response
    {:optional true,
     :getter-doc "The response to the request.",
     :setter-doc
       "Setter for response.\n\n<p>response: The response to the request."}
    :gcp.genai.types/GenerateContentResponse]])

(global/include-registry! "gcp.genai.types.InlinedResponse"
                          {:gcp.genai.types/InlinedResponse schema})