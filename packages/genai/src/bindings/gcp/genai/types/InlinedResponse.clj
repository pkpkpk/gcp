;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.InlinedResponse
  {:doc "Config for `inlined_responses` parameter."
   :file-git-sha "c80dd070d9f23ec6463e7e704f003ffb4dba354c"
   :fqcn "com.google.genai.types.InlinedResponse"
   :gcp.dev/certification
     {:base-seed 1798842852945
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842852945 :standard 1798842852946 :stress 1798842852947}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:13.667210204Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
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
      (.metadata builder (global/stringify-keys (get arg :metadata))))
    (when (some? (get arg :response))
      (.response builder
                 (GenerateContentResponse/from-edn (get arg :response))))
    (.build builder)))

(defn to-edn
  [^InlinedResponse arg]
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
                (.isPresent (.response arg)) (assoc :response
                                               (when (.isPresent (.response
                                                                   arg))
                                                 (GenerateContentResponse/to-edn
                                                   (.get (.response arg))))))]
      (global/strict! :gcp.genai.types/InlinedResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for `inlined_responses` parameter.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/InlinedResponse}
   [:error
    {:optional true,
     :doc
       "Setter for error.\n\nerror: The error encountered while processing the request."}
    :gcp.genai.types/JobError]
   [:metadata
    {:optional true,
     :doc
       "Setter for metadata.\n\nmetadata: The metadata to be associated with the request."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:response
    {:optional true,
     :doc "Setter for response.\n\nresponse: The response to the request."}
    :gcp.genai.types/GenerateContentResponse]])

(global/include-registry! "gcp.genai.types.InlinedResponse"
                          {:gcp.genai.types/InlinedResponse schema})