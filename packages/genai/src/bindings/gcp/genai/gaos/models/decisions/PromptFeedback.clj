;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.PromptFeedback
  {:doc "PromptFeedback\n\n<p>Feedback from input content filters."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.decisions.PromptFeedback"
   :gcp.dev/certification
     {:base-seed 1797598578848
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598578848 :standard 1797598578849 :stress 1797598578850}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:56:19.750144625Z"}}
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
  {:post [(global/strict! :gcp.genai.gaos.models.decisions/PromptFeedback
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.blockReason arg)) (assoc :blockReason
                                        (when (.isPresent (.blockReason arg))
                                          (BlockReason/to-edn
                                            (.get (.blockReason arg)))))
      (.isPresent (.blockReasonMessage arg))
        (assoc :blockReasonMessage
          (when (.isPresent (.blockReasonMessage arg))
            (.get (.blockReasonMessage arg)))))))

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