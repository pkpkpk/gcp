;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.CommonLongRunningOperationMetadata
  {:doc
     "<pre>\nThe message contains metadata that is common to all Storage Control\nlong-running operations, present in its `google.longrunning.Operation`\nmessages, and accessible via `metadata.common_metadata`.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.CommonLongRunningOperationMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.CommonLongRunningOperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798637268806
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637268806 :standard 1798637268807 :stress 1798637268808}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:48.811701812Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf Timestamp]
           [com.google.storage.control.v2 CommonLongRunningOperationMetadata
            CommonLongRunningOperationMetadata$Builder]))

(declare from-edn to-edn)

(defn ^CommonLongRunningOperationMetadata from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/CommonLongRunningOperationMetadata
                  arg
                  :from-edn)
  (let [builder (CommonLongRunningOperationMetadata/newBuilder)]
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :endTime))
      (.setEndTime builder (protobuf/Timestamp-from-edn (get arg :endTime))))
    (when (some? (get arg :progressPercent))
      (.setProgressPercent builder (int (get arg :progressPercent))))
    (when (some? (get arg :requestedCancellation))
      (.setRequestedCancellation builder (get arg :requestedCancellation)))
    (when (some? (get arg :type)) (.setType builder (get arg :type)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^CommonLongRunningOperationMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (.hasEndTime arg)
                  (assoc :endTime (protobuf/Timestamp-to-edn (.getEndTime arg)))
                (.getProgressPercent arg) (assoc :progressPercent
                                            (.getProgressPercent arg))
                (.getRequestedCancellation arg)
                  (assoc :requestedCancellation (.getRequestedCancellation arg))
                (some->> (.getType arg)
                         (not= ""))
                  (assoc :type (.getType arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg))))]
      (global/strict! :gcp.storage.control.v2/CommonLongRunningOperationMetadata
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe message contains metadata that is common to all Storage Control\nlong-running operations, present in its `google.longrunning.Operation`\nmessages, and accessible via `metadata.common_metadata`.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.CommonLongRunningOperationMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/CommonLongRunningOperationMetadata}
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
   [:progressPercent
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The estimated progress of the operation in percentage [0,\n100]. The value -1 means the progress is unknown.\n</pre>\n\n<code>int32 progress_percent = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The progressPercent."}
    :i32]
   [:requestedCancellation
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Identifies whether the user has requested cancellation.\n</pre>\n\n<code>bool requested_cancellation = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The requestedCancellation."}
    :boolean]
   [:type
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The type of operation invoked.\n</pre>\n\n<code>string type = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The type."}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time the operation was last modified.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry!
  "gcp.storage.control.v2.CommonLongRunningOperationMetadata"
  {:gcp.storage.control.v2/CommonLongRunningOperationMetadata schema})