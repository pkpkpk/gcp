;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerationConfigRoutingConfigAutoRoutingMode
  {:doc
     "The configuration for automated routing. When automated routing is specified, the routing will be\ndetermined by the pretrained routing model and customer provided model routing preference. This\ndata type is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.GenerationConfigRoutingConfigAutoRoutingMode"
   :gcp.dev/certification
     {:base-seed 1798405661910
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405661910 :standard 1798405661911 :stress 1798405661912}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:07:44.441039907Z"}}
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
  {:post [(global/strict!
            :gcp.genai.types/GenerationConfigRoutingConfigAutoRoutingMode
            %
            :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.modelRoutingPreference arg))
        (assoc :modelRoutingPreference
          (when (.isPresent (.modelRoutingPreference arg))
            (ModelRoutingPreference/to-edn (.get (.modelRoutingPreference
                                                   arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "The configuration for automated routing. When automated routing is specified, the routing will be\ndetermined by the pretrained routing model and customer provided model routing preference. This\ndata type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerationConfigRoutingConfigAutoRoutingMode}
   [:modelRoutingPreference
    {:optional true,
     :getter-doc "The model routing preference.",
     :setter-doc
       "Setter for modelRoutingPreference.\n\n<p>modelRoutingPreference: The model routing preference."}
    :gcp.genai.types/ModelRoutingPreference]])

(global/include-registry!
  "gcp.genai.types.GenerationConfigRoutingConfigAutoRoutingMode"
  {:gcp.genai.types/GenerationConfigRoutingConfigAutoRoutingMode schema})