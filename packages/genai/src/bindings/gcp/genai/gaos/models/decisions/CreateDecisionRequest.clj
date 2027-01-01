;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.CreateDecisionRequest
  {:doc
     "CreateDecisionRequest\n\n<p>Request message for `CreateDecision`.\n\n<p>Evaluates one or more structured decision questions (Noul, Choice, or Score)\nagainst a shared `input`."
   :file-git-sha "ea7d3df23d37f384241091f145ce6d845e2c3229"
   :fqcn "com.google.genai.gaos.models.decisions.CreateDecisionRequest"
   :gcp.dev/certification
     {:base-seed 1798637244406
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637244406 :standard 1798637244407 :stress 1798637244408}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:24.737519416Z"}}
  (:refer-clojure :only
                  [cond-> declare defn get let seq simple-keyword? some? when])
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
    (when (seq (get arg :questions))
      (.questions builder
                  (global/stringify-keys (get arg :questions)
                                         Question/from-edn)))
    (.build builder)))

(defn to-edn
  [^CreateDecisionRequest arg]
  (when arg
    (let [res (cond->
                {:input (when (.isPresent (.input arg))
                          (Input/to-edn (.get (.input arg)))),
                 :model (when (.isPresent (.model arg)) (.get (.model arg))),
                 :questions (when (.isPresent (.questions arg))
                              (global/keywordize-keys (.get (.questions arg))
                                                      Question/to-edn))})]
      (global/strict! :gcp.genai.gaos.models.decisions/CreateDecisionRequest
                      res
                      :to-edn)
      res)))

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