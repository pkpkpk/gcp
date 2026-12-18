;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RecontextImageResponse
  {:doc "The output images response."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RecontextImageResponse"
   :gcp.dev/certification
     {:base-seed 1797600234492
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600234492 :standard 1797600234493 :stress 1797600234494}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:23:55.538611618Z"}}
  (:require [gcp.genai.types.GeneratedImage :as GeneratedImage]
            [gcp.global :as global])
  (:import [com.google.genai.types RecontextImageResponse
            RecontextImageResponse$Builder]))

(declare from-edn to-edn)

(defn ^RecontextImageResponse from-edn
  [arg]
  (global/strict! :gcp.genai.types/RecontextImageResponse arg :from-edn)
  (let [builder (RecontextImageResponse/builder)]
    (when (seq (get arg :generatedImages))
      (.generatedImages builder
                        (mapv GeneratedImage/from-edn
                          (get arg :generatedImages))))
    (.build builder)))

(defn to-edn
  [^RecontextImageResponse arg]
  {:post [(global/strict! :gcp.genai.types/RecontextImageResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.generatedImages arg))
        (assoc :generatedImages
          (when (.isPresent (.generatedImages arg))
            (mapv GeneratedImage/to-edn (.get (.generatedImages arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "The output images response.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RecontextImageResponse}
   [:generatedImages
    {:optional true,
     :getter-doc "List of generated images.",
     :setter-doc
       "Setter for generatedImages.\n\n<p>generatedImages: List of generated images."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/GeneratedImage]]])

(global/include-registry! "gcp.genai.types.RecontextImageResponse"
                          {:gcp.genai.types/RecontextImageResponse schema})