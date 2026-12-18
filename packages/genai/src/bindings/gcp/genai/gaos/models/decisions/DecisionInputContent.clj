;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.DecisionInputContent
  {:doc nil
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.DecisionInputContent"
   :gcp.dev/certification
     {:base-seed 1797598569442
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598569442 :standard 1797598569443 :stress 1797598569444}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:56:10.374366280Z"}}
  (:require [gcp.genai.gaos.models.interactions.AudioContent :as AudioContent]
            [gcp.genai.gaos.models.interactions.DocumentContent :as
             DocumentContent]
            [gcp.genai.gaos.models.interactions.ImageContent :as ImageContent]
            [gcp.genai.gaos.models.interactions.TextContent :as TextContent]
            [gcp.genai.gaos.models.interactions.VideoContent :as VideoContent]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions DecisionInputContent]))

(declare from-edn to-edn)

(defn ^DecisionInputContent from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/DecisionInputContent
                  arg
                  :from-edn)
  (case (get arg :type)
    "video" (VideoContent/from-edn arg)
    "text" (TextContent/from-edn arg)
    "image" (ImageContent/from-edn arg)
    "document" (DocumentContent/from-edn arg)
    "audio" (AudioContent/from-edn arg)))

(defn to-edn
  [^DecisionInputContent arg]
  {:post [(global/strict! :gcp.genai.gaos.models.decisions/DecisionInputContent
                          %
                          :to-edn)]}
  (when arg
    (case (.type arg)
      "video" (VideoContent/to-edn arg)
      "text" (TextContent/to-edn arg)
      "image" (ImageContent/to-edn arg)
      "document" (DocumentContent/to-edn arg)
      "audio" (AudioContent/to-edn arg))))

(def schema
  [:or
   {:closed true,
    :doc nil,
    :gcp/category :union-abstract,
    :gcp/key :gcp.genai.gaos.models.decisions/DecisionInputContent}
   :gcp.genai.gaos.models.interactions/VideoContent
   :gcp.genai.gaos.models.interactions/TextContent
   :gcp.genai.gaos.models.interactions/ImageContent
   :gcp.genai.gaos.models.interactions/DocumentContent
   :gcp.genai.gaos.models.interactions/AudioContent])

(global/include-registry! "gcp.genai.gaos.models.decisions.DecisionInputContent"
                          {:gcp.genai.gaos.models.decisions/DecisionInputContent
                             schema})