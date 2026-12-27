;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.AudioMediaProcessing
  {:doc nil
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn "com.google.genai.gaos.models.interactions.AudioMediaProcessing"
   :gcp.dev/certification
     {:base-seed 1798405599257
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405599257 :standard 1798405599258 :stress 1798405599259}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:06:41.438490706Z"}}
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
  {:post [(global/strict!
            :gcp.genai.gaos.models.interactions/AudioMediaProcessing
            %
            :to-edn)]}
  (when arg
    (cond-> {}
      (.audioStaticMediaProcessing arg)
        (assoc :audioStaticMediaProcessing
          (when (.isPresent (.audioStaticMediaProcessing arg))
            (AudioStaticMediaProcessing/to-edn
              (.get (.audioStaticMediaProcessing arg))))))))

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