;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.ChoiceQuestion
  {:doc
     "ChoiceQuestion\n\n<p>A single-select categorical decision question over mutually exclusive\noptions."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.decisions.ChoiceQuestion"
   :gcp.dev/certification
     {:base-seed 1798637237473
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637237473 :standard 1798637237474 :stress 1798637237475}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:17.527512581Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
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
    (when (seq (get arg :criteria))
      (.criteria builder (global/stringify-keys (get arg :criteria))))
    (when (some? (get arg :instructions))
      (.instructions builder
                     (ChoiceQuestionInstructions/from-edn (get arg
                                                               :instructions))))
    (.build builder)))

(defn to-edn
  [^ChoiceQuestion arg]
  (when arg
    (let [res (cond-> {:criteria (when (.isPresent (.criteria arg))
                                   (global/keywordize-keys (.get (.criteria
                                                                   arg)))),
                       :instructions (when (.isPresent (.instructions arg))
                                       (ChoiceQuestionInstructions/to-edn
                                         (.get (.instructions arg))))}
                (some->> (.type arg)
                         (not= ""))
                  (assoc :type (.type arg)))]
      (global/strict! :gcp.genai.gaos.models.decisions/ChoiceQuestion
                      res
                      :to-edn)
      res)))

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