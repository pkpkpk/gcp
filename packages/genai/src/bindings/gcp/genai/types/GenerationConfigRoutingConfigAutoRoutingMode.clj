;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerationConfigRoutingConfigAutoRoutingMode
  {:doc
     "The configuration for automated routing. When automated routing is specified, the routing will be\ndetermined by the pretrained routing model and customer provided model routing preference. This\ndata type is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.GenerationConfigRoutingConfigAutoRoutingMode"
   :gcp.dev/certification
     {:base-seed 1798842844705
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842844705 :standard 1798842844706 :stress 1798842844707}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:04.709813677Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.ModelRoutingPreference :as ModelRoutingPreference]
            [gcp.global :as global])
  (:import [com.google.genai.types GenerationConfigRoutingConfigAutoRoutingMode
            GenerationConfigRoutingConfigAutoRoutingMode$Builder]))

(declare from-edn to-edn)

(defn ^GenerationConfigRoutingConfigAutoRoutingMode from-edn
  [arg]
  (global/strict! :gcp.genai.types/GenerationConfigRoutingConfigAutoRoutingMode
                  arg
                  :from-edn)
  (let [builder (GenerationConfigRoutingConfigAutoRoutingMode/builder)]
    (when (some? (get arg :modelRoutingPreference))
      (.modelRoutingPreference builder
                               (ModelRoutingPreference/from-edn
                                 (get arg :modelRoutingPreference))))
    (.build builder)))

(defn to-edn
  [^GenerationConfigRoutingConfigAutoRoutingMode arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.modelRoutingPreference arg))
                  (assoc :modelRoutingPreference
                    (when (.isPresent (.modelRoutingPreference arg))
                      (ModelRoutingPreference/to-edn
                        (.get (.modelRoutingPreference arg))))))]
      (global/strict!
        :gcp.genai.types/GenerationConfigRoutingConfigAutoRoutingMode
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The configuration for automated routing. When automated routing is specified, the routing will be\ndetermined by the pretrained routing model and customer provided model routing preference. This\ndata type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerationConfigRoutingConfigAutoRoutingMode}
   [:modelRoutingPreference
    {:optional true,
     :doc
       "Setter for modelRoutingPreference.\n\nmodelRoutingPreference: The model routing preference."}
    :gcp.genai.types/ModelRoutingPreference]])

(global/include-registry!
  "gcp.genai.types.GenerationConfigRoutingConfigAutoRoutingMode"
  {:gcp.genai.types/GenerationConfigRoutingConfigAutoRoutingMode schema})