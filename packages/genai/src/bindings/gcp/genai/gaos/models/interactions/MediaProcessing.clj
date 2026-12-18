;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.MediaProcessing
  {:doc nil
   :file-git-sha "9d1baebb0960b2f6d914298b6035291bf89b6649"
   :fqcn "com.google.genai.gaos.models.interactions.MediaProcessing"
   :gcp.dev/certification
     {:base-seed 1797598482909
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598482909 :standard 1797598482910 :stress 1797598482911}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:43.795255377Z"}}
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