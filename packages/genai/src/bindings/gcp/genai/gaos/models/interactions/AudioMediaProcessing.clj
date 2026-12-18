;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.AudioMediaProcessing
  {:doc nil
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn "com.google.genai.gaos.models.interactions.AudioMediaProcessing"
   :gcp.dev/certification
     {:base-seed 1797598460886
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598460886 :standard 1797598460887 :stress 1797598460888}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:21.718458844Z"}}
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