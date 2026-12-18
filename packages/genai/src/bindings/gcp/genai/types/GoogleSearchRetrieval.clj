;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GoogleSearchRetrieval
  {:doc "Tool to retrieve public web data for grounding, powered by Google."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.GoogleSearchRetrieval"
   :gcp.dev/certification
     {:base-seed 1797534363885
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534363885 :standard 1797534363886 :stress 1797534363887}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:04.783381151Z"}}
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
  {:post [(global/strict! :gcp.genai.types/GoogleSearchRetrieval % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.dynamicRetrievalConfig arg))
        (assoc :dynamicRetrievalConfig
          (when (.isPresent (.dynamicRetrievalConfig arg))
            (DynamicRetrievalConfig/to-edn (.get (.dynamicRetrievalConfig
                                                   arg))))))))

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