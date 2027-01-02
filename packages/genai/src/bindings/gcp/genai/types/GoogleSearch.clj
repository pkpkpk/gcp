;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.GoogleSearch
  {:doc
     "GoogleSearch tool type. Tool to support Google Search in Model. Powered by Google."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.GoogleSearch"
   :gcp.dev/certification
     {:base-seed 1798842842221
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842842221 :standard 1798842842222 :stress 1798842842223}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:02.232454107Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.blockingConfidence arg))
                  (assoc :blockingConfidence
                    (when (.isPresent (.blockingConfidence arg))
                      (PhishBlockThreshold/to-edn (.get (.blockingConfidence
                                                          arg)))))
                (.isPresent (.excludeDomains arg))
                  (assoc :excludeDomains
                    (when (.isPresent (.excludeDomains arg))
                      (seq (.get (.excludeDomains arg)))))
                (.isPresent (.searchTypes arg))
                  (assoc :searchTypes
                    (when (.isPresent (.searchTypes arg))
                      (SearchTypes/to-edn (.get (.searchTypes arg)))))
                (.isPresent (.timeRangeFilter arg))
                  (assoc :timeRangeFilter
                    (when (.isPresent (.timeRangeFilter arg))
                      (Interval/to-edn (.get (.timeRangeFilter arg))))))]
      (global/strict! :gcp.genai.types/GoogleSearch res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "GoogleSearch tool type. Tool to support Google Search in Model. Powered by Google.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/GoogleSearch}
   [:blockingConfidence
    {:optional true,
     :doc
       "Setter for blockingConfidence.\n\nblockingConfidence: Optional. Sites with confidence level chosen & above this value will\nbe blocked from the search results. This field is not supported in Gemini API."}
    :gcp.genai.types/PhishBlockThreshold]
   [:excludeDomains
    {:optional true,
     :doc
       "Setter for excludeDomains.\n\nexcludeDomains: Optional. List of domains to be excluded from the search results. The\ndefault limit is 2000 domains. Example: [\"amazon.com\", \"facebook.com\"]. This field is not\nsupported in Gemini API."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:searchTypes
    {:optional true,
     :doc
       "Setter for searchTypes.\n\nsearchTypes: Optional. The set of search types to enable. If not set, web search is\nenabled by default."}
    :gcp.genai.types/SearchTypes]
   [:timeRangeFilter
    {:optional true,
     :doc
       "Setter for timeRangeFilter.\n\ntimeRangeFilter: Optional. Filter search results to a specific time range. If customers\nset a start time, they must set an end time (and vice versa). This field is not supported in\nGemini platform."}
    :gcp.genai.types/Interval]])

(global/include-registry! "gcp.genai.types.GoogleSearch"
                          {:gcp.genai.types/GoogleSearch schema})