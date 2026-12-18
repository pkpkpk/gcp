;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.StaticMediaProcessing
  {:doc nil
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.StaticMediaProcessing"
   :gcp.dev/certification
     {:base-seed 1797598480294
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598480294 :standard 1797598480295 :stress 1797598480296}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:41.126377295Z"}}
  (:require
    [gcp.genai.gaos.models.interactions.StaticMediaProcessingContentLayer :as
     StaticMediaProcessingContentLayer]
    [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions StaticMediaProcessing
            StaticMediaProcessing$Builder]))

(declare from-edn to-edn)

(defn ^StaticMediaProcessing from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/StaticMediaProcessing
                  arg
                  :from-edn)
  (let [builder (StaticMediaProcessing/builder)]
    (when (seq (get arg :contentLayers))
      (.contentLayers builder
                      (mapv StaticMediaProcessingContentLayer/from-edn
                        (get arg :contentLayers))))
    (when (some? (get arg :endOffset))
      (.endOffset builder (get arg :endOffset)))
    (when (some? (get arg :fps)) (.fps builder (double (get arg :fps))))
    (when (some? (get arg :startOffset))
      (.startOffset builder (get arg :startOffset)))
    (.build builder)))

(defn to-edn
  [^StaticMediaProcessing arg]
  {:post [(global/strict!
            :gcp.genai.gaos.models.interactions/StaticMediaProcessing
            %
            :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.contentLayers arg))
        (assoc :contentLayers
          (when (.isPresent (.contentLayers arg))
            (mapv StaticMediaProcessingContentLayer/to-edn
              (.get (.contentLayers arg)))))
      (.isPresent (.endOffset arg)) (assoc :endOffset
                                      (when (.isPresent (.endOffset arg))
                                        (.get (.endOffset arg))))
      (.isPresent (.fps arg))
        (assoc :fps (when (.isPresent (.fps arg)) (.get (.fps arg))))
      (.isPresent (.startOffset arg)) (assoc :startOffset
                                        (when (.isPresent (.startOffset arg))
                                          (.get (.startOffset arg))))
      (.isPresent (.type arg))
        (assoc :type (when (.isPresent (.type arg)) (.get (.type arg)))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/StaticMediaProcessing}
   [:contentLayers
    {:optional true,
     :getter-doc "Optional. Content layers to extract from the video.",
     :setter-doc "Optional. Content layers to extract from the video."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.gaos.models.interactions/StaticMediaProcessingContentLayer]]
   [:endOffset
    {:optional true,
     :getter-doc
       "Optional. Segment end time. Specified as a decimal number of seconds followed\nby an 's' suffix, e.g., \"30s\". Must be non-negative and greater than\n`start_offset` if `start_offset` is set.",
     :setter-doc
       "Optional. Segment end time. Specified as a decimal number of seconds followed\nby an 's' suffix, e.g., \"30s\". Must be non-negative and greater than\n`start_offset` if `start_offset` is set."}
    [:string {:min 1, :gen/max 1}]]
   [:fps
    {:optional true,
     :getter-doc "Optional. Video frame-rate sampling density.",
     :setter-doc "Optional. Video frame-rate sampling density."} :f64]
   [:startOffset
    {:optional true,
     :getter-doc
       "Optional. Segment start time. Specified as a decimal number of seconds followed\nby an 's' suffix, e.g., \"10.5s\". Must be non-negative.",
     :setter-doc
       "Optional. Segment start time. Specified as a decimal number of seconds followed\nby an 's' suffix, e.g., \"10.5s\". Must be non-negative."}
    [:string {:min 1, :gen/max 1}]]
   [:type {:optional true, :read-only? true} [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.StaticMediaProcessing"
  {:gcp.genai.gaos.models.interactions/StaticMediaProcessing schema})