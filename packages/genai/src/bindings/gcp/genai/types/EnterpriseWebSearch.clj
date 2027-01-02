;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EnterpriseWebSearch
  {:doc
     "Tool to search public web data, powered by Vertex AI Search and Sec4 compliance. This data type\nis not supported in Gemini API."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.EnterpriseWebSearch"
   :gcp.dev/certification
     {:base-seed 1798842841268
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842841268 :standard 1798842841269 :stress 1798842841270}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:01.274216474Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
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
                      (seq (.get (.excludeDomains arg))))))]
      (global/strict! :gcp.genai.types/EnterpriseWebSearch res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Tool to search public web data, powered by Vertex AI Search and Sec4 compliance. This data type\nis not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/EnterpriseWebSearch}
   [:blockingConfidence
    {:optional true,
     :doc
       "Setter for blockingConfidence.\n\nblockingConfidence: Optional. Sites with confidence level chosen & above this value will\nbe blocked from the search results."}
    :gcp.genai.types/PhishBlockThreshold]
   [:excludeDomains
    {:optional true,
     :doc
       "Setter for excludeDomains.\n\nexcludeDomains: Optional. List of domains to be excluded from the search results. The\ndefault limit is 2000 domains."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.genai.types.EnterpriseWebSearch"
                          {:gcp.genai.types/EnterpriseWebSearch schema})