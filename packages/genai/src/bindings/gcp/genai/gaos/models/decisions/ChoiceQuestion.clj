;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.ChoiceQuestion
  {:doc
     "ChoiceQuestion\n\n<p>A single-select categorical decision question over mutually exclusive\noptions."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.decisions.ChoiceQuestion"
   :gcp.dev/certification
     {:base-seed 1797598509777
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598509777 :standard 1797598509778 :stress 1797598509779}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:10.730009065Z"}}
  (:require [gcp.genai.gaos.models.decisions.ChoiceQuestionInstructions :as
             ChoiceQuestionInstructions]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions ChoiceQuestion
            ChoiceQuestion$Builder]))

(declare from-edn to-edn)

(defn ^ChoiceQuestion from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/ChoiceQuestion arg :from-edn)
  (let [builder (ChoiceQuestion/builder)]
    (when (some? (get arg :criteria))
      (.criteria builder
                 (into {} (map (fn [[k v]] [(name k) v])) (get arg :criteria))))
    (when (some? (get arg :instructions))
      (.instructions builder
                     (ChoiceQuestionInstructions/from-edn (get arg
                                                               :instructions))))
    (.build builder)))

(defn to-edn
  [^ChoiceQuestion arg]
  {:post [(global/strict! :gcp.genai.gaos.models.decisions/ChoiceQuestion
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:criteria (when (.isPresent (.criteria arg))
                         (into {}
                               (map (fn [[k v]] [(keyword k) v]))
                               (.get (.criteria arg)))),
             :instructions (when (.isPresent (.instructions arg))
                             (ChoiceQuestionInstructions/to-edn
                               (.get (.instructions arg))))}
      (some->> (.type arg)
               (not= ""))
        (assoc :type (.type arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "ChoiceQuestion\n\n<p>A single-select categorical decision question over mutually exclusive\noptions.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.decisions/ChoiceQuestion}
   [:criteria
    {:getter-doc
       "Required. Mutually exclusive options to choose from (between 2 and 255 options),\nmapping option ID to optional description or rubric criteria. Option IDs\nmust be non-empty with no control characters or leading/trailing\nwhitespace.",
     :setter-doc
       "Required. Mutually exclusive options to choose from (between 2 and 255 options),\nmapping option ID to optional description or rubric criteria. Option IDs\nmust be non-empty with no control characters or leading/trailing\nwhitespace."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:instructions
    {:getter-doc
       "Required. Human-readable decision guidelines, rubrics, or criteria evaluated\nagainst the shared `input`. At least one content block is required.",
     :setter-doc
       "Required. Human-readable decision guidelines, rubrics, or criteria evaluated\nagainst the shared `input`. At least one content block is required."}
    :gcp.genai.gaos.models.decisions/ChoiceQuestionInstructions]
   [:type {:read-only? true} [:= "choice"]]])

(global/include-registry! "gcp.genai.gaos.models.decisions.ChoiceQuestion"
                          {:gcp.genai.gaos.models.decisions/ChoiceQuestion
                             schema})