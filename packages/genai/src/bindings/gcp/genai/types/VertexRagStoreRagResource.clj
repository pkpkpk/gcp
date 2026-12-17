;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VertexRagStoreRagResource
  {:doc
     "The definition of the Rag resource. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VertexRagStoreRagResource"
   :gcp.dev/certification
     {:base-seed 1797517261221
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797517261221 :standard 1797517261222 :stress 1797517261223}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T14:21:01.992711220Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types VertexRagStoreRagResource
            VertexRagStoreRagResource$Builder]))

(declare from-edn to-edn)

(defn ^VertexRagStoreRagResource from-edn
  [arg]
  (global/strict! :gcp.genai.types/VertexRagStoreRagResource arg :from-edn)
  (let [builder (VertexRagStoreRagResource/builder)]
    (when (some? (get arg :ragCorpus))
      (.ragCorpus builder (get arg :ragCorpus)))
    (when (seq (get arg :ragFileIds))
      (.ragFileIds builder (seq (get arg :ragFileIds))))
    (.build builder)))

(defn to-edn
  [^VertexRagStoreRagResource arg]
  {:post
     [(global/strict! :gcp.genai.types/VertexRagStoreRagResource % :to-edn)]}
  (when arg
    (cond-> {:ragCorpus (when (.isPresent (.ragCorpus arg))
                          (.get (.ragCorpus arg))),
             :ragFileIds (when (.isPresent (.ragFileIds arg))
                           (seq (.get (.ragFileIds arg))))})))

(def schema
  [:map
   {:closed true,
    :doc
      "The definition of the Rag resource. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VertexRagStoreRagResource}
   [:ragCorpus
    {:getter-doc
       "Optional. RagCorpora resource name. Format:\n`projects/{project}/locations/{location}/ragCorpora/{rag_corpus}`",
     :setter-doc
       "Setter for ragCorpus.\n\n<p>ragCorpus: Optional. RagCorpora resource name. Format:\n`projects/{project}/locations/{location}/ragCorpora/{rag_corpus}`"}
    [:string {:min 1, :gen/max 1}]]
   [:ragFileIds
    {:getter-doc
       "Optional. rag_file_id. The files should be in the same rag_corpus set in rag_corpus field.",
     :setter-doc
       "Setter for ragFileIds.\n\n<p>ragFileIds: Optional. rag_file_id. The files should be in the same rag_corpus set in\nrag_corpus field."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.types.VertexRagStoreRagResource"
                          {:gcp.genai.types/VertexRagStoreRagResource schema})