;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.AuditData
  {:doc
     "<pre>\nAudit log information specific to Cloud IAM admin APIs. This message is\nserialized as an `Any` type in the `ServiceData` message of an\n`AuditLog` message.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.AuditData}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.AuditData"
   :gcp.dev/certification
     {:base-seed 1798637256899
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637256899 :standard 1798637256900 :stress 1798637256901}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:36.908125129Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.iam.admin.v1 AuditData AuditData$Builder
            AuditData$PermissionDelta AuditData$PermissionDelta$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn PermissionDelta-from-edn PermissionDelta-to-edn)

(defn ^AuditData$PermissionDelta PermissionDelta-from-edn
  [arg]
  (let [builder (AuditData$PermissionDelta/newBuilder)]
    (when (seq (get arg :addedPermissions))
      (.addAllAddedPermissions builder (seq (get arg :addedPermissions))))
    (when (seq (get arg :removedPermissions))
      (.addAllRemovedPermissions builder (seq (get arg :removedPermissions))))
    (.build builder)))

(defn PermissionDelta-to-edn
  [^AuditData$PermissionDelta arg]
  (when arg
    (cond-> {}
      (seq (.getAddedPermissionsList arg)) (assoc :addedPermissions
                                             (protobuf/ProtocolStringList-to-edn
                                               (.getAddedPermissionsList arg)))
      (seq (.getRemovedPermissionsList arg))
        (assoc :removedPermissions
          (protobuf/ProtocolStringList-to-edn (.getRemovedPermissionsList
                                                arg))))))

(def PermissionDelta-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA PermissionDelta message to record the added_permissions and\nremoved_permissions inside a role.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.AuditData.PermissionDelta}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.iam-admin.v1/AuditData.PermissionDelta}
   [:addedPermissions
    {:optional true,
     :getter-doc
       "<pre>\nAdded permissions.\n</pre>\n\n<code>repeated string added_permissions = 1;</code>\n\n@return A list containing the addedPermissions.",
     :setter-doc
       "<pre>\nAdded permissions.\n</pre>\n\n<code>repeated string added_permissions = 1;</code>\n\n@param values The addedPermissions to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:removedPermissions
    {:optional true,
     :getter-doc
       "<pre>\nRemoved permissions.\n</pre>\n\n<code>repeated string removed_permissions = 2;</code>\n\n@return A list containing the removedPermissions.",
     :setter-doc
       "<pre>\nRemoved permissions.\n</pre>\n\n<code>repeated string removed_permissions = 2;</code>\n\n@param values The removedPermissions to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(defn ^AuditData from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/AuditData arg :from-edn)
  (let [builder (AuditData/newBuilder)]
    (when (some? (get arg :permissionDelta))
      (.setPermissionDelta builder
                           (PermissionDelta-from-edn (get arg
                                                          :permissionDelta))))
    (.build builder)))

(defn to-edn
  [^AuditData arg]
  (when arg
    (let [res (cond-> {}
                (.hasPermissionDelta arg) (assoc :permissionDelta
                                            (PermissionDelta-to-edn
                                              (.getPermissionDelta arg))))]
      (global/strict! :gcp.iam-admin.v1/AuditData res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nAudit log information specific to Cloud IAM admin APIs. This message is\nserialized as an `Any` type in the `ServiceData` message of an\n`AuditLog` message.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.AuditData}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/AuditData}
   [:permissionDelta
    {:optional true,
     :getter-doc
       "<pre>\nThe permission_delta when when creating or updating a Role.\n</pre>\n\n<code>.google.iam.admin.v1.AuditData.PermissionDelta permission_delta = 1;</code>\n\n@return The permissionDelta.",
     :setter-doc
       "<pre>\nThe permission_delta when when creating or updating a Role.\n</pre>\n\n<code>.google.iam.admin.v1.AuditData.PermissionDelta permission_delta = 1;</code>"}
    [:ref :gcp.iam-admin.v1/AuditData.PermissionDelta]]])

(global/include-registry! "gcp.iam-admin.v1.AuditData"
                          {:gcp.iam-admin.v1/AuditData schema,
                           :gcp.iam-admin.v1/AuditData.PermissionDelta
                             PermissionDelta-schema})