;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerationConfigRoutingConfigAutoRoutingMode
  {:doc
     "The configuration for automated routing. When automated routing is specified, the routing will be\ndetermined by the pretrained routing model and customer provided model routing preference. This\ndata type is not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.GenerationConfigRoutingConfigAutoRoutingMode"
   :gcp.dev/certification
     {:base-seed 1797599826288
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599826288 :standard 1797599826289 :stress 1797599826290}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:17:07.188563116Z"}}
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