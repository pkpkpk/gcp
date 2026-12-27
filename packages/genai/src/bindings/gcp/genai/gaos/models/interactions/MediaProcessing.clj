;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.MediaProcessing
  {:doc nil
   :file-git-sha "9d1baebb0960b2f6d914298b6035291bf89b6649"
   :fqcn "com.google.genai.gaos.models.interactions.MediaProcessing"
   :gcp.dev/certification
     {:base-seed 1798405915337
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405915337 :standard 1798405915338 :stress 1798405915339}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:11:57.569527763Z"}}
  (:require [gcp.genai.gaos.models.interactions.StaticMediaProcessing :as
             StaticMediaProcessing]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions MediaProcessing]))

(declare from-edn to-edn)

(defn ^MediaProcessing from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/MediaProcessing
                  arg
                  :from-edn)
  (if (gcp.global/valid?
        :gcp.genai.gaos.models.interactions/StaticMediaProcessing
        arg)
    (MediaProcessing/of (StaticMediaProcessing/from-edn arg))
    (MediaProcessing/of (StaticMediaProcessing/from-edn (get arg :value)))))

(defn to-edn
  [^MediaProcessing arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/MediaProcessing
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.staticMediaProcessing arg)
        (assoc :staticMediaProcessing
          (when (.isPresent (.staticMediaProcessing arg))
            (StaticMediaProcessing/to-edn (.get (.staticMediaProcessing
                                                  arg))))))))

(def schema
  [:or
   {:closed true,
    :doc nil,
    :gcp/category :static-factory,
    :gcp/key :gcp.genai.gaos.models.interactions/MediaProcessing}
   :gcp.genai.gaos.models.interactions/StaticMediaProcessing
   [:map {:closed true}
    [:staticMediaProcessing
     :gcp.genai.gaos.models.interactions/StaticMediaProcessing]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.MediaProcessing"
                          {:gcp.genai.gaos.models.interactions/MediaProcessing
                             schema})