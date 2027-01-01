;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerationOutputConfig
  {:doc "Configuration for persisting output assets to external storage."
   :file-git-sha "eabd2d18516ba0584986932fad433fd0fa1c08dd"
   :fqcn "com.google.genai.types.GenerationOutputConfig"
   :gcp.dev/certification
     {:base-seed 1798637225543
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225543 :standard 1798637225544 :stress 1798637225545}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.546621557Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.outputUriPrefix arg))
                  (assoc :outputUriPrefix
                    (when (.isPresent (.outputUriPrefix arg))
                      (.get (.outputUriPrefix arg)))))]
      (global/strict! :gcp.genai.types/GenerationOutputConfig res :to-edn)
      res)))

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