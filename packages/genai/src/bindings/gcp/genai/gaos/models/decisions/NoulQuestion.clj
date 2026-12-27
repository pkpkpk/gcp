;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.NoulQuestion
  {:doc "NoulQuestion\n\n<p>A binary (true / false) decision question."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.decisions.NoulQuestion"
   :gcp.dev/certification
     {:base-seed 1798406111338
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406111338 :standard 1798406111339 :stress 1798406111340}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:15:13.763102499Z"}}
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
  {:post
     [(global/strict! :gcp.genai.gaos.models.decisions/NoulQuestion % :to-edn)]}
  (when arg
    (cond-> {:instructions (when (.isPresent (.instructions arg))
                             (NoulQuestionInstructions/to-edn
                               (.get (.instructions arg))))}
      (.isPresent (.criteria arg)) (assoc :criteria
                                     (when (.isPresent (.criteria arg))
                                       (NoulCriteria/to-edn (.get (.criteria
                                                                    arg)))))
      (some->> (.type arg)
               (not= ""))
        (assoc :type (.type arg)))))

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