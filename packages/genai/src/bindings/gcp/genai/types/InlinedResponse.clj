;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.InlinedResponse
  {:doc "Config for `inlined_responses` parameter."
   :file-git-sha "c80dd070d9f23ec6463e7e704f003ffb4dba354c"
   :fqcn "com.google.genai.types.InlinedResponse"
   :gcp.dev/certification
     {:base-seed 1797600027341
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600027341 :standard 1797600027342 :stress 1797600027343}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:20:29.836334883Z"}}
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