;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UrlRetrievalStatus
  {:doc "The status of the URL retrieval."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.UrlRetrievalStatus"
   :gcp.dev/certification
     {:base-seed 1798637219115
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219115 :standard 1798637219116 :stress 1798637219117}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.117606969Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/UrlRetrievalStatus res :to-edn)
      res)))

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