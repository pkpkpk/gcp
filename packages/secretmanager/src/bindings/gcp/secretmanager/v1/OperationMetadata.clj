;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.OperationMetadata
  {:doc
     "Represents the metadata of the long-running operation.\n\nProtobuf type `google.cloud.secretmanager.v1.OperationMetadata`"
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.OperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798842894833
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842894833 :standard 1798842894834 :stress 1798842894835}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:54.842705601Z"}}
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
      "Represents progress information for operations involving multiple secret\nversions.\n\nProtobuf type `google.cloud.secretmanager.v1.OperationMetadata.Progress`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.secretmanager.v1/OperationMetadata.Progress}
   [:completedVersionCount
    {:optional true,
     :read-only true,
     :doc
       "Output only. Number of secret versions that have been successfully\nprocessed so far.\n\n`int32 completed_version_count = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i32]
   [:failedVersionCount
    {:optional true,
     :read-only true,
     :doc
       "Output only. Number of secret versions that failed to process.\n\n`int32 failed_version_count = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i32]
   [:totalVersionCount
    {:optional true,
     :read-only true,
     :doc
       "Output only. Provides the total number of secret versions to be processed\nby the operation.\n\n`int32 total_version_count = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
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
      "Represents the metadata of the long-running operation.\n\nProtobuf type `google.cloud.secretmanager.v1.OperationMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/OperationMetadata}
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
       "Output only. Time the operation was created.\n\n`.google.protobuf.Timestamp create_time = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:endTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Time the operation finished running.\n\n`.google.protobuf.Timestamp end_time = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:progress
    {:optional true,
     :read-only true,
     :doc
       "Output only. Represents the progress of the operation. This field is\npopulated for operations that involve processing multiple secret versions.\n\n`.google.cloud.secretmanager.v1.OperationMetadata.Progress progress = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:ref :gcp.secretmanager.v1/OperationMetadata.Progress]]
   [:requestedCancellation
    {:optional true,
     :read-only true,
     :doc
       "Output only. Identifies whether the user has requested cancellation\nof the operation. Operations that have been cancelled successfully\nhave\n[google.longrunning.Operation.error][google.longrunning.Operation.error]\nvalue with a [google.rpc.Status.code][google.rpc.Status.code] of `1`,\ncorresponding to `Code.CANCELLED`.\n\n`bool requested_cancellation = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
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

(global/include-registry! "gcp.secretmanager.v1.OperationMetadata"
                          {:gcp.secretmanager.v1/OperationMetadata schema,
                           :gcp.secretmanager.v1/OperationMetadata.Progress
                             Progress-schema})