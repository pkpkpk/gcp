;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.WorkforcePoolAttributeSyncEventLog
  {:doc
     "<pre>\nLog payload for Workforce Pool Provider background user attribute sync\nevents.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.WorkforcePoolAttributeSyncEventLog}"
   :file-git-sha "efb34974e8a6525d246ba6d83468498d57654404"
   :fqcn "com.google.iam.admin.v1.WorkforcePoolAttributeSyncEventLog"
   :gcp.dev/certification
     {:base-seed 1798637256988
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637256988 :standard 1798637256989 :stress 1798637256990}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:36.992507574Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 WorkforcePoolAttributeSyncEventLog
            WorkforcePoolAttributeSyncEventLog$Builder]))

(declare from-edn to-edn)

(defn ^WorkforcePoolAttributeSyncEventLog from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/WorkforcePoolAttributeSyncEventLog
                  arg
                  :from-edn)
  (let [builder (WorkforcePoolAttributeSyncEventLog/newBuilder)]
    (when (some? (get arg :failureReason))
      (.setFailureReason builder (get arg :failureReason)))
    (when (some? (get arg :message)) (.setMessage builder (get arg :message)))
    (when (some? (get arg :subject)) (.setSubject builder (get arg :subject)))
    (.build builder)))

(defn to-edn
  [^WorkforcePoolAttributeSyncEventLog arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getFailureReason arg)
                         (not= ""))
                  (assoc :failureReason (.getFailureReason arg))
                (some->> (.getMessage arg)
                         (not= ""))
                  (assoc :message (.getMessage arg))
                (some->> (.getSubject arg)
                         (not= ""))
                  (assoc :subject (.getSubject arg)))]
      (global/strict! :gcp.iam-admin.v1/WorkforcePoolAttributeSyncEventLog
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nLog payload for Workforce Pool Provider background user attribute sync\nevents.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.WorkforcePoolAttributeSyncEventLog}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/WorkforcePoolAttributeSyncEventLog}
   [:failureReason
    {:optional true,
     :getter-doc
       "<pre>\nA machine-readable code indicating the reason for failure. Only populated\nwhen `severity` is `ERROR`.\n\nPossible values include, but are not limited to:\n- `PROVIDER_NOT_FOUND`: The user was not found in the identity provider.\n- `IDP_UNREACHABLE`: The identity provider could not be reached.\n- `ATTRIBUTE_MAPPING_ERROR`: The attribute mapping configuration is\ninvalid.\n- `INTERNAL_ERROR`: An internal error occurred during attribute\nsynchronization.\n</pre>\n\n<code>string failure_reason = 2;</code>\n\n@return The failureReason.",
     :setter-doc
       "<pre>\nA machine-readable code indicating the reason for failure. Only populated\nwhen `severity` is `ERROR`.\n\nPossible values include, but are not limited to:\n- `PROVIDER_NOT_FOUND`: The user was not found in the identity provider.\n- `IDP_UNREACHABLE`: The identity provider could not be reached.\n- `ATTRIBUTE_MAPPING_ERROR`: The attribute mapping configuration is\ninvalid.\n- `INTERNAL_ERROR`: An internal error occurred during attribute\nsynchronization.\n</pre>\n\n<code>string failure_reason = 2;</code>\n\n@param value The failureReason to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:message
    {:optional true,
     :getter-doc
       "<pre>\nHuman-readable details describing the attribute sync result. For successful\nsyncs, this contains the updated user attributes if detailed audit\nlogging is enabled. For failures, this describes the cause of the failure.\n</pre>\n\n<code>string message = 3;</code>\n\n@return The message.",
     :setter-doc
       "<pre>\nHuman-readable details describing the attribute sync result. For successful\nsyncs, this contains the updated user attributes if detailed audit\nlogging is enabled. For failures, this describes the cause of the failure.\n</pre>\n\n<code>string message = 3;</code>\n\n@param value The message to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:subject
    {:optional true,
     :getter-doc
       "<pre>\nThe raw subject identifier of the user whose attributes are being synced.\nThis identifies the specific user within the workforce pool.\n</pre>\n\n<code>string subject = 1;</code>\n\n@return The subject.",
     :setter-doc
       "<pre>\nThe raw subject identifier of the user whose attributes are being synced.\nThis identifies the specific user within the workforce pool.\n</pre>\n\n<code>string subject = 1;</code>\n\n@param value The subject to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.WorkforcePoolAttributeSyncEventLog"
                          {:gcp.iam-admin.v1/WorkforcePoolAttributeSyncEventLog
                             schema})