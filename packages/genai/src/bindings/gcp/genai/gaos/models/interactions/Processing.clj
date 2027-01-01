;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.Processing
  {:doc "Processing\n\n<p>How the model processes this video for understanding."
   :file-git-sha "9d1baebb0960b2f6d914298b6035291bf89b6649"
   :fqcn "com.google.genai.gaos.models.interactions.Processing"
   :gcp.dev/certification
     {:base-seed 1798637230023
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637230023 :standard 1798637230024 :stress 1798637230025}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:10.034533778Z"}}
  (:refer-clojure :only
                  [and cond contains? declare defn ex-info get let map? when])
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
  (when arg
    (let [res (cond (.isPresent (.mediaProcessing arg))
                      {:value (when (.isPresent (.mediaProcessing arg))
                                (MediaProcessing/to-edn (.get (.mediaProcessing
                                                                arg))))}
                    (.isPresent (.processingEnum arg))
                      {:value (when (.isPresent (.processingEnum arg))
                                (ProcessingEnum/to-edn (.get (.processingEnum
                                                               arg))))}
                    :else (throw
                            (clojure.core/ex-info
                              "failed to match edn for static-factory cond body"
                              {:key
                                 :gcp.genai.gaos.models.interactions/Processing,
                               :arg arg})))]
      (global/strict! :gcp.genai.gaos.models.interactions/Processing
                      res
                      :to-edn)
      res)))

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