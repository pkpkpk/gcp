;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EmbedContentMetadata
  {:doc "Request-level metadata for the Gemini platform Embed Content API."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.EmbedContentMetadata"
   :gcp.dev/certification
     {:base-seed 1798406405931
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406405931 :standard 1798406405932 :stress 1798406405933}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:20:08.327096524Z"}}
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