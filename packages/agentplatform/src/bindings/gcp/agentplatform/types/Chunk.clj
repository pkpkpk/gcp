;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.Chunk
  {:doc
     "Container for bytes-encoded data such as video frame, audio sample, or a complete binary/text\ndata."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.Chunk"
   :gcp.dev/certification
     {:base-seed 1798888671899
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671899 :standard 1798888671900 :stress 1798888671901}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:51.931123197Z"}}
  (:refer-clojure :only
                  [assoc byte-array cond-> declare defn get let seq some? when])
  (:require [gcp.agentplatform.types.Metadata :as Metadata]
            [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types Chunk Chunk$Builder]))

(declare from-edn to-edn)

(defn ^Chunk from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/Chunk arg :from-edn)
  (let [builder (Chunk/builder)]
    (when (some? (get arg :data)) (.data builder (byte-array (get arg :data))))
    (when (some? (get arg :metadata))
      (.metadata builder (Metadata/from-edn (get arg :metadata))))
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (.build builder)))

(defn to-edn
  [^Chunk arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.data arg)) (assoc :data
                                           (when (.isPresent (.data arg))
                                             (seq (.get (.data arg)))))
                (.isPresent (.metadata arg))
                  (assoc :metadata
                    (when (.isPresent (.metadata arg))
                      (Metadata/to-edn (.get (.metadata arg)))))
                (.isPresent (.mimeType arg)) (assoc :mimeType
                                               (when (.isPresent (.mimeType
                                                                   arg))
                                                 (.get (.mimeType arg)))))]
      (global/strict! :gcp.agentplatform.types/Chunk res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Container for bytes-encoded data such as video frame, audio sample, or a complete binary/text\ndata.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/Chunk}
   [:data
    {:optional true,
     :doc "Setter for data.\n\ndata: Required. The data in the chunk."}
    [:sequential {:min 1, :gen/max 2} :byte]]
   [:metadata
    {:optional true,
     :doc
       "Setter for metadata.\n\nmetadata: Optional. Metadata that is associated with the data in the payload."}
    :gcp.agentplatform.types/Metadata]
   [:mimeType
    {:optional true,
     :doc
       "Setter for mimeType.\n\nmimeType: Required. Mime type of the chunk data. See\nhttps://www.iana.org/assignments/media-types/media-types.xhtml for the full list."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.agentplatform.types.Chunk"
                          {:gcp.agentplatform.types/Chunk schema})