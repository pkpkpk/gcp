;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ErrorDetails
  {:doc
     "Container for structured error details providing additional context\nspecific to the encountered error code.\n\nProtobuf type `google.cloud.compute.v1.ErrorDetails`"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.cloud.compute.v1.ErrorDetails"
   :gcp.dev/certification
     {:base-seed 1798842827886
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842827886 :standard 1798842827887 :stress 1798842827888}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:47.900041618Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.ErrorInfo :as ErrorInfo]
            [gcp.compute.v1.Help :as Help]
            [gcp.compute.v1.LocalizedMessage :as LocalizedMessage]
            [gcp.compute.v1.QuotaExceededInfo :as QuotaExceededInfo]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ErrorDetails ErrorDetails$Builder]))

(declare from-edn to-edn)

(defn ^ErrorDetails from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ErrorDetails arg :from-edn)
  (let [builder (ErrorDetails/newBuilder)]
    (when (some? (get arg :errorInfo))
      (.setErrorInfo builder (ErrorInfo/from-edn (get arg :errorInfo))))
    (when (some? (get arg :help))
      (.setHelp builder (Help/from-edn (get arg :help))))
    (when (some? (get arg :localizedMessage))
      (.setLocalizedMessage builder
                            (LocalizedMessage/from-edn
                              (get arg :localizedMessage))))
    (when (some? (get arg :quotaInfo))
      (.setQuotaInfo builder (QuotaExceededInfo/from-edn (get arg :quotaInfo))))
    (.build builder)))

(defn to-edn
  [^ErrorDetails arg]
  (when arg
    (let [res (cond-> {}
                (.hasErrorInfo arg) (assoc :errorInfo
                                      (ErrorInfo/to-edn (.getErrorInfo arg)))
                (.hasHelp arg) (assoc :help (Help/to-edn (.getHelp arg)))
                (.hasLocalizedMessage arg) (assoc :localizedMessage
                                             (LocalizedMessage/to-edn
                                               (.getLocalizedMessage arg)))
                (.hasQuotaInfo arg) (assoc :quotaInfo
                                      (QuotaExceededInfo/to-edn (.getQuotaInfo
                                                                  arg))))]
      (global/strict! :gcp.compute.v1/ErrorDetails res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Container for structured error details providing additional context\nspecific to the encountered error code.\n\nProtobuf type `google.cloud.compute.v1.ErrorDetails`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ErrorDetails}
   [:errorInfo
    {:optional true,
     :doc
       "Error information containing structured domain, reason, and metadata.\n\n`optional .google.cloud.compute.v1.ErrorInfo error_info = 25251973;`"}
    :gcp.compute.v1/ErrorInfo]
   [:help
    {:optional true,
     :doc
       "Links and information to help the user resolve the error.\n\n`optional .google.cloud.compute.v1.Help help = 3198785;`"}
    :gcp.compute.v1/Help]
   [:localizedMessage
    {:optional true,
     :doc
       "A localized human-readable error message intended for end users.\n\n`optional .google.cloud.compute.v1.LocalizedMessage localized_message = 404537155;`"}
    :gcp.compute.v1/LocalizedMessage]
   [:quotaInfo
    {:optional true,
     :doc
       "Details about quota limits and metrics when a quota is exceeded.\n\n`optional .google.cloud.compute.v1.QuotaExceededInfo quota_info = 93923861;`"}
    :gcp.compute.v1/QuotaExceededInfo]])

(global/include-registry! "gcp.compute.v1.ErrorDetails"
                          {:gcp.compute.v1/ErrorDetails schema})