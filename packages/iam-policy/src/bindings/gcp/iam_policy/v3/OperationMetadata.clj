;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.OperationMetadata
  {:doc
     "<pre>\nRepresents the metadata of the long-running operation.\n</pre>\n\nProtobuf type {@code google.iam.v3.OperationMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.OperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798637260604
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637260604 :standard 1798637260605 :stress 1798637260606}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:40.610902337Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.iam.v3 OperationMetadata OperationMetadata$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^OperationMetadata from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/OperationMetadata arg :from-edn)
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
      (global/strict! :gcp.iam-policy.v3/OperationMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents the metadata of the long-running operation.\n</pre>\n\nProtobuf type {@code google.iam.v3.OperationMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/OperationMetadata}
   [:apiVersion
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. API version used to start the operation.\n</pre>\n\n<code>string api_version = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The apiVersion."}
    [:string {:min 1, :gen/max 1}]]
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time the operation was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:endTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time the operation finished running.\n</pre>\n\n<code>.google.protobuf.Timestamp end_time = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The endTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:requestedCancellation
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Identifies whether the user has requested cancellation\nof the operation. Operations that have successfully been cancelled\nhave [Operation.error][] value with a\n[google.rpc.Status.code][google.rpc.Status.code] of 1, corresponding to\n`Code.CANCELLED`.\n</pre>\n\n<code>bool requested_cancellation = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The requestedCancellation."}
    :boolean]
   [:statusMessage
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Human-readable status of the operation, if any.\n</pre>\n\n<code>string status_message = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The statusMessage."}
    [:string {:min 1, :gen/max 1}]]
   [:target
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Server-defined resource path for the target of the\n</pre>\n\n<code>string target = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The target."}
    [:string {:min 1, :gen/max 1}]]
   [:verb
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Name of the verb executed by the operation.\n</pre>\n\n<code>string verb = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The verb."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.OperationMetadata"
                          {:gcp.iam-policy.v3/OperationMetadata schema})