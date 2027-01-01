;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.Condition
  {:doc
     "<pre>\nDefines a status condition for a resource.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Condition}"
   :file-git-sha "3608a7545e1fa9b1094ae19c3397e292e4d43982"
   :fqcn "com.google.cloud.run.v2.Condition"
   :gcp.dev/certification
     {:base-seed 1798637206303
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637206303 :standard 1798637206304 :stress 1798637206305}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:46.332293160Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.run.v2 Condition Condition$Builder
            Condition$CommonReason Condition$ExecutionReason
            Condition$InstanceReason Condition$ReasonsCase
            Condition$RevisionReason Condition$Severity Condition$State]
           [com.google.protobuf Timestamp]))

(declare from-edn
         to-edn
         State-from-edn
         State-to-edn
         Severity-from-edn
         Severity-to-edn
         CommonReason-from-edn
         CommonReason-to-edn
         RevisionReason-from-edn
         RevisionReason-to-edn
         ExecutionReason-from-edn
         ExecutionReason-to-edn
         InstanceReason-from-edn
         InstanceReason-to-edn
         ReasonsCase-from-edn
         ReasonsCase-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nRepresents the possible Condition states.\n</pre>\n\nProtobuf enum {@code google.cloud.run.v2.Condition.State}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/Condition.State} "STATE_UNSPECIFIED"
   "CONDITION_PENDING" "CONDITION_RECONCILING" "CONDITION_FAILED"
   "CONDITION_SUCCEEDED"])

(def Severity-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nRepresents the severity of the condition failures.\n</pre>\n\nProtobuf enum {@code google.cloud.run.v2.Condition.Severity}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/Condition.Severity} "SEVERITY_UNSPECIFIED" "ERROR"
   "WARNING" "INFO"])

(def CommonReason-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nReasons common to all types of conditions.\n</pre>\n\nProtobuf enum {@code google.cloud.run.v2.Condition.CommonReason}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/Condition.CommonReason} "COMMON_REASON_UNDEFINED"
   "UNKNOWN" "REVISION_FAILED" "PROGRESS_DEADLINE_EXCEEDED" "CONTAINER_MISSING"
   "CONTAINER_PERMISSION_DENIED" "CONTAINER_IMAGE_UNAUTHORIZED"
   "CONTAINER_IMAGE_AUTHORIZATION_CHECK_FAILED"
   "ENCRYPTION_KEY_PERMISSION_DENIED" "ENCRYPTION_KEY_CHECK_FAILED"
   "SECRETS_ACCESS_CHECK_FAILED" "WAITING_FOR_OPERATION" "IMMEDIATE_RETRY"
   "POSTPONED_RETRY" "INTERNAL" "VPC_NETWORK_NOT_FOUND"])

(def RevisionReason-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nReasons specific to Revision resource.\n</pre>\n\nProtobuf enum {@code google.cloud.run.v2.Condition.RevisionReason}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/Condition.RevisionReason} "REVISION_REASON_UNDEFINED"
   "PENDING" "RESERVE" "RETIRED" "RETIRING" "RECREATING"
   "HEALTH_CHECK_CONTAINER_ERROR" "CUSTOMIZED_PATH_RESPONSE_PENDING"
   "MIN_INSTANCES_NOT_PROVISIONED" "ACTIVE_REVISION_LIMIT_REACHED"
   "NO_DEPLOYMENT" "HEALTH_CHECK_SKIPPED" "MIN_INSTANCES_WARMING"])

(def ExecutionReason-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nReasons specific to Execution resource.\n</pre>\n\nProtobuf enum {@code google.cloud.run.v2.Condition.ExecutionReason}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/Condition.ExecutionReason} "EXECUTION_REASON_UNDEFINED"
   "JOB_STATUS_SERVICE_POLLING_ERROR" "NON_ZERO_EXIT_CODE" "CANCELLED"
   "CANCELLING" "DELETED" "DELAYED_START_PENDING"
   "DELAYED_EXECUTION_EXCEEDING_DURATION_LIMIT"])

(def InstanceReason-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nReasons specific to Instance resource.\n</pre>\n\nProtobuf enum {@code google.cloud.run.v2.Condition.InstanceReason}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/Condition.InstanceReason} "INSTANCE_REASON_UNSPECIFIED"
   "INSTANCE_DELETED" "INSTANCE_STOPPED" "INSTANCE_STOPPING"
   "INSTANCE_NON_ZERO_EXIT_CODE"])

(def ReasonsCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/Condition.ReasonsCase} "REASON" "REVISION_REASON"
   "EXECUTION_REASON" "INSTANCE_REASON" "REASONS_NOT_SET"])

(defn ^Condition from-edn
  [arg]
  (global/strict! :gcp.run.v2/Condition arg :from-edn)
  (let [builder (Condition/newBuilder)]
    (when (some? (get arg :lastTransitionTime))
      (.setLastTransitionTime builder
                              (protobuf/Timestamp-from-edn
                                (get arg :lastTransitionTime))))
    (when (some? (get arg :message)) (.setMessage builder (get arg :message)))
    (when (some? (get arg :severity))
      (.setSeverity builder (Condition$Severity/valueOf (get arg :severity))))
    (when (some? (get arg :state))
      (.setState builder (Condition$State/valueOf (get arg :state))))
    (when (some? (get arg :type)) (.setType builder (get arg :type)))
    (cond (contains? arg :executionReason) (.setExecutionReason
                                             builder
                                             (Condition$ExecutionReason/valueOf
                                               (get arg :executionReason)))
          (contains? arg :instanceReason) (.setInstanceReason
                                            builder
                                            (Condition$InstanceReason/valueOf
                                              (get arg :instanceReason)))
          (contains? arg :reason) (.setReason builder
                                              (Condition$CommonReason/valueOf
                                                (get arg :reason)))
          (contains? arg :revisionReason) (.setRevisionReason
                                            builder
                                            (Condition$RevisionReason/valueOf
                                              (get arg :revisionReason))))
    (.build builder)))

(defn to-edn
  [^Condition arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (.hasLastTransitionTime arg)
                            (assoc :lastTransitionTime
                              (protobuf/Timestamp-to-edn (.getLastTransitionTime
                                                           arg)))
                          (some->> (.getMessage arg)
                                   (not= ""))
                            (assoc :message (.getMessage arg))
                          (.getSeverity arg) (assoc :severity
                                               (.name (.getSeverity arg)))
                          (.getState arg) (assoc :state (.name (.getState arg)))
                          (some->> (.getType arg)
                                   (not= ""))
                            (assoc :type (.getType arg)))
                    res (case (.name (.getReasonsCase arg))
                          "EXECUTION_REASON" (assoc res
                                               :executionReason
                                                 (.name (.getExecutionReason
                                                          arg)))
                          "INSTANCE_REASON"
                            (assoc res
                              :instanceReason (.name (.getInstanceReason arg)))
                          "REASON" (assoc res :reason (.name (.getReason arg)))
                          "REVISION_REASON"
                            (assoc res
                              :revisionReason (.name (.getRevisionReason arg)))
                          res)]
                res)]
      (global/strict! :gcp.run.v2/Condition res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nDefines a status condition for a resource.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Condition}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.run.v2/Condition}
   [:map {:closed true}
    [:executionReason
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. A reason for the execution condition.\n</pre>\n\n<code>\n.google.cloud.run.v2.Condition.ExecutionReason execution_reason = 11 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The executionReason."}
     [:enum {:closed true} "EXECUTION_REASON_UNDEFINED"
      "JOB_STATUS_SERVICE_POLLING_ERROR" "NON_ZERO_EXIT_CODE" "CANCELLED"
      "CANCELLING" "DELETED" "DELAYED_START_PENDING"
      "DELAYED_EXECUTION_EXCEEDING_DURATION_LIMIT"]]
    [:instanceReason
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. A reason for the instance condition.\n</pre>\n\n<code>\n.google.cloud.run.v2.Condition.InstanceReason instance_reason = 12 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The instanceReason."}
     [:enum {:closed true} "INSTANCE_REASON_UNSPECIFIED" "INSTANCE_DELETED"
      "INSTANCE_STOPPED" "INSTANCE_STOPPING" "INSTANCE_NON_ZERO_EXIT_CODE"]]
    [:lastTransitionTime
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. Last time the condition transitioned from one status to\nanother.\n</pre>\n\n<code>\n.google.protobuf.Timestamp last_transition_time = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The lastTransitionTime."}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:message
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. Human readable message indicating details about the current\nstatus.\n</pre>\n\n<code>string message = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The message."}
     [:string {:min 1, :gen/max 1}]]
    [:reason
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. A common (service-level) reason for this condition.\n</pre>\n\n<code>\n.google.cloud.run.v2.Condition.CommonReason reason = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The reason."}
     [:enum {:closed true} "COMMON_REASON_UNDEFINED" "UNKNOWN" "REVISION_FAILED"
      "PROGRESS_DEADLINE_EXCEEDED" "CONTAINER_MISSING"
      "CONTAINER_PERMISSION_DENIED" "CONTAINER_IMAGE_UNAUTHORIZED"
      "CONTAINER_IMAGE_AUTHORIZATION_CHECK_FAILED"
      "ENCRYPTION_KEY_PERMISSION_DENIED" "ENCRYPTION_KEY_CHECK_FAILED"
      "SECRETS_ACCESS_CHECK_FAILED" "WAITING_FOR_OPERATION" "IMMEDIATE_RETRY"
      "POSTPONED_RETRY" "INTERNAL" "VPC_NETWORK_NOT_FOUND"]]
    [:revisionReason
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. A reason for the revision condition.\n</pre>\n\n<code>\n.google.cloud.run.v2.Condition.RevisionReason revision_reason = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The revisionReason."}
     [:enum {:closed true} "REVISION_REASON_UNDEFINED" "PENDING" "RESERVE"
      "RETIRED" "RETIRING" "RECREATING" "HEALTH_CHECK_CONTAINER_ERROR"
      "CUSTOMIZED_PATH_RESPONSE_PENDING" "MIN_INSTANCES_NOT_PROVISIONED"
      "ACTIVE_REVISION_LIMIT_REACHED" "NO_DEPLOYMENT" "HEALTH_CHECK_SKIPPED"
      "MIN_INSTANCES_WARMING"]]
    [:severity
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. How to interpret failures of this condition, one of Error,\nWarning, Info\n</pre>\n\n<code>\n.google.cloud.run.v2.Condition.Severity severity = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The severity."}
     [:enum {:closed true} "SEVERITY_UNSPECIFIED" "ERROR" "WARNING" "INFO"]]
    [:state
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. State of the condition.\n</pre>\n\n<code>\n.google.cloud.run.v2.Condition.State state = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The state."}
     [:enum {:closed true} "STATE_UNSPECIFIED" "CONDITION_PENDING"
      "CONDITION_RECONCILING" "CONDITION_FAILED" "CONDITION_SUCCEEDED"]]
    [:type
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. type is used to communicate the status of the reconciliation\nprocess. See also:\nhttps://github.com/knative/serving/blob/main/docs/spec/errors.md#error-conditions-and-reporting\nTypes common to all resources include:\n* \"Ready\": True when the Resource is ready.\n</pre>\n\n<code>string type = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The type."}
     [:string {:min 1, :gen/max 1}]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:instanceReason :executionReason :reason :revisionReason}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:instanceReason :executionReason :reason
                            :revisionReason}))
                 1)))]])

(global/include-registry!
  "gcp.run.v2.Condition"
  {:gcp.run.v2/Condition schema,
   :gcp.run.v2/Condition.CommonReason CommonReason-schema,
   :gcp.run.v2/Condition.ExecutionReason ExecutionReason-schema,
   :gcp.run.v2/Condition.InstanceReason InstanceReason-schema,
   :gcp.run.v2/Condition.ReasonsCase ReasonsCase-schema,
   :gcp.run.v2/Condition.RevisionReason RevisionReason-schema,
   :gcp.run.v2/Condition.Severity Severity-schema,
   :gcp.run.v2/Condition.State State-schema})