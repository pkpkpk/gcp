;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.Annotation
  {:doc "Annotation\n\n<p>Citation information for model-generated content."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.Annotation"
   :gcp.dev/certification
     {:base-seed 1798637220635
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220635 :standard 1798637220636 :stress 1798637220637}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.647249719Z"}}
  (:refer-clojure :only [case declare defn get let when])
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
  (when arg
    (let [res (case (.type arg)
                "word_info" (WordInfo/to-edn arg)
                "url_citation" (URLCitation/to-edn arg)
                "file_citation" (FileCitation/to-edn arg)
                "place_citation" (PlaceCitation/to-edn arg)
                "speech_metadata" (SpeechAnnotation/to-edn arg))]
      (global/strict! :gcp.genai.gaos.models.interactions/Annotation
                      res
                      :to-edn)
      res)))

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