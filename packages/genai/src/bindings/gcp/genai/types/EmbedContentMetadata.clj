;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EmbedContentMetadata
  {:doc "Request-level metadata for the Gemini platform Embed Content API."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.EmbedContentMetadata"
   :gcp.dev/certification
     {:base-seed 1797600190595
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600190595 :standard 1797600190596 :stress 1797600190597}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:23:11.543119298Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types EmbedContentMetadata
            EmbedContentMetadata$Builder]))

(declare from-edn to-edn)

(defn ^EmbedContentMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/EmbedContentMetadata arg :from-edn)
  (let [builder (EmbedContentMetadata/builder)]
    (when (some? (get arg :billableCharacterCount))
      (.billableCharacterCount builder (int (get arg :billableCharacterCount))))
    (.build builder)))

(defn to-edn
  [^EmbedContentMetadata arg]
  {:post [(global/strict! :gcp.genai.types/EmbedContentMetadata % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.billableCharacterCount arg))
        (assoc :billableCharacterCount
          (when (.isPresent (.billableCharacterCount arg))
            (.get (.billableCharacterCount arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Request-level metadata for the Gemini platform Embed Content API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/EmbedContentMetadata}
   [:billableCharacterCount
    {:optional true,
     :getter-doc
       "Gemini platform only. The total number of billable characters included in the request.",
     :setter-doc
       "Setter for billableCharacterCount.\n\n<p>billableCharacterCount: Gemini platform only. The total number of billable characters\nincluded in the request."}
    :i32]])

(global/include-registry! "gcp.genai.types.EmbedContentMetadata"
                          {:gcp.genai.types/EmbedContentMetadata schema})