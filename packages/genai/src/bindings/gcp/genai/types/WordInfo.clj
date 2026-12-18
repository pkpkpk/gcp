;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.WordInfo
  {:doc "Information about a single recognized word."
   :file-git-sha "19c39fc2f01ecca870e7ddc0940c6fc8ce2cbabd"
   :fqcn "com.google.genai.types.WordInfo"
   :gcp.dev/certification
     {:base-seed 1797534318767
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534318767 :standard 1797534318768 :stress 1797534318769}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:05:19.669204415Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types WordInfo WordInfo$Builder]))

(declare from-edn to-edn)

(defn ^WordInfo from-edn
  [arg]
  (global/strict! :gcp.genai.types/WordInfo arg :from-edn)
  (let [builder (WordInfo/builder)]
    (when (some? (get arg :endOffset))
      (.endOffset builder (get arg :endOffset)))
    (when (some? (get arg :startOffset))
      (.startOffset builder (get arg :startOffset)))
    (when (some? (get arg :word)) (.word builder (get arg :word)))
    (.build builder)))

(defn to-edn
  [^WordInfo arg]
  {:post [(global/strict! :gcp.genai.types/WordInfo % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.endOffset arg)) (assoc :endOffset
                                      (when (.isPresent (.endOffset arg))
                                        (.get (.endOffset arg))))
      (.isPresent (.startOffset arg)) (assoc :startOffset
                                        (when (.isPresent (.startOffset arg))
                                          (.get (.startOffset arg))))
      (.isPresent (.word arg))
        (assoc :word (when (.isPresent (.word arg)) (.get (.word arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Information about a single recognized word.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/WordInfo}
   [:endOffset
    {:optional true,
     :getter-doc
       "End offset in time of the word relative to the start of the audio.",
     :setter-doc
       "Setter for endOffset.\n\n<p>endOffset: End offset in time of the word relative to the start of the audio."}
    [:string {:min 1, :gen/max 1}]]
   [:startOffset
    {:optional true,
     :getter-doc
       "Start offset in time of the word relative to the start of the audio.",
     :setter-doc
       "Setter for startOffset.\n\n<p>startOffset: Start offset in time of the word relative to the start of the audio."}
    [:string {:min 1, :gen/max 1}]]
   [:word
    {:optional true,
     :getter-doc "Transcript of the word.",
     :setter-doc "Setter for word.\n\n<p>word: Transcript of the word."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.WordInfo"
                          {:gcp.genai.types/WordInfo schema})