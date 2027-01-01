;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagChunk
  {:doc
     "A RagChunk includes the content of a chunk of a RagFile, and associated metadata. This data type\nis not supported in Gemini API."
   :file-git-sha "d4b0867de323902cad5e8c7e4085a937f6c4aa25"
   :fqcn "com.google.genai.types.RagChunk"
   :gcp.dev/certification
     {:base-seed 1798637228212
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637228212 :standard 1798637228213 :stress 1798637228214}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:08.217314307Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.RagChunkPageSpan :as RagChunkPageSpan]
            [gcp.global :as global])
  (:import [com.google.genai.types RagChunk RagChunk$Builder]))

(declare from-edn to-edn)

(defn ^RagChunk from-edn
  [arg]
  (global/strict! :gcp.genai.types/RagChunk arg :from-edn)
  (let [builder (RagChunk/builder)]
    (when (some? (get arg :chunkId)) (.chunkId builder (get arg :chunkId)))
    (when (some? (get arg :fileId)) (.fileId builder (get arg :fileId)))
    (when (some? (get arg :pageSpan))
      (.pageSpan builder (RagChunkPageSpan/from-edn (get arg :pageSpan))))
    (when (some? (get arg :text)) (.text builder (get arg :text)))
    (.build builder)))

(defn to-edn
  [^RagChunk arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.chunkId arg)) (assoc :chunkId
                                              (when (.isPresent (.chunkId arg))
                                                (.get (.chunkId arg))))
                (.isPresent (.fileId arg)) (assoc :fileId
                                             (when (.isPresent (.fileId arg))
                                               (.get (.fileId arg))))
                (.isPresent (.pageSpan arg))
                  (assoc :pageSpan
                    (when (.isPresent (.pageSpan arg))
                      (RagChunkPageSpan/to-edn (.get (.pageSpan arg)))))
                (.isPresent (.text arg)) (assoc :text
                                           (when (.isPresent (.text arg))
                                             (.get (.text arg)))))]
      (global/strict! :gcp.genai.types/RagChunk res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A RagChunk includes the content of a chunk of a RagFile, and associated metadata. This data type\nis not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RagChunk}
   [:chunkId
    {:optional true,
     :getter-doc "The ID of the chunk.",
     :setter-doc "Setter for chunkId.\n\n<p>chunkId: The ID of the chunk."}
    [:string {:min 1, :gen/max 1}]]
   [:fileId
    {:optional true,
     :getter-doc "The ID of the file that the chunk belongs to.",
     :setter-doc
       "Setter for fileId.\n\n<p>fileId: The ID of the file that the chunk belongs to."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSpan
    {:optional true,
     :getter-doc
       "If populated, represents where the chunk starts and ends in the document.",
     :setter-doc
       "Setter for pageSpan.\n\n<p>pageSpan: If populated, represents where the chunk starts and ends in the document."}
    :gcp.genai.types/RagChunkPageSpan]
   [:text
    {:optional true,
     :getter-doc "The content of the chunk.",
     :setter-doc "Setter for text.\n\n<p>text: The content of the chunk."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.RagChunk"
                          {:gcp.genai.types/RagChunk schema})