;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.DocumentProcessing
  {:doc
     "DocumentProcessing\n\n<p>How the model processes this document for understanding."
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn "com.google.genai.gaos.models.interactions.DocumentProcessing"
   :gcp.dev/certification
     {:base-seed 1798406221244
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406221244 :standard 1798406221245 :stress 1798406221246}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:17:03.675696762Z"}}
  (:require [gcp.genai.gaos.models.interactions.DocumentMediaProcessing :as
             DocumentMediaProcessing]
            [gcp.genai.gaos.models.interactions.DocumentProcessingEnum :as
             DocumentProcessingEnum]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions DocumentProcessing]))

(declare from-edn to-edn)

(defn ^DocumentProcessing from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/DocumentProcessing
                  arg
                  :from-edn)
  (cond (gcp.global/valid?
          :gcp.genai.gaos.models.interactions/DocumentMediaProcessing
          arg)
          (DocumentProcessing/of (DocumentMediaProcessing/from-edn arg))
        (and (map? arg)
             (contains? arg :value)
             (gcp.global/valid?
               :gcp.genai.gaos.models.interactions/DocumentMediaProcessing
               (get arg :value)))
          (DocumentProcessing/of (DocumentMediaProcessing/from-edn
                                   (get arg :value)))
        (gcp.global/valid?
          :gcp.genai.gaos.models.interactions/DocumentProcessingEnum
          arg)
          (DocumentProcessing/of (DocumentProcessingEnum/from-edn arg))
        (and (map? arg)
             (contains? arg :value)
             (gcp.global/valid?
               :gcp.genai.gaos.models.interactions/DocumentProcessingEnum
               (get arg :value)))
          (DocumentProcessing/of (DocumentProcessingEnum/from-edn (get arg
                                                                       :value)))
        true (ex-info
               "failed to match edn for static-factory cond body"
               {:arg arg,
                :key :gcp.genai.gaos.models.interactions/DocumentProcessing})))

(defn to-edn
  [^DocumentProcessing arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/DocumentProcessing
                          %
                          :to-edn)]}
  (when arg
    (cond (.isPresent (.documentMediaProcessing arg))
            {:value (when (.isPresent (.documentMediaProcessing arg))
                      (DocumentMediaProcessing/to-edn
                        (.get (.documentMediaProcessing arg))))}
          (.isPresent (.documentProcessingEnum arg))
            {:value (when (.isPresent (.documentProcessingEnum arg))
                      (DocumentProcessingEnum/to-edn
                        (.get (.documentProcessingEnum arg))))}
          :else (throw
                  (clojure.core/ex-info
                    "failed to match edn for static-factory cond body"
                    {:key
                       :gcp.genai.gaos.models.interactions/DocumentProcessing,
                     :arg arg})))))

(def schema
  [:or
   {:closed true,
    :doc
      "DocumentProcessing\n\n<p>How the model processes this document for understanding.",
    :gcp/category :static-factory,
    :gcp/key :gcp.genai.gaos.models.interactions/DocumentProcessing}
   :gcp.genai.gaos.models.interactions/DocumentMediaProcessing
   [:map {:closed true}
    [:value :gcp.genai.gaos.models.interactions/DocumentMediaProcessing]]
   :gcp.genai.gaos.models.interactions/DocumentProcessingEnum
   [:map {:closed true}
    [:value :gcp.genai.gaos.models.interactions/DocumentProcessingEnum]]])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.DocumentProcessing"
  {:gcp.genai.gaos.models.interactions/DocumentProcessing schema})