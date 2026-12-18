;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EnterpriseWebSearch
  {:doc
     "Tool to search public web data, powered by Vertex AI Search and Sec4 compliance. This data type\nis not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.EnterpriseWebSearch"
   :gcp.dev/certification
     {:base-seed 1797534337832
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534337832 :standard 1797534337833 :stress 1797534337834}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:05:38.758440041Z"}}
  (:require [gcp.genai.types.PhishBlockThreshold :as PhishBlockThreshold]
            [gcp.global :as global])
  (:import [com.google.genai.types EnterpriseWebSearch
            EnterpriseWebSearch$Builder]))

(declare from-edn to-edn)

(defn ^EnterpriseWebSearch from-edn
  [arg]
  (global/strict! :gcp.genai.types/EnterpriseWebSearch arg :from-edn)
  (let [builder (EnterpriseWebSearch/builder)]
    (when (some? (get arg :blockingConfidence))
      (.blockingConfidence builder
                           (PhishBlockThreshold/from-edn
                             (get arg :blockingConfidence))))
    (when (seq (get arg :excludeDomains))
      (.excludeDomains builder (seq (get arg :excludeDomains))))
    (.build builder)))

(defn to-edn
  [^EnterpriseWebSearch arg]
  {:post [(global/strict! :gcp.genai.types/EnterpriseWebSearch % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.blockingConfidence arg))
        (assoc :blockingConfidence
          (when (.isPresent (.blockingConfidence arg))
            (PhishBlockThreshold/to-edn (.get (.blockingConfidence arg)))))
      (.isPresent (.excludeDomains arg))
        (assoc :excludeDomains
          (when (.isPresent (.excludeDomains arg))
            (seq (.get (.excludeDomains arg))))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Tool to search public web data, powered by Vertex AI Search and Sec4 compliance. This data type\nis not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/EnterpriseWebSearch}
   [:blockingConfidence
    {:optional true,
     :getter-doc
       "Optional. Sites with confidence level chosen & above this value will be blocked from the search\nresults.",
     :setter-doc
       "Setter for blockingConfidence.\n\n<p>blockingConfidence: Optional. Sites with confidence level chosen & above this value will\nbe blocked from the search results."}
    :gcp.genai.types/PhishBlockThreshold]
   [:excludeDomains
    {:optional true,
     :getter-doc
       "Optional. List of domains to be excluded from the search results. The default limit is 2000\ndomains.",
     :setter-doc
       "Setter for excludeDomains.\n\n<p>excludeDomains: Optional. List of domains to be excluded from the search results. The\ndefault limit is 2000 domains."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.types.EnterpriseWebSearch"
                          {:gcp.genai.types/EnterpriseWebSearch schema})