(ns gcp.logging.custom.LogEntry
  {:fqcn "com.google.cloud.logging.LogEntry"}
  (:require [gcp.foreign.com.google.cloud :as cloud]
            [gcp.global :as g]
            [gcp.logging.HttpRequest :as HttpRequest]
            [gcp.logging.Operation :as Operation]
            [gcp.logging.SourceLocation :as SourceLocation]
            [gcp.logging.custom.LogDestinationName :as LogDestinationName]
            [gcp.logging.custom.Payload :as Payload])
  (:import (com.google.cloud.logging LogEntry Severity)))

(def schema
  [:or
   {:gcp/key :gcp.logging/LogEntry}
   (g/instance-schema com.google.cloud.logging.LogEntry)
   [:map {:closed true}
    [:payload Payload/schema]
    [:destination {:optional true} LogDestinationName/schema]
    [:httpRequest {:optional true} HttpRequest/schema]
    [:insertId {:optional true} :string]
    [:labels {:optional true} [:map-of :string :string]]
    [:logName {:optional true} :string]
    [:operation {:optional true} Operation/schema]
    [:receiveTimestamp {:optional true} [:or inst? :int]]
    [:resource {:optional true} :gcp.foreign.com.google.cloud/MonitoredResource]
    [:severity {:optional true} [:enum "NONE" "DEFAULT" "DEBUG" "INFO" "NOTICE" "WARNING" "ERROR" "CRITICAL" "ALERT" "EMERGENCY"]]
    [:sourceLocation {:optional true} SourceLocation/schema]
    [:spanId {:optional true} any?]
    [:timestamp {:optional true} any?]
    [:trace {:optional true} any?]
    [:traceSampled {:optional true} :boolean]]])

(defn ^LogEntry from-edn
  [arg]
  (g/strict! schema arg)
  (if (instance? LogEntry arg)
    arg
    (let [{:keys [logName resource payload timestamp receiveTimestamp
                  severity insertId httpRequest labels operation trace spanId
                  traceSampled sourceLocation destination]} arg
          builder (LogEntry/newBuilder (Payload/from-edn payload))]
      (some->> destination LogDestinationName/from-edn (.setDestination builder))
      (some->> httpRequest HttpRequest/from-edn (.setHttpRequest builder))
      (some->> insertId (.setInsertId builder))
      (some->> labels (.setLabels builder))
      (some->> logName (.setLogName builder))
      (some->> operation Operation/from-edn (.setOperation builder))
      (some->> receiveTimestamp (.setReceiveTimestamp builder))
      (some->> resource cloud/MonitoredResource-from-edn (.setResource builder))
      (some->> severity Severity/valueOf (.setSeverity builder))
      (some->> sourceLocation SourceLocation/from-edn (.setSourceLocation builder))
      (some->> spanId (.setSpanId builder))
      (some->> trace (.setTrace builder))
      (some->> timestamp (.setTimestamp builder))
      (some->> traceSampled (.setTraceSampled builder))
      (.build builder))))

(defn to-edn [^LogEntry arg]
  (cond-> {:payload (Payload/to-edn (.getPayload arg))}

    (.getDestination arg)
    (assoc :destination (LogDestinationName/to-edn (.getDestination arg)))

    (.getHttpRequest arg)
    (assoc :httpRequest (HttpRequest/to-edn (.getHttpRequest arg)))

    (.getInsertId arg)
    (assoc :insertId (.getInsertId arg))

    (seq (.getLabels arg))
    (assoc :labels (into {} (.getLabels arg)))

    (.getLogName arg)
    (assoc :logName (.getLogName arg))

    (.getOperation arg)
    (assoc :operation (Operation/to-edn (.getOperation arg)))

    (.getInstantReceiveTimestamp arg)
    (assoc :receiveTimestamp (.getInstantReceiveTimestamp arg))

    (.getResource arg)
    (assoc :resource (cloud/MonitoredResource-to-edn (.getResource arg)))

    (some? (.getSeverity arg))
    (assoc :severity (.name (.getSeverity arg)))

    (.getSourceLocation arg)
    (assoc :sourceLocation (SourceLocation/to-edn (.getSourceLocation arg)))

    (.getSpanId arg)
    (assoc :spanId (.getSpanId arg))

    (.getInstantTimestamp arg)
    (assoc :timestamp (.getInstantTimestamp arg))

    (.getTrace arg)
    (assoc :trace (.getTrace arg))

    (some? (.getTraceSampled arg))
    (assoc :traceSampled (.getTraceSampled arg))))

(g/include-registry! "gcp.logging.LogEntry" {:gcp.logging/LogEntry schema})
