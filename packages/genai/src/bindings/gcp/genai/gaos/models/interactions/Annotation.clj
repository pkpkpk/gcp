;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.Annotation
  {:doc "Annotation\n\n<p>Citation information for model-generated content."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.Annotation"
   :gcp.dev/certification
     {:base-seed 1797598457297
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598457297 :standard 1797598457298 :stress 1797598457299}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:18.159471844Z"}}
  (:require [gcp.genai.gaos.models.interactions.FileCitation :as FileCitation]
            [gcp.genai.gaos.models.interactions.PlaceCitation :as PlaceCitation]
            [gcp.genai.gaos.models.interactions.SpeechAnnotation :as
             SpeechAnnotation]
            [gcp.genai.gaos.models.interactions.URLCitation :as URLCitation]
            [gcp.genai.gaos.models.interactions.WordInfo :as WordInfo]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions Annotation]))

(declare from-edn to-edn)

(defn ^Annotation from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/Annotation arg :from-edn)
  (case (get arg :type)
    "word_info" (WordInfo/from-edn arg)
    "url_citation" (URLCitation/from-edn arg)
    "file_citation" (FileCitation/from-edn arg)
    "place_citation" (PlaceCitation/from-edn arg)
    "speech_metadata" (SpeechAnnotation/from-edn arg)))

(defn to-edn
  [^Annotation arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/Annotation
                          %
                          :to-edn)]}
  (when arg
    (case (.type arg)
      "word_info" (WordInfo/to-edn arg)
      "url_citation" (URLCitation/to-edn arg)
      "file_citation" (FileCitation/to-edn arg)
      "place_citation" (PlaceCitation/to-edn arg)
      "speech_metadata" (SpeechAnnotation/to-edn arg))))

(def schema
  [:or
   {:closed true,
    :doc "Annotation\n\n<p>Citation information for model-generated content.",
    :gcp/category :union-abstract,
    :gcp/key :gcp.genai.gaos.models.interactions/Annotation}
   :gcp.genai.gaos.models.interactions/WordInfo
   :gcp.genai.gaos.models.interactions/URLCitation
   :gcp.genai.gaos.models.interactions/FileCitation
   :gcp.genai.gaos.models.interactions/PlaceCitation
   :gcp.genai.gaos.models.interactions/SpeechAnnotation])

(global/include-registry! "gcp.genai.gaos.models.interactions.Annotation"
                          {:gcp.genai.gaos.models.interactions/Annotation
                             schema})