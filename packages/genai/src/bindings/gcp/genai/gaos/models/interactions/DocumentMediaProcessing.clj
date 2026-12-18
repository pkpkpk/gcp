;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.DocumentMediaProcessing
  {:doc nil
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn "com.google.genai.gaos.models.interactions.DocumentMediaProcessing"
   :gcp.dev/certification
     {:base-seed 1797598558380
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598558380 :standard 1797598558381 :stress 1797598558382}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:59.298248131Z"}}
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