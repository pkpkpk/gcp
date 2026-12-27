;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.DecisionInputContent
  {:doc nil
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.DecisionInputContent"
   :gcp.dev/certification
     {:base-seed 1798406232243
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406232243 :standard 1798406232244 :stress 1798406232245}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:17:14.742275921Z"}}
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