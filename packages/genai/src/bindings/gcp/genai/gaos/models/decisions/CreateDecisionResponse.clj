;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.CreateDecisionResponse
  {:doc "CreateDecisionResponse\n\n<p>Response message for `CreateDecision`."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.decisions.CreateDecisionResponse"
   :gcp.dev/certification
     {:base-seed 1797598584692
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598584692 :standard 1797598584693 :stress 1797598584694}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:56:25.630348692Z"}}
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
                (into {}
                      (map (fn [[k v]] [(name k) (Answer/from-edn v)]))
                      (get arg :answers))))
    (when (some? (get arg :promptFeedback))
      (.promptFeedback builder
                       (PromptFeedback/from-edn (get arg :promptFeedback))))
    (when (some? (get arg :usage))
      (.usage builder (Usage/from-edn (get arg :usage))))
    (.build builder)))

(defn to-edn
  [^CreateDecisionResponse arg]
  {:post [(global/strict!
            :gcp.genai.gaos.models.decisions/CreateDecisionResponse
            %
            :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.answers arg))
        (assoc :answers
          (when (.isPresent (.answers arg))
            (into {}
                  (map (fn [[k v]] [(keyword k) (Answer/to-edn v)]))
                  (.get (.answers arg)))))
      (.isPresent (.promptFeedback arg))
        (assoc :promptFeedback
          (when (.isPresent (.promptFeedback arg))
            (PromptFeedback/to-edn (.get (.promptFeedback arg)))))
      (.isPresent (.usage arg)) (assoc :usage
                                  (when (.isPresent (.usage arg))
                                    (Usage/to-edn (.get (.usage arg))))))))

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