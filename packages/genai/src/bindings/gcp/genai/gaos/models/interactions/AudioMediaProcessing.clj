;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.AudioMediaProcessing
  {:doc nil
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn "com.google.genai.gaos.models.interactions.AudioMediaProcessing"
   :gcp.dev/certification
     {:base-seed 1798637224693
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637224693 :standard 1798637224694 :stress 1798637224695}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:04.699686146Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let when])
  (:require [gcp.genai.gaos.models.interactions.AudioStaticMediaProcessing :as
             AudioStaticMediaProcessing]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions AudioMediaProcessing]))

(declare from-edn to-edn)

(defn ^AudioMediaProcessing from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/AudioMediaProcessing
                  arg
                  :from-edn)
  (if (gcp.global/valid?
        :gcp.genai.gaos.models.interactions/AudioStaticMediaProcessing
        arg)
    (AudioMediaProcessing/of (AudioStaticMediaProcessing/from-edn arg))
    (AudioMediaProcessing/of (AudioStaticMediaProcessing/from-edn
                               (get arg :value)))))

(defn to-edn
  [^AudioMediaProcessing arg]
  (when arg
    (let [res (cond-> {}
                (.audioStaticMediaProcessing arg)
                  (assoc :audioStaticMediaProcessing
                    (when (.isPresent (.audioStaticMediaProcessing arg))
                      (AudioStaticMediaProcessing/to-edn
                        (.get (.audioStaticMediaProcessing arg))))))]
      (global/strict! :gcp.genai.gaos.models.interactions/AudioMediaProcessing
                      res
                      :to-edn)
      res)))

(def schema
  [:or
   {:closed true,
    :doc nil,
    :gcp/category :static-factory,
    :gcp/key :gcp.genai.gaos.models.interactions/AudioMediaProcessing}
   :gcp.genai.gaos.models.interactions/AudioStaticMediaProcessing
   [:map {:closed true}
    [:audioStaticMediaProcessing
     :gcp.genai.gaos.models.interactions/AudioStaticMediaProcessing]]])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.AudioMediaProcessing"
  {:gcp.genai.gaos.models.interactions/AudioMediaProcessing schema})