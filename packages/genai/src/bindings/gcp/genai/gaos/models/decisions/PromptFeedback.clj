;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.PromptFeedback
  {:doc "PromptFeedback\n\n<p>Feedback from input content filters."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.decisions.PromptFeedback"
   :gcp.dev/certification
     {:base-seed 1798637242890
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637242890 :standard 1798637242891 :stress 1798637242892}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:22.894109832Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.gaos.models.decisions.BlockReason :as BlockReason]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions PromptFeedback
            PromptFeedback$Builder]))

(declare from-edn to-edn)

(defn ^PromptFeedback from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/PromptFeedback arg :from-edn)
  (let [builder (PromptFeedback/builder)]
    (when (some? (get arg :blockReason))
      (.blockReason builder (BlockReason/from-edn (get arg :blockReason))))
    (when (some? (get arg :blockReasonMessage))
      (.blockReasonMessage builder (get arg :blockReasonMessage)))
    (.build builder)))

(defn to-edn
  [^PromptFeedback arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.blockReason arg))
                  (assoc :blockReason
                    (when (.isPresent (.blockReason arg))
                      (BlockReason/to-edn (.get (.blockReason arg)))))
                (.isPresent (.blockReasonMessage arg))
                  (assoc :blockReasonMessage
                    (when (.isPresent (.blockReasonMessage arg))
                      (.get (.blockReasonMessage arg)))))]
      (global/strict! :gcp.genai.gaos.models.decisions/PromptFeedback
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "PromptFeedback\n\n<p>Feedback from input content filters.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.decisions/PromptFeedback}
   [:blockReason
    {:optional true,
     :getter-doc
       "Optional. If set, the input was blocked and no answers are returned.",
     :setter-doc
       "Optional. If set, the input was blocked and no answers are returned."}
    :gcp.genai.gaos.models.decisions/BlockReason]
   [:blockReasonMessage
    {:optional true,
     :getter-doc
       "Optional. Optional message detailing the reason for blocking.",
     :setter-doc
       "Optional. Optional message detailing the reason for blocking."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.gaos.models.decisions.PromptFeedback"
                          {:gcp.genai.gaos.models.decisions/PromptFeedback
                             schema})