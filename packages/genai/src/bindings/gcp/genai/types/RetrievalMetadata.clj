;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RetrievalMetadata
  {:doc
     "Metadata related to the retrieval grounding source. This is part of the `GroundingMetadata`\nreturned when grounding is enabled."
   :file-git-sha "cffb8e2fbe4e20be85bf0e65f049a60293133c25"
   :fqcn "com.google.genai.types.RetrievalMetadata"
   :gcp.dev/certification
     {:base-seed 1797599942230
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599942230 :standard 1797599942231 :stress 1797599942232}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:19:03.200785145Z"}}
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
  {:post [(global/strict! :gcp.genai.types/RetrievalMetadata % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.googleSearchDynamicRetrievalScore arg))
        (assoc :googleSearchDynamicRetrievalScore
          (when (.isPresent (.googleSearchDynamicRetrievalScore arg))
            (.get (.googleSearchDynamicRetrievalScore arg)))))))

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