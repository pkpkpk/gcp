;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.decisions.Input
  {:doc
     "Input\n\n<p>Required. Shared input prefix evaluated once across all decision questions."
   :file-git-sha "237e9a307db588cbf40d4051fdc717970b6165be"
   :fqcn "com.google.genai.gaos.models.decisions.Input"
   :gcp.dev/certification
     {:base-seed 1798637241360
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637241360 :standard 1798637241361 :stress 1798637241362}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:21.503080041Z"}}
  (:refer-clojure :only
                  [and cond contains? declare defn ex-info get let map? mapv
                   string? when])
  (:require [gcp.genai.gaos.models.decisions.DecisionInputContent :as
             DecisionInputContent]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.decisions Input]))

(declare from-edn to-edn)

(defn ^Input from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.decisions/Input arg :from-edn)
  (cond (gcp.global/valid? :gcp.genai.gaos.models.decisions/DecisionInputContent
                           arg)
          (Input/of (DecisionInputContent/from-edn arg))
        (and (map? arg)
             (contains? arg :value)
             (gcp.global/valid?
               :gcp.genai.gaos.models.decisions/DecisionInputContent
               (get arg :value)))
          (Input/of (DecisionInputContent/from-edn (get arg :value)))
        (gcp.global/valid?
          [:sequential :gcp.genai.gaos.models.decisions/DecisionInputContent]
          arg)
          (Input/of (mapv DecisionInputContent/from-edn arg))
        (and (map? arg)
             (contains? arg :value)
             (gcp.global/valid?
               [:sequential
                :gcp.genai.gaos.models.decisions/DecisionInputContent]
               (get arg :value)))
          (Input/of (mapv DecisionInputContent/from-edn (get arg :value)))
        (string? arg) (Input/of arg)
        (and (map? arg) (contains? arg :value) (string? (get arg :value)))
          (Input/of (get arg :value))
        true (ex-info "failed to match edn for static-factory cond body"
                      {:arg arg, :key :gcp.genai.gaos.models.decisions/Input})))

(defn to-edn
  [^Input arg]
  (when arg
    (let [res
            (cond
              (.isPresent (.decisionInputContent arg))
                {:value (when (.isPresent (.decisionInputContent arg))
                          (DecisionInputContent/to-edn
                            (.get (.decisionInputContent arg))))}
              (.isPresent (.arrayOfDecisionInputContent arg))
                {:value (when (.isPresent (.arrayOfDecisionInputContent arg))
                          (mapv DecisionInputContent/to-edn
                            (.get (.arrayOfDecisionInputContent arg))))}
              (.isPresent (.string arg))
                {:value (when (.isPresent (.string arg)) (.get (.string arg)))}
              :else (throw (clojure.core/ex-info
                             "failed to match edn for static-factory cond body"
                             {:key :gcp.genai.gaos.models.decisions/Input,
                              :arg arg})))]
      (global/strict! :gcp.genai.gaos.models.decisions/Input res :to-edn)
      res)))

(def schema
  [:or
   {:closed true,
    :doc
      "Input\n\n<p>Required. Shared input prefix evaluated once across all decision questions.",
    :gcp/category :static-factory,
    :gcp/key :gcp.genai.gaos.models.decisions/Input}
   :gcp.genai.gaos.models.decisions/DecisionInputContent
   [:map {:closed true}
    [:value :gcp.genai.gaos.models.decisions/DecisionInputContent]]
   [:sequential {:min 1, :gen/max 2}
    :gcp.genai.gaos.models.decisions/DecisionInputContent]
   [:map {:closed true}
    [:value
     [:sequential {:min 1, :gen/max 2}
      :gcp.genai.gaos.models.decisions/DecisionInputContent]]]
   [:string {:min 1, :gen/max 1}]
   [:map {:closed true} [:value [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.gaos.models.decisions.Input"
                          {:gcp.genai.gaos.models.decisions/Input schema})