;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GroundingChunkCustomMetadata
  {:doc
     "User provided metadata about the GroundingFact. This data type is not supported in Gemini\nplatform."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.GroundingChunkCustomMetadata"
   :gcp.dev/certification
     {:base-seed 1797599924796
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599924796 :standard 1797599924797 :stress 1797599924798}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:18:45.781964524Z"}}
  (:require [gcp.genai.types.GroundingChunkStringList :as
             GroundingChunkStringList]
            [gcp.global :as global])
  (:import [com.google.genai.types GroundingChunkCustomMetadata
            GroundingChunkCustomMetadata$Builder]))

(declare from-edn to-edn)

(defn ^GroundingChunkCustomMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/GroundingChunkCustomMetadata arg :from-edn)
  (let [builder (GroundingChunkCustomMetadata/builder)]
    (when (some? (get arg :key)) (.key builder (get arg :key)))
    (when (some? (get arg :numericValue))
      (.numericValue builder (float (get arg :numericValue))))
    (when (some? (get arg :stringListValue))
      (.stringListValue builder
                        (GroundingChunkStringList/from-edn
                          (get arg :stringListValue))))
    (when (some? (get arg :stringValue))
      (.stringValue builder (get arg :stringValue)))
    (.build builder)))

(defn to-edn
  [^GroundingChunkCustomMetadata arg]
  {:post
     [(global/strict! :gcp.genai.types/GroundingChunkCustomMetadata % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.key arg))
        (assoc :key (when (.isPresent (.key arg)) (.get (.key arg))))
      (.isPresent (.numericValue arg)) (assoc :numericValue
                                         (when (.isPresent (.numericValue arg))
                                           (.get (.numericValue arg))))
      (.isPresent (.stringListValue arg))
        (assoc :stringListValue
          (when (.isPresent (.stringListValue arg))
            (GroundingChunkStringList/to-edn (.get (.stringListValue arg)))))
      (.isPresent (.stringValue arg)) (assoc :stringValue
                                        (when (.isPresent (.stringValue arg))
                                          (.get (.stringValue arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "User provided metadata about the GroundingFact. This data type is not supported in Gemini\nplatform.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GroundingChunkCustomMetadata}
   [:key
    {:optional true,
     :getter-doc "The key of the metadata.",
     :setter-doc "Setter for key.\n\n<p>key: The key of the metadata."}
    [:string {:min 1, :gen/max 1}]]
   [:numericValue
    {:optional true,
     :getter-doc
       "Optional. The numeric value of the metadata. The expected range for this value depends on the\nspecific `key` used.",
     :setter-doc
       "Setter for numericValue.\n\n<p>numericValue: Optional. The numeric value of the metadata. The expected range for this\nvalue depends on the specific `key` used."}
    :f32]
   [:stringListValue
    {:optional true,
     :getter-doc "Optional. A list of string values for the metadata.",
     :setter-doc
       "Setter for stringListValue.\n\n<p>stringListValue: Optional. A list of string values for the metadata."}
    :gcp.genai.types/GroundingChunkStringList]
   [:stringValue
    {:optional true,
     :getter-doc "Optional. The string value of the metadata.",
     :setter-doc
       "Setter for stringValue.\n\n<p>stringValue: Optional. The string value of the metadata."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.GroundingChunkCustomMetadata"
                          {:gcp.genai.types/GroundingChunkCustomMetadata
                             schema})