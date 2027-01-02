;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagChunk
  {:doc
     "A RagChunk includes the content of a chunk of a RagFile, and associated metadata. This data type\nis not supported in Gemini API."
   :file-git-sha "d4b0867de323902cad5e8c7e4085a937f6c4aa25"
   :fqcn "com.google.genai.types.RagChunk"
   :gcp.dev/certification
     {:base-seed 1798842848098
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842848098 :standard 1798842848099 :stress 1798842848100}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:08.105253486Z"}}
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
     :doc "Setter for chunkId.\n\nchunkId: The ID of the chunk."}
    [:string {:min 1, :gen/max 1}]]
   [:fileId
    {:optional true,
     :doc
       "Setter for fileId.\n\nfileId: The ID of the file that the chunk belongs to."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSpan
    {:optional true,
     :doc
       "Setter for pageSpan.\n\npageSpan: If populated, represents where the chunk starts and ends in the document."}
    :gcp.genai.types/RagChunkPageSpan]
   [:text
    {:optional true, :doc "Setter for text.\n\ntext: The content of the chunk."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.RagChunk"
                          {:gcp.genai.types/RagChunk schema})