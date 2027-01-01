;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.DocumentMetadata
  {:doc
     "Metadata describes the input document content.\n\n<p>Set this in `Part.document_metadata` or `FunctionResponsePart.document_metadata` when\n`inline_data` or `file_data` contains a document to configure static document preprocessing."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.DocumentMetadata"
   :gcp.dev/certification
     {:base-seed 1798637220844
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220844 :standard 1798637220845 :stress 1798637220846}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.849971114Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn fn get int let mapv seq some?
                   when])
  (:require [gcp.genai.types.DocumentMetadataContentLayer :as
             DocumentMetadataContentLayer]
            [gcp.global :as global])
  (:import [com.google.genai.types DocumentMetadata DocumentMetadata$Builder
            DocumentMetadataContentLayer$Known]))

(declare from-edn to-edn)

(defn ^DocumentMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/DocumentMetadata arg :from-edn)
  (let [builder (DocumentMetadata/builder)]
    (when (seq (get arg :contentLayers))
      (.contentLayers builder
                      (mapv DocumentMetadataContentLayer/from-edn
                        (get arg :contentLayers))))
    (when (seq (get arg :contentLayersFromKnown))
      (.contentLayersFromKnown builder
                               (mapv DocumentMetadataContentLayer$Known/valueOf
                                 (get arg :contentLayersFromKnown))))
    (when (seq (get arg :contentLayersFromString))
      (.contentLayersFromString builder
                                (seq (get arg :contentLayersFromString))))
    (when (some? (get arg :endPage))
      (.endPage builder (int (get arg :endPage))))
    (when (some? (get arg :startPage))
      (.startPage builder (int (get arg :startPage))))
    (.build builder)))

(defn to-edn
  [^DocumentMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.contentLayers arg))
                  (assoc :contentLayers
                    (when (.isPresent (.contentLayers arg))
                      (mapv DocumentMetadataContentLayer/to-edn
                        (.get (.contentLayers arg)))))
                (.isPresent (.endPage arg)) (assoc :endPage
                                              (when (.isPresent (.endPage arg))
                                                (.get (.endPage arg))))
                (.isPresent (.startPage arg)) (assoc :startPage
                                                (when (.isPresent (.startPage
                                                                    arg))
                                                  (.get (.startPage arg)))))]
      (global/strict! :gcp.genai.types/DocumentMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Metadata describes the input document content.\n\n<p>Set this in `Part.document_metadata` or `FunctionResponsePart.document_metadata` when\n`inline_data` or `file_data` contains a document to configure static document preprocessing.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/DocumentMetadata}
   [:contentLayers
    {:optional true,
     :getter-doc
       "Content layers to return. If empty, defaults to [PAGE_IMAGE] when DocumentMetadata is set. When\nDocumentMetadata is not set, default document processing is used (for example, page images for\nPDFs).",
     :setter-doc
       "Setter for contentLayers.\n\n<p>contentLayers: Content layers to return. If empty, defaults to [PAGE_IMAGE] when\nDocumentMetadata is set. When DocumentMetadata is not set, default document processing is\nused (for example, page images for PDFs)."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.types/DocumentMetadataContentLayer]]
   [:endPage
    {:optional true,
     :getter-doc "Optional. 1-indexed inclusive end page.",
     :setter-doc
       "Setter for endPage.\n\n<p>endPage: Optional. 1-indexed inclusive end page."}
    :i32]
   [:startPage
    {:optional true,
     :getter-doc "Optional. 1-indexed inclusive start page.",
     :setter-doc
       "Setter for startPage.\n\n<p>startPage: Optional. 1-indexed inclusive start page."}
    :i32]])

(global/include-registry! "gcp.genai.types.DocumentMetadata"
                          {:gcp.genai.types/DocumentMetadata schema})