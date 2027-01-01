;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.NoulQuestion
  {:doc "NoulQuestion\n\n<p>A binary (true / false) decision question."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.decisions.NoulQuestion"
   :gcp.dev/certification
     {:base-seed 1798637237705
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637237705 :standard 1798637237706 :stress 1798637237707}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:17.752658734Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.genai.gaos.models.decisions.NoulCriteria :as NoulCriteria]
            [gcp.genai.gaos.models.decisions.NoulQuestionInstructions :as
             NoulQuestionInstructions]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions NoulQuestion
            NoulQuestion$Builder]))

(declare from-edn to-edn)

(defn ^NoulQuestion from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/NoulQuestion arg :from-edn)
  (let [builder (NoulQuestion/builder)]
    (when (some? (get arg :criteria))
      (.criteria builder (NoulCriteria/from-edn (get arg :criteria))))
    (when (some? (get arg :instructions))
      (.instructions builder
                     (NoulQuestionInstructions/from-edn (get arg
                                                             :instructions))))
    (.build builder)))

(defn to-edn
  [^NoulQuestion arg]
  (when arg
    (let [res (cond-> {:instructions (when (.isPresent (.instructions arg))
                                       (NoulQuestionInstructions/to-edn
                                         (.get (.instructions arg))))}
                (.isPresent (.criteria arg))
                  (assoc :criteria
                    (when (.isPresent (.criteria arg))
                      (NoulCriteria/to-edn (.get (.criteria arg)))))
                (some->> (.type arg)
                         (not= ""))
                  (assoc :type (.type arg)))]
      (global/strict! :gcp.genai.gaos.models.decisions/NoulQuestion res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "NoulQuestion\n\n<p>A binary (true / false) decision question.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.decisions/NoulQuestion}
   [:criteria
    {:optional true,
     :getter-doc "Criteria descriptions for the `true` and `false` outcomes.",
     :setter-doc "Criteria descriptions for the `true` and `false` outcomes."}
    :gcp.genai.gaos.models.decisions/NoulCriteria]
   [:instructions
    {:getter-doc
       "Required. Human-readable decision guidelines, rubrics, or criteria evaluated\nagainst the shared `input`. At least one content block is required.",
     :setter-doc
       "Required. Human-readable decision guidelines, rubrics, or criteria evaluated\nagainst the shared `input`. At least one content block is required."}
    :gcp.genai.gaos.models.decisions/NoulQuestionInstructions]
   [:type {:read-only? true} [:= "noul"]]])

(global/include-registry! "gcp.genai.gaos.models.decisions.NoulQuestion"
                          {:gcp.genai.gaos.models.decisions/NoulQuestion
                             schema})