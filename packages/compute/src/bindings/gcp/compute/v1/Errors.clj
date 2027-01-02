;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Errors
  {:doc
     "Represents a single error encountered during the processing of an\noperation.\n\nProtobuf type `google.cloud.compute.v1.Errors`"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.cloud.compute.v1.Errors"
   :gcp.dev/certification
     {:base-seed 1798842827932
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842827932 :standard 1798842827933 :stress 1798842827934}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:47.952310246Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.compute.v1.ErrorDetails :as ErrorDetails]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Errors Errors$Builder]))

(declare from-edn to-edn)

(defn ^Errors from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Errors arg :from-edn)
  (let [builder (Errors/newBuilder)]
    (when (some? (get arg :code)) (.setCode builder (get arg :code)))
    (when (seq (get arg :errorDetails))
      (.addAllErrorDetails builder
                           (mapv ErrorDetails/from-edn
                             (get arg :errorDetails))))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :message)) (.setMessage builder (get arg :message)))
    (.build builder)))

(defn to-edn
  [^Errors arg]
  (when arg
    (let [res (cond-> {}
                (.hasCode arg) (assoc :code (.getCode arg))
                (seq (.getErrorDetailsList arg))
                  (assoc :errorDetails
                    (mapv ErrorDetails/to-edn (.getErrorDetailsList arg)))
                (.hasLocation arg) (assoc :location (.getLocation arg))
                (.hasMessage arg) (assoc :message (.getMessage arg)))]
      (global/strict! :gcp.compute.v1/Errors res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents a single error encountered during the processing of an\noperation.\n\nProtobuf type `google.cloud.compute.v1.Errors`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Errors}
   [:code
    {:optional true,
     :doc
       "[Output Only] The error type identifier for this error.\n\n`optional string code = 3059181;`"}
    [:string {:gen/max 1}]]
   [:errorDetails
    {:optional true,
     :doc
       "[Output Only] An optional list of messages that contain the error\ndetails. There is a set of defined message types to use for providing\ndetails.The syntax depends on the error code. For example,\nQuotaExceededInfo will have details when the error code is\nQUOTA_EXCEEDED.\n\n`repeated .google.cloud.compute.v1.ErrorDetails error_details = 274653963;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/ErrorDetails]]
   [:location
    {:optional true,
     :doc
       "[Output Only] Indicates the field in the request that caused the error.\nThis property is optional.\n\n`optional string location = 290430901;`"}
    [:string {:gen/max 1}]]
   [:message
    {:optional true,
     :doc
       "[Output Only] An optional, human-readable error message.\n\n`optional string message = 418054151;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Errors"
                          {:gcp.compute.v1/Errors schema})