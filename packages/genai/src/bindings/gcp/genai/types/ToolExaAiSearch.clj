;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ToolExaAiSearch
  {:doc
     "ExaAiSearch tool type. A tool that uses the Exa.ai search engine for grounding. This data type is\nnot supported in Gemini API."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.ToolExaAiSearch"
   :gcp.dev/certification
     {:base-seed 1798637223770
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637223770 :standard 1798637223771 :stress 1798637223772}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:03.777696029Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ToolExaAiSearch ToolExaAiSearch$Builder]))

(declare from-edn to-edn)

(defn ^ToolExaAiSearch from-edn
  [arg]
  (global/strict! :gcp.genai.types/ToolExaAiSearch arg :from-edn)
  (let [builder (ToolExaAiSearch/builder)]
    (when (some? (get arg :apiKey)) (.apiKey builder (get arg :apiKey)))
    (when (seq (get arg :customConfigs))
      (.customConfigs builder (global/stringify-keys (get arg :customConfigs))))
    (.build builder)))

(defn to-edn
  [^ToolExaAiSearch arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.apiKey arg)) (assoc :apiKey
                                             (when (.isPresent (.apiKey arg))
                                               (.get (.apiKey arg))))
                (.isPresent (.customConfigs arg))
                  (assoc :customConfigs
                    (when (.isPresent (.customConfigs arg))
                      (global/keywordize-keys (.get (.customConfigs arg))))))]
      (global/strict! :gcp.genai.types/ToolExaAiSearch res :to-edn)
      res)))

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