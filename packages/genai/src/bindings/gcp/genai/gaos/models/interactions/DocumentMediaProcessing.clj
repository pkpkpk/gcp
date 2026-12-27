;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.DocumentMediaProcessing
  {:doc nil
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn "com.google.genai.gaos.models.interactions.DocumentMediaProcessing"
   :gcp.dev/certification
     {:base-seed 1798406217591
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406217591 :standard 1798406217592 :stress 1798406217593}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:17:00.030972408Z"}}
  (:require [gcp.genai.gaos.models.interactions.DocumentStaticMediaProcessing
             :as DocumentStaticMediaProcessing]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions DocumentMediaProcessing]))

(declare from-edn to-edn)

(defn ^DocumentMediaProcessing from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/DocumentMediaProcessing
                  arg
                  :from-edn)
  (if (gcp.global/valid?
        :gcp.genai.gaos.models.interactions/DocumentStaticMediaProcessing
        arg)
    (DocumentMediaProcessing/of (DocumentStaticMediaProcessing/from-edn arg))
    (DocumentMediaProcessing/of (DocumentStaticMediaProcessing/from-edn
                                  (get arg :value)))))

(defn to-edn
  [^DocumentMediaProcessing arg]
  {:post [(global/strict!
            :gcp.genai.gaos.models.interactions/DocumentMediaProcessing
            %
            :to-edn)]}
  (when arg
    (cond-> {}
      (.documentStaticMediaProcessing arg)
        (assoc :documentStaticMediaProcessing
          (when (.isPresent (.documentStaticMediaProcessing arg))
            (DocumentStaticMediaProcessing/to-edn
              (.get (.documentStaticMediaProcessing arg))))))))

(def schema
  [:or
   {:closed true,
    :doc nil,
    :gcp/category :static-factory,
    :gcp/key :gcp.genai.gaos.models.interactions/DocumentMediaProcessing}
   :gcp.genai.gaos.models.interactions/DocumentStaticMediaProcessing
   [:map {:closed true}
    [:documentStaticMediaProcessing
     :gcp.genai.gaos.models.interactions/DocumentStaticMediaProcessing]]])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.DocumentMediaProcessing"
  {:gcp.genai.gaos.models.interactions/DocumentMediaProcessing schema})