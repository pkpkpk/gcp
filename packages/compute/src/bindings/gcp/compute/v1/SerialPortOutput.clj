;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SerialPortOutput
  {:doc
     "An instance serial console output.\n\nProtobuf type `google.cloud.compute.v1.SerialPortOutput`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.SerialPortOutput"
   :gcp.dev/certification
     {:base-seed 1798842833302
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842833302 :standard 1798842833303 :stress 1798842833304}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:53.306510747Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 SerialPortOutput
            SerialPortOutput$Builder]))

(declare from-edn to-edn)

(defn ^SerialPortOutput from-edn
  [arg]
  (global/strict! :gcp.compute.v1/SerialPortOutput arg :from-edn)
  (let [builder (SerialPortOutput/newBuilder)]
    (when (some? (get arg :contents))
      (.setContents builder (get arg :contents)))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :next)) (.setNext builder (long (get arg :next))))
    (when (some? (get arg :selfLink))
      (.setSelfLink builder (get arg :selfLink)))
    (when (some? (get arg :start)) (.setStart builder (long (get arg :start))))
    (.build builder)))

(defn to-edn
  [^SerialPortOutput arg]
  (when arg
    (let [res (cond-> {}
                (.hasContents arg) (assoc :contents (.getContents arg))
                (.hasKind arg) (assoc :kind (.getKind arg))
                (.hasNext arg) (assoc :next (.getNext arg))
                (.hasSelfLink arg) (assoc :selfLink (.getSelfLink arg))
                (.hasStart arg) (assoc :start (.getStart arg)))]
      (global/strict! :gcp.compute.v1/SerialPortOutput res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "An instance serial console output.\n\nProtobuf type `google.cloud.compute.v1.SerialPortOutput`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SerialPortOutput}
   [:contents
    {:optional true,
     :doc
       "[Output Only] The contents of the console output.\n\n`optional string contents = 506419994;`"}
    [:string {:gen/max 1}]]
   [:kind
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Type of the resource. Alwayscompute#serialPortOutput for serial port output.\n\n`optional string kind = 3292052;`"}
    [:string {:gen/max 1}]]
   [:next
    {:optional true,
     :doc
       "[Output Only] The position of the next byte of content, regardless of\nwhether the content exists, following the output returned in the `contents`\nproperty. Use this value in the next request as the start\nparameter.\n\n`optional int64 next = 3377907;`"}
    :i64]
   [:selfLink
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Server-defined URL for this resource.\n\n`optional string self_link = 456214797;`"}
    [:string {:gen/max 1}]]
   [:start
    {:optional true,
     :doc
       "The starting byte position of the output that was returned.\nThis should match the start parameter sent with the request.\nIf the serial console output exceeds the size of the buffer (1 MB), older\noutput is overwritten by newer content. The output start value will\nindicate the byte position of the output that was returned, which might be\ndifferent than the `start` value that was specified in the request.\n\n`optional int64 start = 109757538;`"}
    :i64]])

(global/include-registry! "gcp.compute.v1.SerialPortOutput"
                          {:gcp.compute.v1/SerialPortOutput schema})