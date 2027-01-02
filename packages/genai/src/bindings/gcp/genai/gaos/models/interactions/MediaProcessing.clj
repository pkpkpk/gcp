;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.MediaProcessing
  {:file-git-sha "9d1baebb0960b2f6d914298b6035291bf89b6649"
   :fqcn "com.google.genai.gaos.models.interactions.MediaProcessing"
   :gcp.dev/certification
     {:base-seed 1798842850225
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842850225 :standard 1798842850226 :stress 1798842850227}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:10.232647892Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let when])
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
  (when arg
    (let [res (cond-> {}
                (.staticMediaProcessing arg)
                  (assoc :staticMediaProcessing
                    (when (.isPresent (.staticMediaProcessing arg))
                      (StaticMediaProcessing/to-edn
                        (.get (.staticMediaProcessing arg))))))]
      (global/strict! :gcp.genai.gaos.models.interactions/MediaProcessing
                      res
                      :to-edn)
      res)))

(def schema
  [:or
   {:closed true,
    :gcp/category :static-factory,
    :gcp/key :gcp.genai.gaos.models.interactions/MediaProcessing}
   :gcp.genai.gaos.models.interactions/StaticMediaProcessing
   [:map {:closed true}
    [:staticMediaProcessing
     :gcp.genai.gaos.models.interactions/StaticMediaProcessing]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.MediaProcessing"
                          {:gcp.genai.gaos.models.interactions/MediaProcessing
                             schema})