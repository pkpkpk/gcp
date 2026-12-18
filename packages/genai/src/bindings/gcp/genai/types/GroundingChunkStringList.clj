;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingChunkStringList
  {:doc
     "A list of string values. This data type is not supported in Gemini platform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.GroundingChunkStringList"
   :gcp.dev/certification
     {:base-seed 1797599922896
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599922896 :standard 1797599922897 :stress 1797599922898}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:18:43.823298612Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types GroundingChunkStringList
            GroundingChunkStringList$Builder]))

(declare from-edn to-edn)

(defn ^GroundingChunkStringList from-edn
  [arg]
  (global/strict! :gcp.genai.types/GroundingChunkStringList arg :from-edn)
  (let [builder (GroundingChunkStringList/builder)]
    (when (seq (get arg :values)) (.values builder (seq (get arg :values))))
    (.build builder)))

(defn to-edn
  [^GroundingChunkStringList arg]
  {:post [(global/strict! :gcp.genai.types/GroundingChunkStringList % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.values arg)) (assoc :values
                                   (when (.isPresent (.values arg))
                                     (seq (.get (.values arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "A list of string values. This data type is not supported in Gemini platform.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GroundingChunkStringList}
   [:values
    {:optional true,
     :getter-doc "The string values of the list.",
     :setter-doc
       "Setter for values.\n\n<p>values: The string values of the list."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.types.GroundingChunkStringList"
                          {:gcp.genai.types/GroundingChunkStringList schema})