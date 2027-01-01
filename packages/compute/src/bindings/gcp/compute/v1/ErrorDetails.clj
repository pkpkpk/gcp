;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ErrorDetails
  {:doc
     "<pre>\nContainer for structured error details providing additional context\nspecific to the encountered error code.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ErrorDetails}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.cloud.compute.v1.ErrorDetails"
   :gcp.dev/certification
     {:base-seed 1798810101421
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101421 :standard 1798810101422 :stress 1798810101423}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.439971611Z"}}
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
      "<pre>\nContainer for structured error details providing additional context\nspecific to the encountered error code.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ErrorDetails}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ErrorDetails}
   [:errorInfo
    {:optional true,
     :getter-doc
       "<pre>\nError information containing structured domain, reason, and metadata.\n</pre>\n\n<code>optional .google.cloud.compute.v1.ErrorInfo error_info = 25251973;</code>\n\n@return The errorInfo.",
     :setter-doc
       "<pre>\nError information containing structured domain, reason, and metadata.\n</pre>\n\n<code>optional .google.cloud.compute.v1.ErrorInfo error_info = 25251973;</code>"}
    :gcp.compute.v1/ErrorInfo]
   [:help
    {:optional true,
     :getter-doc
       "<pre>\nLinks and information to help the user resolve the error.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Help help = 3198785;</code>\n\n@return The help.",
     :setter-doc
       "<pre>\nLinks and information to help the user resolve the error.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Help help = 3198785;</code>"}
    :gcp.compute.v1/Help]
   [:localizedMessage
    {:optional true,
     :getter-doc
       "<pre>\nA localized human-readable error message intended for end users.\n</pre>\n\n<code>optional .google.cloud.compute.v1.LocalizedMessage localized_message = 404537155;</code>\n\n@return The localizedMessage.",
     :setter-doc
       "<pre>\nA localized human-readable error message intended for end users.\n</pre>\n\n<code>optional .google.cloud.compute.v1.LocalizedMessage localized_message = 404537155;\n</code>"}
    :gcp.compute.v1/LocalizedMessage]
   [:quotaInfo
    {:optional true,
     :getter-doc
       "<pre>\nDetails about quota limits and metrics when a quota is exceeded.\n</pre>\n\n<code>optional .google.cloud.compute.v1.QuotaExceededInfo quota_info = 93923861;</code>\n\n@return The quotaInfo.",
     :setter-doc
       "<pre>\nDetails about quota limits and metrics when a quota is exceeded.\n</pre>\n\n<code>optional .google.cloud.compute.v1.QuotaExceededInfo quota_info = 93923861;</code>"}
    :gcp.compute.v1/QuotaExceededInfo]])

(global/include-registry! "gcp.compute.v1.ErrorDetails"
                          {:gcp.compute.v1/ErrorDetails schema})