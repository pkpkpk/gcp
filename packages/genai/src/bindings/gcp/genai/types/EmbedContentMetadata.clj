;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EmbedContentMetadata
  {:doc "Request-level metadata for the Gemini platform Embed Content API."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.EmbedContentMetadata"
   :gcp.dev/certification
     {:base-seed 1798637241989
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637241989 :standard 1798637241990 :stress 1798637241991}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:21.991989052Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.billableCharacterCount arg))
                  (assoc :billableCharacterCount
                    (when (.isPresent (.billableCharacterCount arg))
                      (.get (.billableCharacterCount arg)))))]
      (global/strict! :gcp.genai.types/EmbedContentMetadata res :to-edn)
      res)))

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