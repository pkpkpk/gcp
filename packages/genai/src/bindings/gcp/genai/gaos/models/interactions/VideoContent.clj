;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.VideoContent
  {:doc "VideoContent\n\n<p>A video content block."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.VideoContent"
   :gcp.dev/certification
     {:base-seed 1797598493660
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598493660 :standard 1797598493661 :stress 1797598493662}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:54.569646552Z"}}
  (:require [gcp.genai.gaos.models.interactions.MediaResolution :as
             MediaResolution]
            [gcp.genai.gaos.models.interactions.Processing :as Processing]
            [gcp.genai.gaos.models.interactions.VideoContentMimeType :as
             VideoContentMimeType]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions VideoContent
            VideoContent$Builder]))

(declare from-edn to-edn)

(defn ^VideoContent from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/VideoContent
                  arg
                  :from-edn)
  (let [builder (VideoContent/builder)]
    (when (some? (get arg :data)) (.data builder (get arg :data)))
    (when (some? (get arg :mimeType))
      (.mimeType builder (VideoContentMimeType/from-edn (get arg :mimeType))))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :processing))
      (.processing builder (Processing/from-edn (get arg :processing))))
    (when (some? (get arg :resolution))
      (.resolution builder (MediaResolution/from-edn (get arg :resolution))))
    (when (some? (get arg :uri)) (.uri builder (get arg :uri)))
    (.build builder)))

(defn to-edn
  [^VideoContent arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/VideoContent
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.data arg))
        (assoc :data (when (.isPresent (.data arg)) (.get (.data arg))))
      (.isPresent (.mimeType arg)) (assoc :mimeType
                                     (when (.isPresent (.mimeType arg))
                                       (VideoContentMimeType/to-edn
                                         (.get (.mimeType arg)))))
      (.isPresent (.name arg))
        (assoc :name (when (.isPresent (.name arg)) (.get (.name arg))))
      (.isPresent (.processing arg)) (assoc :processing
                                       (when (.isPresent (.processing arg))
                                         (Processing/to-edn (.get (.processing
                                                                    arg)))))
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
    :doc "VideoContent\n\n<p>A video content block.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/VideoContent}
   [:data
    {:optional true,
     :getter-doc "The video content.",
     :setter-doc "The video content."} [:string {:min 1, :gen/max 1}]]
   [:mimeType
    {:optional true,
     :getter-doc "The mime type of the video.",
     :setter-doc "The mime type of the video."}
    :gcp.genai.gaos.models.interactions/VideoContentMimeType]
   [:name
    {:optional true,
     :getter-doc
       "A user-defined name for this content block. Can be referenced by the model\nin the final response.",
     :setter-doc
       "A user-defined name for this content block. Can be referenced by the model\nin the final response."}
    [:string {:min 1, :gen/max 1}]]
   [:processing
    {:optional true,
     :getter-doc "How the model processes this video for understanding.",
     :setter-doc "How the model processes this video for understanding."}
    :gcp.genai.gaos.models.interactions/Processing]
   [:resolution {:optional true, :setter-doc nil}
    :gcp.genai.gaos.models.interactions/MediaResolution]
   [:type {:read-only? true} [:= "video"]]
   [:uri
    {:optional true,
     :getter-doc "The URI of the video.",
     :setter-doc "The URI of the video."} [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.VideoContent"
                          {:gcp.genai.gaos.models.interactions/VideoContent
                             schema})