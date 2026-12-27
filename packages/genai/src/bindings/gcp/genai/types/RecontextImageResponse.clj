;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RecontextImageResponse
  {:doc "The output images response."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RecontextImageResponse"
   :gcp.dev/certification
     {:base-seed 1798406487036
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406487036 :standard 1798406487037 :stress 1798406487038}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:21:29.439464140Z"}}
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