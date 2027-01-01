;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.DocumentContent
  {:doc "DocumentContent\n\n<p>A document content block."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.DocumentContent"
   :gcp.dev/certification
     {:base-seed 1798637238991
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238991 :standard 1798637238992 :stress 1798637238993}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:19.008773465Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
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
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.data arg))
                (assoc :data (when (.isPresent (.data arg)) (.get (.data arg))))
              (.isPresent (.mimeType arg)) (assoc :mimeType
                                             (when (.isPresent (.mimeType arg))
                                               (DocumentContentMimeType/to-edn
                                                 (.get (.mimeType arg)))))
              (.isPresent (.processing arg))
                (assoc :processing
                  (when (.isPresent (.processing arg))
                    (DocumentProcessing/to-edn (.get (.processing arg)))))
              (.isPresent (.resolution arg))
                (assoc :resolution
                  (when (.isPresent (.resolution arg))
                    (MediaResolution/to-edn (.get (.resolution arg)))))
              (some->> (.type arg)
                       (not= ""))
                (assoc :type (.type arg))
              (.isPresent (.uri arg))
                (assoc :uri (when (.isPresent (.uri arg)) (.get (.uri arg)))))]
      (global/strict! :gcp.genai.gaos.models.interactions/DocumentContent
                      res
                      :to-edn)
      res)))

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