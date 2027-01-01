;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.OperationMetadata
  {:doc
     "<pre>\nRepresents the metadata of the long-running operation.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.OperationMetadata}"
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.OperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798637266180
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637266180 :standard 1798637266181 :stress 1798637266182}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:46.188620401Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 OperationMetadata
            OperationMetadata$Builder OperationMetadata$Progress
            OperationMetadata$Progress$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn Progress-from-edn Progress-to-edn)

(defn ^OperationMetadata$Progress Progress-from-edn
  [arg]
  (let [builder (OperationMetadata$Progress/newBuilder)]
    (when (some? (get arg :completedVersionCount))
      (.setCompletedVersionCount builder
                                 (int (get arg :completedVersionCount))))
    (when (some? (get arg :failedVersionCount))
      (.setFailedVersionCount builder (int (get arg :failedVersionCount))))
    (when (some? (get arg :totalVersionCount))
      (.setTotalVersionCount builder (int (get arg :totalVersionCount))))
    (.build builder)))

(defn Progress-to-edn
  [^OperationMetadata$Progress arg]
  (when arg
    (cond-> {}
      (.getCompletedVersionCount arg) (assoc :completedVersionCount
                                        (.getCompletedVersionCount arg))
      (.getFailedVersionCount arg) (assoc :failedVersionCount
                                     (.getFailedVersionCount arg))
      (.getTotalVersionCount arg) (assoc :totalVersionCount
                                    (.getTotalVersionCount arg)))))

(def Progress-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents progress information for operations involving multiple secret\nversions.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.OperationMetadata.Progress}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.secretmanager.v1/OperationMetadata.Progress}
   [:completedVersionCount
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Number of secret versions that have been successfully\nprocessed so far.\n</pre>\n\n<code>int32 completed_version_count = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The completedVersionCount."}
    :i32]
   [:failedVersionCount
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Number of secret versions that failed to process.\n</pre>\n\n<code>int32 failed_version_count = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The failedVersionCount."}
    :i32]
   [:totalVersionCount
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Provides the total number of secret versions to be processed\nby the operation.\n</pre>\n\n<code>int32 total_version_count = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The totalVersionCount."}
    :i32]])

(defn ^OperationMetadata from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/OperationMetadata arg :from-edn)
  (let [builder (OperationMetadata/newBuilder)]
    (when (some? (get arg :apiVersion))
      (.setApiVersion builder (get arg :apiVersion)))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :endTime))
      (.setEndTime builder (protobuf/Timestamp-from-edn (get arg :endTime))))
    (when (some? (get arg :progress))
      (.setProgress builder (Progress-from-edn (get arg :progress))))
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
                (.hasProgress arg) (assoc :progress
                                     (Progress-to-edn (.getProgress arg)))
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
      (global/strict! :gcp.secretmanager.v1/OperationMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents the metadata of the long-running operation.\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.OperationMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/OperationMetadata}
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
       "<pre>\nOutput only. Time the operation was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:endTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Time the operation finished running.\n</pre>\n\n<code>.google.protobuf.Timestamp end_time = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The endTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:progress
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Represents the progress of the operation. This field is\npopulated for operations that involve processing multiple secret versions.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.OperationMetadata.Progress progress = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The progress."}
    [:ref :gcp.secretmanager.v1/OperationMetadata.Progress]]
   [:requestedCancellation
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Identifies whether the user has requested cancellation\nof the operation. Operations that have been cancelled successfully\nhave\n[google.longrunning.Operation.error][google.longrunning.Operation.error]\nvalue with a [google.rpc.Status.code][google.rpc.Status.code] of `1`,\ncorresponding to `Code.CANCELLED`.\n</pre>\n\n<code>bool requested_cancellation = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The requestedCancellation."}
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
       "<pre>\nOutput only. Server-defined resource path for the target of the operation.\n</pre>\n\n<code>string target = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The target."}
    [:string {:min 1, :gen/max 1}]]
   [:verb
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Name of the verb executed by the operation.\n</pre>\n\n<code>string verb = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The verb."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.OperationMetadata"
                          {:gcp.secretmanager.v1/OperationMetadata schema,
                           :gcp.secretmanager.v1/OperationMetadata.Progress
                             Progress-schema})