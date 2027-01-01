;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.CreateDecisionResponse
  {:doc "CreateDecisionResponse\n\n<p>Response message for `CreateDecision`."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.decisions.CreateDecisionResponse"
   :gcp.dev/certification
     {:base-seed 1798637246322
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637246322 :standard 1798637246323 :stress 1798637246324}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:26.349288615Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.genai.gaos.models.decisions.Answer :as Answer]
            [gcp.genai.gaos.models.decisions.PromptFeedback :as PromptFeedback]
            [gcp.genai.gaos.models.interactions.Usage :as Usage]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions CreateDecisionResponse
            CreateDecisionResponse$Builder]))

(declare from-edn to-edn)

(defn ^CreateDecisionResponse from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/CreateDecisionResponse
                  arg
                  :from-edn)
  (let [builder (CreateDecisionResponse/builder)]
    (when (seq (get arg :answers))
      (.answers builder
                (global/stringify-keys (get arg :answers) Answer/from-edn)))
    (when (some? (get arg :promptFeedback))
      (.promptFeedback builder
                       (PromptFeedback/from-edn (get arg :promptFeedback))))
    (when (some? (get arg :usage))
      (.usage builder (Usage/from-edn (get arg :usage))))
    (.build builder)))

(defn to-edn
  [^CreateDecisionResponse arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.answers arg)) (assoc :answers
                                              (when (.isPresent (.answers arg))
                                                (global/keywordize-keys
                                                  (.get (.answers arg))
                                                  Answer/to-edn)))
                (.isPresent (.promptFeedback arg))
                  (assoc :promptFeedback
                    (when (.isPresent (.promptFeedback arg))
                      (PromptFeedback/to-edn (.get (.promptFeedback arg)))))
                (.isPresent (.usage arg)) (assoc :usage
                                            (when (.isPresent (.usage arg))
                                              (Usage/to-edn (.get (.usage
                                                                    arg))))))]
      (global/strict! :gcp.genai.gaos.models.decisions/CreateDecisionResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "CreateDecisionResponse\n\n<p>Response message for `CreateDecision`.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.decisions/CreateDecisionResponse}
   [:answers
    {:optional true,
     :getter-doc
       "Output only. Decision answers keyed by the question identifiers from\n`CreateDecisionRequest.questions`.",
     :setter-doc
       "Output only. Decision answers keyed by the question identifiers from\n`CreateDecisionRequest.questions`."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.genai.gaos.models.decisions/Answer]]
   [:promptFeedback
    {:optional true,
     :getter-doc "Feedback from input content filters.",
     :setter-doc "Feedback from input content filters."}
    :gcp.genai.gaos.models.decisions/PromptFeedback]
   [:usage
    {:optional true,
     :getter-doc "Statistics on the interaction request's token usage.",
     :setter-doc "Statistics on the interaction request's token usage."}
    :gcp.genai.gaos.models.interactions/Usage]])

(global/include-registry!
  "gcp.genai.gaos.models.decisions.CreateDecisionResponse"
  {:gcp.genai.gaos.models.decisions/CreateDecisionResponse schema})