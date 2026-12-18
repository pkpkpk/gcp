;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ToolExaAiSearch
  {:doc
     "ExaAiSearch tool type. A tool that uses the Exa.ai search engine for grounding. This data type is\nnot supported in Gemini API."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.ToolExaAiSearch"
   :gcp.dev/certification
     {:base-seed 1797534369963
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534369963 :standard 1797534369964 :stress 1797534369965}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:10.812487113Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ToolExaAiSearch ToolExaAiSearch$Builder]))

(declare from-edn to-edn)

(defn ^ToolExaAiSearch from-edn
  [arg]
  (global/strict! :gcp.genai.types/ToolExaAiSearch arg :from-edn)
  (let [builder (ToolExaAiSearch/builder)]
    (when (some? (get arg :apiKey)) (.apiKey builder (get arg :apiKey)))
    (when (seq (get arg :customConfigs))
      (.customConfigs
        builder
        (into {} (map (fn [[k v]] [(name k) v])) (get arg :customConfigs))))
    (.build builder)))

(defn to-edn
  [^ToolExaAiSearch arg]
  {:post [(global/strict! :gcp.genai.types/ToolExaAiSearch % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.apiKey arg))
        (assoc :apiKey (when (.isPresent (.apiKey arg)) (.get (.apiKey arg))))
      (.isPresent (.customConfigs arg))
        (assoc :customConfigs
          (when (.isPresent (.customConfigs arg))
            (into {}
                  (map (fn [[k v]] [(keyword k) v]))
                  (.get (.customConfigs arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "ExaAiSearch tool type. A tool that uses the Exa.ai search engine for grounding. This data type is\nnot supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ToolExaAiSearch}
   [:apiKey
    {:optional true,
     :getter-doc "Required. The API key for ExaAiSearch.",
     :setter-doc
       "Setter for apiKey.\n\n<p>apiKey: Required. The API key for ExaAiSearch."}
    [:string {:min 1, :gen/max 1}]]
   [:customConfigs
    {:optional true,
     :getter-doc
       "Optional. This field can be used to pass any parameter from the Exa.ai Search API.",
     :setter-doc
       "Setter for customConfigs.\n\n<p>customConfigs: Optional. This field can be used to pass any parameter from the Exa.ai\nSearch API."}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]])

(global/include-registry! "gcp.genai.types.ToolExaAiSearch"
                          {:gcp.genai.types/ToolExaAiSearch schema})