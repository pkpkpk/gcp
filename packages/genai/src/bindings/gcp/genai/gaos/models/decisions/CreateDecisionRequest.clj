;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.CreateDecisionRequest
  {:doc
     "CreateDecisionRequest\n\n<p>Request message for `CreateDecision`.\n\n<p>Evaluates one or more structured decision questions (Noul, Choice, or Score)\nagainst a shared `input`."
   :file-git-sha "ea7d3df23d37f384241091f145ce6d845e2c3229"
   :fqcn "com.google.genai.gaos.models.decisions.CreateDecisionRequest"
   :gcp.dev/certification
     {:base-seed 1797598582520
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598582520 :standard 1797598582521 :stress 1797598582522}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:56:23.764472066Z"}}
  (:require [gcp.genai.gaos.models.decisions.Input :as Input]
            [gcp.genai.gaos.models.decisions.Question :as Question]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions CreateDecisionRequest
            CreateDecisionRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateDecisionRequest from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/CreateDecisionRequest
                  arg
                  :from-edn)
  (let [builder (CreateDecisionRequest/builder)]
    (when (some? (get arg :input))
      (.input builder (Input/from-edn (get arg :input))))
    (when (some? (get arg :model)) (.model builder (get arg :model)))
    (when (some? (get arg :questions))
      (.questions builder
                  (into {}
                        (map (fn [[k v]] [(name k) (Question/from-edn v)]))
                        (get arg :questions))))
    (.build builder)))

(defn to-edn
  [^CreateDecisionRequest arg]
  {:post [(global/strict! :gcp.genai.gaos.models.decisions/CreateDecisionRequest
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:input (when (.isPresent (.input arg))
                      (Input/to-edn (.get (.input arg)))),
             :model (when (.isPresent (.model arg)) (.get (.model arg))),
             :questions (when (.isPresent (.questions arg))
                          (into {}
                                (map (fn [[k v]] [(keyword k)
                                                  (Question/to-edn v)]))
                                (.get (.questions arg))))})))

(def schema
  [:map
   {:closed true,
    :doc
      "CreateDecisionRequest\n\n<p>Request message for `CreateDecision`.\n\n<p>Evaluates one or more structured decision questions (Noul, Choice, or Score)\nagainst a shared `input`.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.decisions/CreateDecisionRequest}
   [:input
    {:getter-doc
       "Required. Shared input prefix evaluated once across all decision questions.",
     :setter-doc
       "Required. Shared input prefix evaluated once across all decision questions."}
    :gcp.genai.gaos.models.decisions/Input]
   [:model
    {:getter-doc
       "Required. The name of the `Model` used for evaluating the decisions.",
     :setter-doc
       "Required. The name of the `Model` used for evaluating the decisions."}
    [:string {:min 1, :gen/max 1}]]
   [:questions
    {:getter-doc
       "Required. The decision questions to evaluate, keyed by caller-defined unique question\nidentifiers (at least 1 question).",
     :setter-doc
       "Required. The decision questions to evaluate, keyed by caller-defined unique question\nidentifiers (at least 1 question)."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.genai.gaos.models.decisions/Question]]])

(global/include-registry!
  "gcp.genai.gaos.models.decisions.CreateDecisionRequest"
  {:gcp.genai.gaos.models.decisions/CreateDecisionRequest schema})