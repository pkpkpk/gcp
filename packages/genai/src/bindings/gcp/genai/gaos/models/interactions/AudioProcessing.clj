;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.AudioProcessing
  {:doc
     "AudioProcessing\n\n<p>How the model processes this audio for understanding."
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn "com.google.genai.gaos.models.interactions.AudioProcessing"
   :gcp.dev/certification
     {:base-seed 1797598536829
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598536829 :standard 1797598536830 :stress 1797598536831}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:37.705009011Z"}}
  (:require [gcp.genai.gaos.models.interactions.AudioMediaProcessing :as
             AudioMediaProcessing]
            [gcp.genai.gaos.models.interactions.AudioProcessingEnum :as
             AudioProcessingEnum]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions AudioProcessing]))

(declare from-edn to-edn)

(defn ^AudioProcessing from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/AudioProcessing
                  arg
                  :from-edn)
  (cond
    (gcp.global/valid? :gcp.genai.gaos.models.interactions/AudioMediaProcessing
                       arg)
      (AudioProcessing/of (AudioMediaProcessing/from-edn arg))
    (and (map? arg)
         (contains? arg :value)
         (gcp.global/valid?
           :gcp.genai.gaos.models.interactions/AudioMediaProcessing
           (get arg :value)))
      (AudioProcessing/of (AudioMediaProcessing/from-edn (get arg :value)))
    (gcp.global/valid? :gcp.genai.gaos.models.interactions/AudioProcessingEnum
                       arg)
      (AudioProcessing/of (AudioProcessingEnum/from-edn arg))
    (and (map? arg)
         (contains? arg :value)
         (gcp.global/valid?
           :gcp.genai.gaos.models.interactions/AudioProcessingEnum
           (get arg :value)))
      (AudioProcessing/of (AudioProcessingEnum/from-edn (get arg :value)))
    true (ex-info "failed to match edn for static-factory cond body"
                  {:arg arg,
                   :key :gcp.genai.gaos.models.interactions/AudioProcessing})))

(defn to-edn
  [^AudioProcessing arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/AudioProcessing
                          %
                          :to-edn)]}
  (when arg
    (cond (.isPresent (.audioMediaProcessing arg))
            {:value (when (.isPresent (.audioMediaProcessing arg))
                      (AudioMediaProcessing/to-edn (.get (.audioMediaProcessing
                                                           arg))))}
          (.isPresent (.audioProcessingEnum arg))
            {:value (when (.isPresent (.audioProcessingEnum arg))
                      (AudioProcessingEnum/to-edn (.get (.audioProcessingEnum
                                                          arg))))}
          :else (throw (clojure.core/ex-info
                         "failed to match edn for static-factory cond body"
                         {:key
                            :gcp.genai.gaos.models.interactions/AudioProcessing,
                          :arg arg})))))

(def schema
  [:or
   {:closed true,
    :doc
      "AudioProcessing\n\n<p>How the model processes this audio for understanding.",
    :gcp/category :static-factory,
    :gcp/key :gcp.genai.gaos.models.interactions/AudioProcessing}
   :gcp.genai.gaos.models.interactions/AudioMediaProcessing
   [:map {:closed true}
    [:value :gcp.genai.gaos.models.interactions/AudioMediaProcessing]]
   :gcp.genai.gaos.models.interactions/AudioProcessingEnum
   [:map {:closed true}
    [:value :gcp.genai.gaos.models.interactions/AudioProcessingEnum]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.AudioProcessing"
                          {:gcp.genai.gaos.models.interactions/AudioProcessing
                             schema})