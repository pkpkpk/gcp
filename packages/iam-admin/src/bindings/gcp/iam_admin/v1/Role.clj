;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.Role
  {:doc
     "<pre>\nA role in the Identity and Access Management API.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.Role}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.Role"
   :gcp.dev/certification
     {:base-seed 1798637256575
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637256575 :standard 1798637256576 :stress 1798637256577}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:36.600004245Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.iam.admin.v1 Role Role$Builder Role$RoleLaunchStage]
           [com.google.protobuf ByteString ProtocolStringList]))

(declare from-edn to-edn RoleLaunchStage-from-edn RoleLaunchStage-to-edn)

(def RoleLaunchStage-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nA stage representing a role's lifecycle phase.\n</pre>\n\nProtobuf enum {@code google.iam.admin.v1.Role.RoleLaunchStage}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.iam-admin.v1/Role.RoleLaunchStage} "ALPHA" "BETA" "GA"
   "DEPRECATED" "DISABLED" "EAP"])

(defn ^Role from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/Role arg :from-edn)
  (let [builder (Role/newBuilder)]
    (when (some? (get arg :deleted)) (.setDeleted builder (get arg :deleted)))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :etag))
      (.setEtag builder (protobuf/ByteString-from-edn (get arg :etag))))
    (when (seq (get arg :includedPermissions))
      (.addAllIncludedPermissions builder (seq (get arg :includedPermissions))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :stage))
      (.setStage builder (Role$RoleLaunchStage/valueOf (get arg :stage))))
    (when (some? (get arg :title)) (.setTitle builder (get arg :title)))
    (.build builder)))

(defn to-edn
  [^Role arg]
  (when arg
    (let [res (cond-> {}
                (.getDeleted arg) (assoc :deleted (.getDeleted arg))
                (some->> (.getDescription arg)
                         (not= ""))
                  (assoc :description (.getDescription arg))
                (.getEtag arg) (assoc :etag
                                 (protobuf/ByteString-to-edn (.getEtag arg)))
                (seq (.getIncludedPermissionsList arg))
                  (assoc :includedPermissions
                    (protobuf/ProtocolStringList-to-edn
                      (.getIncludedPermissionsList arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.getStage arg) (assoc :stage (.name (.getStage arg)))
                (some->> (.getTitle arg)
                         (not= ""))
                  (assoc :title (.getTitle arg)))]
      (global/strict! :gcp.iam-admin.v1/Role res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA role in the Identity and Access Management API.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.Role}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/Role}
   [:deleted
    {:optional true,
     :getter-doc
       "<pre>\nThe current deleted state of the role. This field is read only.\nIt will be ignored in calls to CreateRole and UpdateRole.\n</pre>\n\n<code>bool deleted = 11;</code>\n\n@return The deleted.",
     :setter-doc
       "<pre>\nThe current deleted state of the role. This field is read only.\nIt will be ignored in calls to CreateRole and UpdateRole.\n</pre>\n\n<code>bool deleted = 11;</code>\n\n@param value The deleted to set.\n@return This builder for chaining."}
    :boolean]
   [:description
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A human-readable description for the role.\n</pre>\n\n<code>string description = 3;</code>\n\n@return The description.",
     :setter-doc
       "<pre>\nOptional. A human-readable description for the role.\n</pre>\n\n<code>string description = 3;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nUsed to perform a consistent read-modify-write.\n</pre>\n\n<code>bytes etag = 9;</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nUsed to perform a consistent read-modify-write.\n</pre>\n\n<code>bytes etag = 9;</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ByteString]
   [:includedPermissions
    {:optional true,
     :getter-doc
       "<pre>\nThe names of the permissions this role grants when bound in an IAM policy.\n</pre>\n\n<code>repeated string included_permissions = 7;</code>\n\n@return A list containing the includedPermissions.",
     :setter-doc
       "<pre>\nThe names of the permissions this role grants when bound in an IAM policy.\n</pre>\n\n<code>repeated string included_permissions = 7;</code>\n\n@param values The includedPermissions to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the role.\n\nWhen Role is used in CreateRole, the role name must not be set.\n\nWhen Role is used in output and other input such as UpdateRole, the role\nname is the complete path, e.g., roles/logging.viewer for predefined roles\nand organizations/{ORGANIZATION_ID}/roles/logging.viewer for custom roles.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe name of the role.\n\nWhen Role is used in CreateRole, the role name must not be set.\n\nWhen Role is used in output and other input such as UpdateRole, the role\nname is the complete path, e.g., roles/logging.viewer for predefined roles\nand organizations/{ORGANIZATION_ID}/roles/logging.viewer for custom roles.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:stage
    {:optional true,
     :getter-doc
       "<pre>\nThe current launch stage of the role. If the `ALPHA` launch stage has been\nselected for a role, the `stage` field will not be included in the\nreturned definition for the role.\n</pre>\n\n<code>.google.iam.admin.v1.Role.RoleLaunchStage stage = 8;</code>\n\n@return The stage.",
     :setter-doc
       "<pre>\nThe current launch stage of the role. If the `ALPHA` launch stage has been\nselected for a role, the `stage` field will not be included in the\nreturned definition for the role.\n</pre>\n\n<code>.google.iam.admin.v1.Role.RoleLaunchStage stage = 8;</code>\n\n@param value The stage to set.\n@return This builder for chaining."}
    [:enum {:closed true} "ALPHA" "BETA" "GA" "DEPRECATED" "DISABLED" "EAP"]]
   [:title
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A human-readable title for the role.  Typically this\nis limited to 100 UTF-8 bytes.\n</pre>\n\n<code>string title = 2;</code>\n\n@return The title.",
     :setter-doc
       "<pre>\nOptional. A human-readable title for the role.  Typically this\nis limited to 100 UTF-8 bytes.\n</pre>\n\n<code>string title = 2;</code>\n\n@param value The title to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.Role"
                          {:gcp.iam-admin.v1/Role schema,
                           :gcp.iam-admin.v1/Role.RoleLaunchStage
                             RoleLaunchStage-schema})