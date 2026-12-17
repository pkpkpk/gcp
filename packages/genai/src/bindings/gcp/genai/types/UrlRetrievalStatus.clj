;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UrlRetrievalStatus
  {:doc "The status of the URL retrieval."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.UrlRetrievalStatus"
   :gcp.dev/certification
     {:base-seed 1797517228034
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797517228034 :standard 1797517228035 :stress 1797517228036}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T14:20:28.831081815Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types UrlRetrievalStatus
            UrlRetrievalStatus$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for UrlRetrievalStatus.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/UrlRetrievalStatus.Known}
   "URL_RETRIEVAL_STATUS_UNSPECIFIED" "URL_RETRIEVAL_STATUS_SUCCESS"
   "URL_RETRIEVAL_STATUS_ERROR" "URL_RETRIEVAL_STATUS_PAYWALL"
   "URL_RETRIEVAL_STATUS_UNSAFE"])

(defn ^UrlRetrievalStatus from-edn
  [arg]
  (global/strict! :gcp.genai.types/UrlRetrievalStatus arg :from-edn)
  (UrlRetrievalStatus. arg))

(defn to-edn
  [^UrlRetrievalStatus arg]
  {:post [(global/strict! :gcp.genai.types/UrlRetrievalStatus % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The status of the URL retrieval.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/UrlRetrievalStatus}
   "URL_RETRIEVAL_STATUS_UNSPECIFIED" "URL_RETRIEVAL_STATUS_SUCCESS"
   "URL_RETRIEVAL_STATUS_ERROR" "URL_RETRIEVAL_STATUS_PAYWALL"
   "URL_RETRIEVAL_STATUS_UNSAFE"])

(global/include-registry! "gcp.genai.types.UrlRetrievalStatus"
                          {:gcp.genai.types/UrlRetrievalStatus schema,
                           :gcp.genai.types/UrlRetrievalStatus.Known
                             Known-schema})