;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.Processing
  {:doc "Processing\n\n<p>How the model processes this video for understanding."
   :file-git-sha "9d1baebb0960b2f6d914298b6035291bf89b6649"
   :fqcn "com.google.genai.gaos.models.interactions.Processing"
   :gcp.dev/certification
     {:base-seed 1797598488275
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598488275 :standard 1797598488276 :stress 1797598488277}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:49.173043957Z"}}
  (:require
    [gcp.genai.gaos.models.interactions.MediaProcessing :as MediaProcessing]
    [gcp.genai.gaos.models.interactions.ProcessingEnum :as ProcessingEnum]
    [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions Processing]))

(declare from-edn to-edn)

(defn ^Processing from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/Processing arg :from-edn)
  (cond
    (gcp.global/valid? :gcp.genai.gaos.models.interactions/MediaProcessing arg)
      (Processing/of (MediaProcessing/from-edn arg))
    (and (map? arg)
         (contains? arg :value)
         (gcp.global/valid? :gcp.genai.gaos.models.interactions/MediaProcessing
                            (get arg :value)))
      (Processing/of (MediaProcessing/from-edn (get arg :value)))
    (gcp.global/valid? :gcp.genai.gaos.models.interactions/ProcessingEnum arg)
      (Processing/of (ProcessingEnum/from-edn arg))
    (and (map? arg)
         (contains? arg :value)
         (gcp.global/valid? :gcp.genai.gaos.models.interactions/ProcessingEnum
                            (get arg :value)))
      (Processing/of (ProcessingEnum/from-edn (get arg :value)))
    true (ex-info "failed to match edn for static-factory cond body"
                  {:arg arg,
                   :key :gcp.genai.gaos.models.interactions/Processing})))

(defn to-edn
  [^Processing arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/Processing
                          %
                          :to-edn)]}
  (when arg
    (cond (.isPresent (.mediaProcessing arg))
            {:value (when (.isPresent (.mediaProcessing arg))
                      (MediaProcessing/to-edn (.get (.mediaProcessing arg))))}
          (.isPresent (.processingEnum arg))
            {:value (when (.isPresent (.processingEnum arg))
                      (ProcessingEnum/to-edn (.get (.processingEnum arg))))}
          :else (throw (clojure.core/ex-info
                         "failed to match edn for static-factory cond body"
                         {:key :gcp.genai.gaos.models.interactions/Processing,
                          :arg arg})))))

(def schema
  [:or
   {:closed true,
    :doc
      "Processing\n\n<p>How the model processes this video for understanding.",
    :gcp/category :static-factory,
    :gcp/key :gcp.genai.gaos.models.interactions/Processing}
   :gcp.genai.gaos.models.interactions/MediaProcessing
   [:map {:closed true}
    [:value :gcp.genai.gaos.models.interactions/MediaProcessing]]
   :gcp.genai.gaos.models.interactions/ProcessingEnum
   [:map {:closed true}
    [:value :gcp.genai.gaos.models.interactions/ProcessingEnum]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.Processing"
                          {:gcp.genai.gaos.models.interactions/Processing
                             schema})