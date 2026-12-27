;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VertexRagStoreRagResource
  {:doc
     "The definition of the Rag resource. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VertexRagStoreRagResource"
   :gcp.dev/certification
     {:base-seed 1798405305331
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405305331 :standard 1798405305332 :stress 1798405305333}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:01:47.476008999Z"}}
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
    (cond-> {}
      (.isPresent (.ragCorpus arg)) (assoc :ragCorpus
                                      (when (.isPresent (.ragCorpus arg))
                                        (.get (.ragCorpus arg))))
      (.isPresent (.ragFileIds arg)) (assoc :ragFileIds
                                       (when (.isPresent (.ragFileIds arg))
                                         (seq (.get (.ragFileIds arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "The definition of the Rag resource. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VertexRagStoreRagResource}
   [:ragCorpus
    {:optional true,
     :getter-doc
       "Optional. RagCorpora resource name. Format:\n`projects/{project}/locations/{location}/ragCorpora/{rag_corpus}`",
     :setter-doc
       "Setter for ragCorpus.\n\n<p>ragCorpus: Optional. RagCorpora resource name. Format:\n`projects/{project}/locations/{location}/ragCorpora/{rag_corpus}`"}
    [:string {:min 1, :gen/max 1}]]
   [:ragFileIds
    {:optional true,
     :getter-doc
       "Optional. rag_file_id. The files should be in the same rag_corpus set in rag_corpus field.",
     :setter-doc
       "Setter for ragFileIds.\n\n<p>ragFileIds: Optional. rag_file_id. The files should be in the same rag_corpus set in\nrag_corpus field."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.types.VertexRagStoreRagResource"
                          {:gcp.genai.types/VertexRagStoreRagResource schema})