;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SerialPortOutput
  {:doc
     "<pre>\nAn instance serial console output.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SerialPortOutput}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.SerialPortOutput"
   :gcp.dev/certification
     {:base-seed 1798810106231
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810106231 :standard 1798810106232 :stress 1798810106233}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:26.235854425Z"}}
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
      "<pre>\nAn instance serial console output.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SerialPortOutput}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SerialPortOutput}
   [:contents
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The contents of the console output.\n</pre>\n\n<code>optional string contents = 506419994;</code>\n\n@return The contents.",
     :setter-doc
       "<pre>\n[Output Only] The contents of the console output.\n</pre>\n\n<code>optional string contents = 506419994;</code>\n\n@param value The contents to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:kind
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Type of the resource. Alwayscompute#serialPortOutput for serial port output.\n</pre>\n\n<code>optional string kind = 3292052;</code>\n\n@return The kind."}
    [:string {:gen/max 1}]]
   [:next
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The position of the next byte of content, regardless of\nwhether the content exists, following the output returned in the `contents`\nproperty. Use this value in the next request as the start\nparameter.\n</pre>\n\n<code>optional int64 next = 3377907;</code>\n\n@return The next.",
     :setter-doc
       "<pre>\n[Output Only] The position of the next byte of content, regardless of\nwhether the content exists, following the output returned in the `contents`\nproperty. Use this value in the next request as the start\nparameter.\n</pre>\n\n<code>optional int64 next = 3377907;</code>\n\n@param value The next to set.\n@return This builder for chaining."}
    :i64]
   [:selfLink
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Server-defined URL for this resource.\n</pre>\n\n<code>optional string self_link = 456214797;</code>\n\n@return The selfLink."}
    [:string {:gen/max 1}]]
   [:start
    {:optional true,
     :getter-doc
       "<pre>\nThe starting byte position of the output that was returned.\nThis should match the start parameter sent with the request.\nIf the serial console output exceeds the size of the buffer (1 MB), older\noutput is overwritten by newer content. The output start value will\nindicate the byte position of the output that was returned, which might be\ndifferent than the `start` value that was specified in the request.\n</pre>\n\n<code>optional int64 start = 109757538;</code>\n\n@return The start.",
     :setter-doc
       "<pre>\nThe starting byte position of the output that was returned.\nThis should match the start parameter sent with the request.\nIf the serial console output exceeds the size of the buffer (1 MB), older\noutput is overwritten by newer content. The output start value will\nindicate the byte position of the output that was returned, which might be\ndifferent than the `start` value that was specified in the request.\n</pre>\n\n<code>optional int64 start = 109757538;</code>\n\n@param value The start to set.\n@return This builder for chaining."}
    :i64]])

(global/include-registry! "gcp.compute.v1.SerialPortOutput"
                          {:gcp.compute.v1/SerialPortOutput schema})