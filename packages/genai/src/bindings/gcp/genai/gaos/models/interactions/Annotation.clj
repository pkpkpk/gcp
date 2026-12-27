;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.Annotation
  {:doc "Annotation\n\n<p>Citation information for model-generated content."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.Annotation"
   :gcp.dev/certification
     {:base-seed 1798405359642
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405359642 :standard 1798405359643 :stress 1798405359644}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:02:41.899492368Z"}}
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