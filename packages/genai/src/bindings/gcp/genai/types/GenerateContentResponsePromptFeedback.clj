;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GenerateContentResponsePromptFeedback
  {:doc
     "Content filter results for a prompt sent in the request. Note: This is sent only in the first\nstream chunk and only if no candidates were generated due to content violations."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GenerateContentResponsePromptFeedback"
   :gcp.dev/certification
     {:base-seed 1798637231218
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637231218 :standard 1798637231219 :stress 1798637231220}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:11.271487156Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.genai.types.BlockedReason :as BlockedReason]
            [gcp.genai.types.SafetyRating :as SafetyRating]
            [gcp.global :as global])
  (:import [com.google.genai.types GenerateContentResponsePromptFeedback
            GenerateContentResponsePromptFeedback$Builder]))

(declare from-edn to-edn)

(defn ^GenerateContentResponsePromptFeedback from-edn
  [arg]
  (global/strict! :gcp.genai.types/GenerateContentResponsePromptFeedback
                  arg
                  :from-edn)
  (let [builder (GenerateContentResponsePromptFeedback/builder)]
    (when (some? (get arg :blockReason))
      (.blockReason builder (BlockedReason/from-edn (get arg :blockReason))))
    (when (some? (get arg :blockReasonMessage))
      (.blockReasonMessage builder (get arg :blockReasonMessage)))
    (when (seq (get arg :safetyRatings))
      (.safetyRatings builder
                      (mapv SafetyRating/from-edn (get arg :safetyRatings))))
    (.build builder)))

(defn to-edn
  [^GenerateContentResponsePromptFeedback arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.blockReason arg))
                  (assoc :blockReason
                    (when (.isPresent (.blockReason arg))
                      (BlockedReason/to-edn (.get (.blockReason arg)))))
                (.isPresent (.blockReasonMessage arg))
                  (assoc :blockReasonMessage
                    (when (.isPresent (.blockReasonMessage arg))
                      (.get (.blockReasonMessage arg))))
                (.isPresent (.safetyRatings arg))
                  (assoc :safetyRatings
                    (when (.isPresent (.safetyRatings arg))
                      (mapv SafetyRating/to-edn (.get (.safetyRatings arg))))))]
      (global/strict! :gcp.genai.types/GenerateContentResponsePromptFeedback
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Content filter results for a prompt sent in the request. Note: This is sent only in the first\nstream chunk and only if no candidates were generated due to content violations.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GenerateContentResponsePromptFeedback}
   [:blockReason
    {:optional true,
     :getter-doc "Output only. The reason why the prompt was blocked.",
     :setter-doc
       "Setter for blockReason.\n\n<p>blockReason: Output only. The reason why the prompt was blocked."}
    :gcp.genai.types/BlockedReason]
   [:blockReasonMessage
    {:optional true,
     :getter-doc
       "Output only. A readable message that explains the reason why the prompt was blocked. This field\nis not supported in Gemini API.",
     :setter-doc
       "Setter for blockReasonMessage.\n\n<p>blockReasonMessage: Output only. A readable message that explains the reason why the\nprompt was blocked. This field is not supported in Gemini API."}
    [:string {:min 1, :gen/max 1}]]
   [:safetyRatings
    {:optional true,
     :getter-doc
       "Output only. A list of safety ratings for the prompt. There is one rating per category.",
     :setter-doc
       "Setter for safetyRatings.\n\n<p>safetyRatings: Output only. A list of safety ratings for the prompt. There is one rating\nper category."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/SafetyRating]]])

(global/include-registry!
  "gcp.genai.types.GenerateContentResponsePromptFeedback"
  {:gcp.genai.types/GenerateContentResponsePromptFeedback schema})