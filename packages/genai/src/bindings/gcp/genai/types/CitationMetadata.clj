;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.CitationMetadata
  {:doc "Citation information when the model quotes another source."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.CitationMetadata"
   :gcp.dev/certification
     {:base-seed 1798637230450
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637230450 :standard 1798637230451 :stress 1798637230452}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:10.456563440Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.genai.types.Citation :as Citation]
            [gcp.global :as global])
  (:import [com.google.genai.types CitationMetadata CitationMetadata$Builder]))

(declare from-edn to-edn)

(defn ^CitationMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/CitationMetadata arg :from-edn)
  (let [builder (CitationMetadata/builder)]
    (when (seq (get arg :citations))
      (.citations builder (mapv Citation/from-edn (get arg :citations))))
    (.build builder)))

(defn to-edn
  [^CitationMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.citations arg))
                  (assoc :citations
                    (when (.isPresent (.citations arg))
                      (mapv Citation/to-edn (.get (.citations arg))))))]
      (global/strict! :gcp.genai.types/CitationMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Citation information when the model quotes another source.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/CitationMetadata}
   [:citations
    {:optional true,
     :getter-doc
       "Contains citation information when the model directly quotes, at length, from another source.\nCan include traditional websites and code repositories.",
     :setter-doc
       "Setter for citations.\n\n<p>citations: Contains citation information when the model directly quotes, at length, from\nanother source. Can include traditional websites and code repositories."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/Citation]]])

(global/include-registry! "gcp.genai.types.CitationMetadata"
                          {:gcp.genai.types/CitationMetadata schema})