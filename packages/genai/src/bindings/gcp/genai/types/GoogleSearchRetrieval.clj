;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GoogleSearchRetrieval
  {:doc "Tool to retrieve public web data for grounding, powered by Google."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GoogleSearchRetrieval"
   :gcp.dev/certification
     {:base-seed 1798637223570
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637223570 :standard 1798637223571 :stress 1798637223572}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:03.599967771Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.DynamicRetrievalConfig :as DynamicRetrievalConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types GoogleSearchRetrieval
            GoogleSearchRetrieval$Builder]))

(declare from-edn to-edn)

(defn ^GoogleSearchRetrieval from-edn
  [arg]
  (global/strict! :gcp.genai.types/GoogleSearchRetrieval arg :from-edn)
  (let [builder (GoogleSearchRetrieval/builder)]
    (when (some? (get arg :dynamicRetrievalConfig))
      (.dynamicRetrievalConfig builder
                               (DynamicRetrievalConfig/from-edn
                                 (get arg :dynamicRetrievalConfig))))
    (.build builder)))

(defn to-edn
  [^GoogleSearchRetrieval arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.dynamicRetrievalConfig arg))
                  (assoc :dynamicRetrievalConfig
                    (when (.isPresent (.dynamicRetrievalConfig arg))
                      (DynamicRetrievalConfig/to-edn
                        (.get (.dynamicRetrievalConfig arg))))))]
      (global/strict! :gcp.genai.types/GoogleSearchRetrieval res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Tool to retrieve public web data for grounding, powered by Google.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GoogleSearchRetrieval}
   [:dynamicRetrievalConfig
    {:optional true,
     :getter-doc
       "Specifies the dynamic retrieval configuration for the given source.",
     :setter-doc
       "Setter for dynamicRetrievalConfig.\n\n<p>dynamicRetrievalConfig: Specifies the dynamic retrieval configuration for the given\nsource."}
    :gcp.genai.types/DynamicRetrievalConfig]])

(global/include-registry! "gcp.genai.types.GoogleSearchRetrieval"
                          {:gcp.genai.types/GoogleSearchRetrieval schema})