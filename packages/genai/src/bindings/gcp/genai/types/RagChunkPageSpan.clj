;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagChunkPageSpan
  {:doc
     "Represents where the chunk starts and ends in the document. This data type is not supported in\nGemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RagChunkPageSpan"
   :gcp.dev/certification
     {:base-seed 1797534473083
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534473083 :standard 1797534473084 :stress 1797534473085}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:54.017664143Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types RagChunkPageSpan RagChunkPageSpan$Builder]))

(declare from-edn to-edn)

(defn ^RagChunkPageSpan from-edn
  [arg]
  (global/strict! :gcp.genai.types/RagChunkPageSpan arg :from-edn)
  (let [builder (RagChunkPageSpan/builder)]
    (when (some? (get arg :firstPage))
      (.firstPage builder (int (get arg :firstPage))))
    (when (some? (get arg :lastPage))
      (.lastPage builder (int (get arg :lastPage))))
    (.build builder)))

(defn to-edn
  [^RagChunkPageSpan arg]
  {:post [(global/strict! :gcp.genai.types/RagChunkPageSpan % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.firstPage arg)) (assoc :firstPage
                                      (when (.isPresent (.firstPage arg))
                                        (.get (.firstPage arg))))
      (.isPresent (.lastPage arg)) (assoc :lastPage
                                     (when (.isPresent (.lastPage arg))
                                       (.get (.lastPage arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents where the chunk starts and ends in the document. This data type is not supported in\nGemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RagChunkPageSpan}
   [:firstPage
    {:optional true,
     :getter-doc
       "Page where chunk starts in the document. Inclusive. 1-indexed.",
     :setter-doc
       "Setter for firstPage.\n\n<p>firstPage: Page where chunk starts in the document. Inclusive. 1-indexed."}
    :i32]
   [:lastPage
    {:optional true,
     :getter-doc "Page where chunk ends in the document. Inclusive. 1-indexed.",
     :setter-doc
       "Setter for lastPage.\n\n<p>lastPage: Page where chunk ends in the document. Inclusive. 1-indexed."}
    :i32]])

(global/include-registry! "gcp.genai.types.RagChunkPageSpan"
                          {:gcp.genai.types/RagChunkPageSpan schema})