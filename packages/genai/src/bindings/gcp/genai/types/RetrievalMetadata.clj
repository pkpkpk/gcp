;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RetrievalMetadata
  {:doc
     "Metadata related to the retrieval grounding source. This is part of the `GroundingMetadata`\nreturned when grounding is enabled."
   :file-git-sha "cffb8e2fbe4e20be85bf0e65f049a60293133c25"
   :fqcn "com.google.genai.types.RetrievalMetadata"
   :gcp.dev/certification
     {:base-seed 1798637228525
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637228525 :standard 1798637228526 :stress 1798637228527}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:08.540195424Z"}}
  (:refer-clojure :only [assoc cond-> declare defn float get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types RetrievalMetadata
            RetrievalMetadata$Builder]))

(declare from-edn to-edn)

(defn ^RetrievalMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/RetrievalMetadata arg :from-edn)
  (let [builder (RetrievalMetadata/builder)]
    (when (some? (get arg :googleSearchDynamicRetrievalScore))
      (.googleSearchDynamicRetrievalScore
        builder
        (float (get arg :googleSearchDynamicRetrievalScore))))
    (.build builder)))

(defn to-edn
  [^RetrievalMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.googleSearchDynamicRetrievalScore arg))
                  (assoc :googleSearchDynamicRetrievalScore
                    (when (.isPresent (.googleSearchDynamicRetrievalScore arg))
                      (.get (.googleSearchDynamicRetrievalScore arg)))))]
      (global/strict! :gcp.genai.types/RetrievalMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Metadata related to the retrieval grounding source. This is part of the `GroundingMetadata`\nreturned when grounding is enabled.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RetrievalMetadata}
   [:googleSearchDynamicRetrievalScore
    {:optional true,
     :getter-doc
       "Optional. A score indicating how likely it is that a Google Search query could help answer the\nprompt. The score is in the range of `[0, 1]`. A score of 1 means the model is confident that a\nsearch will be helpful, and 0 means it is not. This score is populated only when Google Search\ngrounding and dynamic retrieval are enabled. The score is used to determine whether to trigger\na search.",
     :setter-doc
       "Setter for googleSearchDynamicRetrievalScore.\n\n<p>googleSearchDynamicRetrievalScore: Optional. A score indicating how likely it is that a\nGoogle Search query could help answer the prompt. The score is in the range of `[0, 1]`. A\nscore of 1 means the model is confident that a search will be helpful, and 0 means it is not.\nThis score is populated only when Google Search grounding and dynamic retrieval are enabled.\nThe score is used to determine whether to trigger a search."}
    :f32]])

(global/include-registry! "gcp.genai.types.RetrievalMetadata"
                          {:gcp.genai.types/RetrievalMetadata schema})