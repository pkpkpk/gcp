;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GoogleSearch
  {:doc
     "GoogleSearch tool type. Tool to support Google Search in Model. Powered by Google."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.GoogleSearch"
   :gcp.dev/certification
     {:base-seed 1797534359265
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534359265 :standard 1797534359266 :stress 1797534359267}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:06:00.111587641Z"}}
  (:require [gcp.genai.types.Interval :as Interval]
            [gcp.genai.types.PhishBlockThreshold :as PhishBlockThreshold]
            [gcp.genai.types.SearchTypes :as SearchTypes]
            [gcp.global :as global])
  (:import [com.google.genai.types GoogleSearch GoogleSearch$Builder]))

(declare from-edn to-edn)

(defn ^GoogleSearch from-edn
  [arg]
  (global/strict! :gcp.genai.types/GoogleSearch arg :from-edn)
  (let [builder (GoogleSearch/builder)]
    (when (some? (get arg :blockingConfidence))
      (.blockingConfidence builder
                           (PhishBlockThreshold/from-edn
                             (get arg :blockingConfidence))))
    (when (seq (get arg :excludeDomains))
      (.excludeDomains builder (seq (get arg :excludeDomains))))
    (when (some? (get arg :searchTypes))
      (.searchTypes builder (SearchTypes/from-edn (get arg :searchTypes))))
    (when (some? (get arg :timeRangeFilter))
      (.timeRangeFilter builder (Interval/from-edn (get arg :timeRangeFilter))))
    (.build builder)))

(defn to-edn
  [^GoogleSearch arg]
  {:post [(global/strict! :gcp.genai.types/GoogleSearch % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.blockingConfidence arg))
        (assoc :blockingConfidence
          (when (.isPresent (.blockingConfidence arg))
            (PhishBlockThreshold/to-edn (.get (.blockingConfidence arg)))))
      (.isPresent (.excludeDomains arg))
        (assoc :excludeDomains
          (when (.isPresent (.excludeDomains arg))
            (seq (.get (.excludeDomains arg)))))
      (.isPresent (.searchTypes arg)) (assoc :searchTypes
                                        (when (.isPresent (.searchTypes arg))
                                          (SearchTypes/to-edn
                                            (.get (.searchTypes arg)))))
      (.isPresent (.timeRangeFilter arg))
        (assoc :timeRangeFilter
          (when (.isPresent (.timeRangeFilter arg))
            (Interval/to-edn (.get (.timeRangeFilter arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "GoogleSearch tool type. Tool to support Google Search in Model. Powered by Google.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GoogleSearch}
   [:blockingConfidence
    {:optional true,
     :getter-doc
       "Optional. Sites with confidence level chosen & above this value will be blocked from the search\nresults. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for blockingConfidence.\n\n<p>blockingConfidence: Optional. Sites with confidence level chosen & above this value will\nbe blocked from the search results. This field is not supported in Gemini API."}
    :gcp.genai.types/PhishBlockThreshold]
   [:excludeDomains
    {:optional true,
     :getter-doc
       "Optional. List of domains to be excluded from the search results. The default limit is 2000\ndomains. Example: [\"amazon.com\", \"facebook.com\"]. This field is not supported in Gemini API.",
     :setter-doc
       "Setter for excludeDomains.\n\n<p>excludeDomains: Optional. List of domains to be excluded from the search results. The\ndefault limit is 2000 domains. Example: [\"amazon.com\", \"facebook.com\"]. This field is not\nsupported in Gemini API."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:searchTypes
    {:optional true,
     :getter-doc
       "Optional. The set of search types to enable. If not set, web search is enabled by default.",
     :setter-doc
       "Setter for searchTypes.\n\n<p>searchTypes: Optional. The set of search types to enable. If not set, web search is\nenabled by default."}
    :gcp.genai.types/SearchTypes]
   [:timeRangeFilter
    {:optional true,
     :getter-doc
       "Optional. Filter search results to a specific time range. If customers set a start time, they\nmust set an end time (and vice versa). This field is not supported in Gemini platform.",
     :setter-doc
       "Setter for timeRangeFilter.\n\n<p>timeRangeFilter: Optional. Filter search results to a specific time range. If customers\nset a start time, they must set an end time (and vice versa). This field is not supported in\nGemini platform."}
    :gcp.genai.types/Interval]])

(global/include-registry! "gcp.genai.types.GoogleSearch"
                          {:gcp.genai.types/GoogleSearch schema})