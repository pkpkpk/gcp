;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.DocumentMediaProcessing
  {:doc nil
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn "com.google.genai.gaos.models.interactions.DocumentMediaProcessing"
   :gcp.dev/certification
     {:base-seed 1798637238892
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238892 :standard 1798637238893 :stress 1798637238894}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.902020225Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let when])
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
  (when arg
    (let [res (cond-> {}
                (.documentStaticMediaProcessing arg)
                  (assoc :documentStaticMediaProcessing
                    (when (.isPresent (.documentStaticMediaProcessing arg))
                      (DocumentStaticMediaProcessing/to-edn
                        (.get (.documentStaticMediaProcessing arg))))))]
      (global/strict!
        :gcp.genai.gaos.models.interactions/DocumentMediaProcessing
        res
        :to-edn)
      res)))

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