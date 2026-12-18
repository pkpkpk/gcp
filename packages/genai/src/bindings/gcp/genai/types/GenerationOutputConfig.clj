;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerationOutputConfig
  {:doc "Configuration for persisting output assets to external storage."
   :file-git-sha "eabd2d18516ba0584986932fad433fd0fa1c08dd"
   :fqcn "com.google.genai.types.GenerationOutputConfig"
   :gcp.dev/certification
     {:base-seed 1797534415498
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534415498 :standard 1797534415499 :stress 1797534415500}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:56.394239868Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types GenerationOutputConfig
            GenerationOutputConfig$Builder]))

(declare from-edn to-edn)

(defn ^GenerationOutputConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/GenerationOutputConfig arg :from-edn)
  (let [builder (GenerationOutputConfig/builder)]
    (when (some? (get arg :outputUriPrefix))
      (.outputUriPrefix builder (get arg :outputUriPrefix)))
    (.build builder)))

(defn to-edn
  [^GenerationOutputConfig arg]
  {:post [(global/strict! :gcp.genai.types/GenerationOutputConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.outputUriPrefix arg)) (assoc :outputUriPrefix
                                            (when (.isPresent (.outputUriPrefix
                                                                arg))
                                              (.get (.outputUriPrefix arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for persisting output assets to external storage.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerationOutputConfig}
   [:outputUriPrefix
    {:optional true,
     :getter-doc
       "Optional. The Cloud Storage URI prefix or directory where generated media assets should be\nwritten (e.g. \"gs://my-bucket/prefix/\"). Supported URI schemes: \"gs://\". When set, media bytes\nare written directly to this location and returned as FileData with a file_uri instead of raw\ninline bytes.",
     :setter-doc
       "Setter for outputUriPrefix.\n\n<p>outputUriPrefix: Optional. The Cloud Storage URI prefix or directory where generated media\nassets should be written (e.g. \"gs://my-bucket/prefix/\"). Supported URI schemes: \"gs://\".\nWhen set, media bytes are written directly to this location and returned as FileData with a\nfile_uri instead of raw inline bytes."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.GenerationOutputConfig"
                          {:gcp.genai.types/GenerationOutputConfig schema})