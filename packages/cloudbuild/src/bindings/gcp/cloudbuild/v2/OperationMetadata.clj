;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.OperationMetadata
  {:doc
     "Represents the metadata of the long-running operation.\n\nProtobuf type `google.devtools.cloudbuild.v2.OperationMetadata`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.OperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798854189074
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854189074 :standard 1798854189075 :stress 1798854189076}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:09.080532959Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 OperationMetadata
            OperationMetadata$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^OperationMetadata from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/OperationMetadata arg :from-edn)
  (let [builder (OperationMetadata/newBuilder)]
    (when (some? (get arg :apiVersion))
      (.setApiVersion builder (get arg :apiVersion)))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :endTime))
      (.setEndTime builder (protobuf/Timestamp-from-edn (get arg :endTime))))
    (when (some? (get arg :requestedCancellation))
      (.setRequestedCancellation builder (get arg :requestedCancellation)))
    (when (some? (get arg :statusMessage))
      (.setStatusMessage builder (get arg :statusMessage)))
    (when (some? (get arg :target)) (.setTarget builder (get arg :target)))
    (when (some? (get arg :verb)) (.setVerb builder (get arg :verb)))
    (.build builder)))

(defn to-edn
  [^OperationMetadata arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getApiVersion arg)
                         (not= ""))
                  (assoc :apiVersion (.getApiVersion arg))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (.hasEndTime arg)
                  (assoc :endTime (protobuf/Timestamp-to-edn (.getEndTime arg)))
                (.getRequestedCancellation arg)
                  (assoc :requestedCancellation (.getRequestedCancellation arg))
                (some->> (.getStatusMessage arg)
                         (not= ""))
                  (assoc :statusMessage (.getStatusMessage arg))
                (some->> (.getTarget arg)
                         (not= ""))
                  (assoc :target (.getTarget arg))
                (some->> (.getVerb arg)
                         (not= ""))
                  (assoc :verb (.getVerb arg)))]
      (global/strict! :gcp.cloudbuild.v2/OperationMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents the metadata of the long-running operation.\n\nProtobuf type `google.devtools.cloudbuild.v2.OperationMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/OperationMetadata}
   [:apiVersion
    {:optional true,
     :read-only true,
     :doc
       "Output only. API version used to start the operation.\n\n`string api_version = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time the operation was created.\n\n`.google.protobuf.Timestamp create_time = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:endTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time the operation finished running.\n\n`.google.protobuf.Timestamp end_time = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:requestedCancellation
    {:optional true,
     :read-only true,
     :doc
       "Output only. Identifies whether the user has requested cancellation\nof the operation. Operations that have successfully been cancelled\nhave [Operation.error][] value with a\n[google.rpc.Status.code][google.rpc.Status.code] of 1, corresponding to\n`Code.CANCELLED`.\n\n`bool requested_cancellation = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :boolean]
   [:statusMessage
    {:optional true,
     :read-only true,
     :doc
       "Output only. Human-readable status of the operation, if any.\n\n`string status_message = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:target
    {:optional true,
     :read-only true,
     :doc
       "Output only. Server-defined resource path for the target of the operation.\n\n`string target = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:verb
    {:optional true,
     :read-only true,
     :doc
       "Output only. Name of the verb executed by the operation.\n\n`string verb = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.OperationMetadata"
                          {:gcp.cloudbuild.v2/OperationMetadata schema})