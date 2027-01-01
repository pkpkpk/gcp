;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.StaticMediaProcessing
  {:doc nil
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.StaticMediaProcessing"
   :gcp.dev/certification
     {:base-seed 1798637229917
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637229917 :standard 1798637229918 :stress 1798637229919}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:09.923386870Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get let mapv seq some?
                   when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.contentLayers arg))
                  (assoc :contentLayers
                    (when (.isPresent (.contentLayers arg))
                      (mapv StaticMediaProcessingContentLayer/to-edn
                        (.get (.contentLayers arg)))))
                (.isPresent (.endOffset arg)) (assoc :endOffset
                                                (when (.isPresent (.endOffset
                                                                    arg))
                                                  (.get (.endOffset arg))))
                (.isPresent (.fps arg))
                  (assoc :fps (when (.isPresent (.fps arg)) (.get (.fps arg))))
                (.isPresent (.startOffset arg)) (assoc :startOffset
                                                  (when (.isPresent
                                                          (.startOffset arg))
                                                    (.get (.startOffset arg))))
                (.isPresent (.type arg)) (assoc :type
                                           (when (.isPresent (.type arg))
                                             (.get (.type arg)))))]
      (global/strict! :gcp.genai.gaos.models.interactions/StaticMediaProcessing
                      res
                      :to-edn)
      res)))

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