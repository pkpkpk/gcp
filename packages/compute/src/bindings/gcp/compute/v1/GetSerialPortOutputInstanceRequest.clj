;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetSerialPortOutputInstanceRequest
  {:doc
     "A request message for Instances.GetSerialPortOutput. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetSerialPortOutputInstanceRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetSerialPortOutputInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798842828746
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842828746 :standard 1798842828747 :stress 1798842828748}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:48.751007546Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetSerialPortOutputInstanceRequest
            GetSerialPortOutputInstanceRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetSerialPortOutputInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetSerialPortOutputInstanceRequest
                  arg
                  :from-edn)
  (let [builder (GetSerialPortOutputInstanceRequest/newBuilder)]
    (when (some? (get arg :instance))
      (.setInstance builder (get arg :instance)))
    (when (some? (get arg :port)) (.setPort builder (int (get arg :port))))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :start)) (.setStart builder (long (get arg :start))))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^GetSerialPortOutputInstanceRequest arg]
  (when arg
    (let [res (cond-> {:instance (.getInstance arg),
                       :project (.getProject arg),
                       :zone (.getZone arg)}
                (.hasPort arg) (assoc :port (.getPort arg))
                (.hasStart arg) (assoc :start (.getStart arg)))]
      (global/strict! :gcp.compute.v1/GetSerialPortOutputInstanceRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Instances.GetSerialPortOutput. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetSerialPortOutputInstanceRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetSerialPortOutputInstanceRequest}
   [:instance
    {:doc
       "Name of the instance for this request.\n\n`string instance = 18257045 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:port
    {:optional true,
     :doc
       "Specifies which COM or serial port to retrieve data from.\n\n`optional int32 port = 3446913;`"}
    :i32]
   [:project
    {:doc
       "Project ID for this request.\n\n`string project = 227560217 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:start
    {:optional true,
     :doc
       "Specifies the starting byte position of the output to return. To start with\nthe first byte of output to the specified port, omit this field or set it\nto `0`.\n\nIf the output for that byte position is available, this field matches the\n`start` parameter sent with the request. If the amount of serial console\noutput exceeds the size of the buffer (1 MB), the oldest output is\ndiscarded and is no longer available. If the requested start position\nrefers to discarded output, the start position is adjusted to the oldest\noutput still available, and the adjusted start position is returned as the\n`start` property value.\n\nYou can also provide a negative start position, which translates to the\nmost recent number of bytes written to the serial port. For example, -3 is\ninterpreted as the most recent 3 bytes written to the serial console. Note\nthat the negative start is bounded by the retained buffer size, and the\nreturned serial console output will not exceed the max buffer size.\n\n`optional int64 start = 109757538;`"}
    :i64]
   [:zone
    {:doc
       "The name of the zone for this request.\n\n`string zone = 3744684 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GetSerialPortOutputInstanceRequest"
                          {:gcp.compute.v1/GetSerialPortOutputInstanceRequest
                             schema})