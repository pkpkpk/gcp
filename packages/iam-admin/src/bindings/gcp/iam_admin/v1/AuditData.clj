;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.AuditData
  {:doc
     "Audit log information specific to Cloud IAM admin APIs. This message is\nserialized as an `Any` type in the `ServiceData` message of an\n`AuditLog` message.\n\nProtobuf type `google.iam.admin.v1.AuditData`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.AuditData"
   :gcp.dev/certification
     {:base-seed 1798842871380
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842871380 :standard 1798842871381 :stress 1798842871382}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:31.391567601Z"}}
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
      "A PermissionDelta message to record the added_permissions and\nremoved_permissions inside a role.\n\nProtobuf type `google.iam.admin.v1.AuditData.PermissionDelta`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.iam-admin.v1/AuditData.PermissionDelta}
   [:addedPermissions
    {:optional true,
     :doc "Added permissions.\n\n`repeated string added_permissions = 1;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:removedPermissions
    {:optional true,
     :doc "Removed permissions.\n\n`repeated string removed_permissions = 2;`"}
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
      "Audit log information specific to Cloud IAM admin APIs. This message is\nserialized as an `Any` type in the `ServiceData` message of an\n`AuditLog` message.\n\nProtobuf type `google.iam.admin.v1.AuditData`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/AuditData}
   [:permissionDelta
    {:optional true,
     :doc
       "The permission_delta when when creating or updating a Role.\n\n`.google.iam.admin.v1.AuditData.PermissionDelta permission_delta = 1;`"}
    [:ref :gcp.iam-admin.v1/AuditData.PermissionDelta]]])

(global/include-registry! "gcp.iam-admin.v1.AuditData"
                          {:gcp.iam-admin.v1/AuditData schema,
                           :gcp.iam-admin.v1/AuditData.PermissionDelta
                             PermissionDelta-schema})