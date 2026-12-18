;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.DocumentContent
  {:doc "DocumentContent\n\n<p>A document content block."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.DocumentContent"
   :gcp.dev/certification
     {:base-seed 1797598563887
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598563887 :standard 1797598563888 :stress 1797598563889}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:56:04.816924692Z"}}
  (:require [gcp.genai.gaos.models.interactions.DocumentContentMimeType :as
             DocumentContentMimeType]
            [gcp.genai.gaos.models.interactions.DocumentProcessing :as
             DocumentProcessing]
            [gcp.genai.gaos.models.interactions.MediaResolution :as
             MediaResolution]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions DocumentContent
            DocumentContent$Builder]))

(declare from-edn to-edn)

(defn ^DocumentContent from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/DocumentContent
                  arg
                  :from-edn)
  (let [builder (DocumentContent/builder)]
    (when (some? (get arg :data)) (.data builder (get arg :data)))
    (when (some? (get arg :mimeType))
      (.mimeType builder
                 (DocumentContentMimeType/from-edn (get arg :mimeType))))
    (when (some? (get arg :processing))
      (.processing builder (DocumentProcessing/from-edn (get arg :processing))))
    (when (some? (get arg :resolution))
      (.resolution builder (MediaResolution/from-edn (get arg :resolution))))
    (when (some? (get arg :uri)) (.uri builder (get arg :uri)))
    (.build builder)))

(defn to-edn
  [^DocumentContent arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/DocumentContent
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.data arg))
        (assoc :data (when (.isPresent (.data arg)) (.get (.data arg))))
      (.isPresent (.mimeType arg)) (assoc :mimeType
                                     (when (.isPresent (.mimeType arg))
                                       (DocumentContentMimeType/to-edn
                                         (.get (.mimeType arg)))))
      (.isPresent (.processing arg)) (assoc :processing
                                       (when (.isPresent (.processing arg))
                                         (DocumentProcessing/to-edn
                                           (.get (.processing arg)))))
      (.isPresent (.resolution arg)) (assoc :resolution
                                       (when (.isPresent (.resolution arg))
                                         (MediaResolution/to-edn
                                           (.get (.resolution arg)))))
      (some->> (.type arg)
               (not= ""))
        (assoc :type (.type arg))
      (.isPresent (.uri arg))
        (assoc :uri (when (.isPresent (.uri arg)) (.get (.uri arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "DocumentContent\n\n<p>A document content block.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/DocumentContent}
   [:data
    {:optional true,
     :getter-doc "The document content.",
     :setter-doc "The document content."} [:string {:min 1, :gen/max 1}]]
   [:mimeType
    {:optional true,
     :getter-doc "The mime type of the document.",
     :setter-doc "The mime type of the document."}
    :gcp.genai.gaos.models.interactions/DocumentContentMimeType]
   [:processing
    {:optional true,
     :getter-doc "How the model processes this document for understanding.",
     :setter-doc "How the model processes this document for understanding."}
    :gcp.genai.gaos.models.interactions/DocumentProcessing]
   [:resolution {:optional true, :setter-doc nil}
    :gcp.genai.gaos.models.interactions/MediaResolution]
   [:type {:read-only? true} [:= "document"]]
   [:uri
    {:optional true,
     :getter-doc "The URI of the document.",
     :setter-doc "The URI of the document."} [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.DocumentContent"
                          {:gcp.genai.gaos.models.interactions/DocumentContent
                             schema})