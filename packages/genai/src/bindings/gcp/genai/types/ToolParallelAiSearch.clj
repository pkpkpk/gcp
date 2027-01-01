;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ToolParallelAiSearch
  {:doc
     "ParallelAiSearch tool type. A tool that uses the Parallel.ai search engine for grounding. This\ndata type is not supported in Gemini API."
   :file-git-sha "5716305543f07985b191b54882156a8385f35ea0"
   :fqcn "com.google.genai.types.ToolParallelAiSearch"
   :gcp.dev/certification
     {:base-seed 1798637223809
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637223809 :standard 1798637223810 :stress 1798637223811}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:03.817218179Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ToolParallelAiSearch
            ToolParallelAiSearch$Builder]))

(declare from-edn to-edn)

(defn ^ToolParallelAiSearch from-edn
  [arg]
  (global/strict! :gcp.genai.types/ToolParallelAiSearch arg :from-edn)
  (let [builder (ToolParallelAiSearch/builder)]
    (when (some? (get arg :apiKey)) (.apiKey builder (get arg :apiKey)))
    (when (seq (get arg :customConfigs))
      (.customConfigs builder (global/stringify-keys (get arg :customConfigs))))
    (when (some? (get arg :enableDataRetention))
      (.enableDataRetention builder (get arg :enableDataRetention)))
    (when (some? (get arg :enableZeroDataRetention))
      (.enableZeroDataRetention builder (get arg :enableZeroDataRetention)))
    (.build builder)))

(defn to-edn
  [^ToolParallelAiSearch arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.apiKey arg)) (assoc :apiKey
                                             (when (.isPresent (.apiKey arg))
                                               (.get (.apiKey arg))))
                (.isPresent (.customConfigs arg))
                  (assoc :customConfigs
                    (when (.isPresent (.customConfigs arg))
                      (global/keywordize-keys (.get (.customConfigs arg)))))
                (.isPresent (.enableDataRetention arg))
                  (assoc :enableDataRetention
                    (when (.isPresent (.enableDataRetention arg))
                      (.get (.enableDataRetention arg))))
                (.isPresent (.enableZeroDataRetention arg))
                  (assoc :enableZeroDataRetention
                    (when (.isPresent (.enableZeroDataRetention arg))
                      (.get (.enableZeroDataRetention arg)))))]
      (global/strict! :gcp.genai.types/ToolParallelAiSearch res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "ParallelAiSearch tool type. A tool that uses the Parallel.ai search engine for grounding. This\ndata type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ToolParallelAiSearch}
   [:apiKey
    {:optional true,
     :getter-doc
       "Optional. The API key for ParallelAiSearch. If an API key is not provided, the system will\nattempt to verify access by checking for an active Parallel.ai subscription through the Google\nCloud Marketplace. See https://docs.parallel.ai/search/search-quickstart for more details.",
     :setter-doc
       "Setter for apiKey.\n\n<p>apiKey: Optional. The API key for ParallelAiSearch. If an API key is not provided, the\nsystem will attempt to verify access by checking for an active Parallel.ai subscription\nthrough the Google Cloud Marketplace. See https://docs.parallel.ai/search/search-quickstart\nfor more details."}
    [:string {:min 1, :gen/max 1}]]
   [:customConfigs
    {:optional true,
     :getter-doc
       "Optional. Custom configs for ParallelAiSearch. This field can be used to pass any parameter\nfrom the Parallel.ai Search API. See the Parallel.ai documentation for the full list of\navailable parameters and their usage: https://docs.parallel.ai/api-reference/search-beta/search\nCurrently only `source_policy`, `excerpts`, `max_results`, `mode`, `fetch_policy` can be set\nvia this field. For example: { \"source_policy\": { \"include_domains\": [\"google.com\",\n\"wikipedia.org\"], \"exclude_domains\": [\"example.com\"] }, \"fetch_policy\": { \"max_age_seconds\":\n3600 } }",
     :setter-doc
       "Setter for customConfigs.\n\n<p>customConfigs: Optional. Custom configs for ParallelAiSearch. This field can be used to\npass any parameter from the Parallel.ai Search API. See the Parallel.ai documentation for the\nfull list of available parameters and their usage:\nhttps://docs.parallel.ai/api-reference/search-beta/search Currently only `source_policy`,\n`excerpts`, `max_results`, `mode`, `fetch_policy` can be set via this field. For example: {\n\"source_policy\": { \"include_domains\": [\"google.com\", \"wikipedia.org\"], \"exclude_domains\":\n[\"example.com\"] }, \"fetch_policy\": { \"max_age_seconds\": 3600 } }"}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]
   [:enableDataRetention
    {:optional true,
     :getter-doc
       "Optional. Deprecated: Use `enable_zero_data_retention` instead. Instructs Vertex Grounding to\nuse Parallel's Zero Data Retention Marketplace product. If this value is \"false\" or omitted,\nthe Parallel Web Search for Grounding standard subscription will be used. If this value is\n\"true\", the Parallel Web Search for Grounding - ZDR subscription will be used.",
     :setter-doc
       "Setter for enableDataRetention.\n\n<p>enableDataRetention: Optional. Deprecated: Use `enable_zero_data_retention` instead.\nInstructs Vertex Grounding to use Parallel's Zero Data Retention Marketplace product. If this\nvalue is \"false\" or omitted, the Parallel Web Search for Grounding standard subscription will\nbe used. If this value is \"true\", the Parallel Web Search for Grounding - ZDR subscription\nwill be used."}
    :boolean]
   [:enableZeroDataRetention
    {:optional true,
     :getter-doc
       "Optional. Instructs Vertex Grounding to use Parallel's Zero Data Retention Marketplace product.\nIf this value is \"false\" or omitted, the Parallel Web Search for Grounding standard\nsubscription will be used. If this value is \"true\", the Parallel Web Search for Grounding - ZDR\nsubscription will be used.",
     :setter-doc
       "Setter for enableZeroDataRetention.\n\n<p>enableZeroDataRetention: Optional. Instructs Vertex Grounding to use Parallel's Zero Data\nRetention Marketplace product. If this value is \"false\" or omitted, the Parallel Web Search\nfor Grounding standard subscription will be used. If this value is \"true\", the Parallel Web\nSearch for Grounding - ZDR subscription will be used."}
    :boolean]])

(global/include-registry! "gcp.genai.types.ToolParallelAiSearch"
                          {:gcp.genai.types/ToolParallelAiSearch schema})