;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.Permission
  {:doc
     "<pre>\nA permission which can be included by a role.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.Permission}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.Permission"
   :gcp.dev/certification
     {:base-seed 1798637256799
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637256799 :standard 1798637256800 :stress 1798637256801}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:36.805887001Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 Permission Permission$Builder
            Permission$CustomRolesSupportLevel
            Permission$PermissionLaunchStage]))

(declare from-edn
         to-edn
         PermissionLaunchStage-from-edn
         PermissionLaunchStage-to-edn
         CustomRolesSupportLevel-from-edn
         CustomRolesSupportLevel-to-edn)

(def PermissionLaunchStage-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nA stage representing a permission's lifecycle phase.\n</pre>\n\nProtobuf enum {@code google.iam.admin.v1.Permission.PermissionLaunchStage}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.iam-admin.v1/Permission.PermissionLaunchStage} "ALPHA" "BETA"
   "GA" "DEPRECATED"])

(def CustomRolesSupportLevel-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe state of the permission with regards to custom roles.\n</pre>\n\nProtobuf enum {@code google.iam.admin.v1.Permission.CustomRolesSupportLevel}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.iam-admin.v1/Permission.CustomRolesSupportLevel} "SUPPORTED"
   "TESTING" "NOT_SUPPORTED"])

(defn ^Permission from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/Permission arg :from-edn)
  (let [builder (Permission/newBuilder)]
    (when (some? (get arg :apiDisabled))
      (.setApiDisabled builder (get arg :apiDisabled)))
    (when (some? (get arg :customRolesSupportLevel))
      (.setCustomRolesSupportLevel builder
                                   (Permission$CustomRolesSupportLevel/valueOf
                                     (get arg :customRolesSupportLevel))))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :primaryPermission))
      (.setPrimaryPermission builder (get arg :primaryPermission)))
    (when (some? (get arg :stage))
      (.setStage builder
                 (Permission$PermissionLaunchStage/valueOf (get arg :stage))))
    (when (some? (get arg :title)) (.setTitle builder (get arg :title)))
    (.build builder)))

(defn to-edn
  [^Permission arg]
  (when arg
    (let [res (cond-> {}
                (.getApiDisabled arg) (assoc :apiDisabled (.getApiDisabled arg))
                (.getCustomRolesSupportLevel arg)
                  (assoc :customRolesSupportLevel
                    (.name (.getCustomRolesSupportLevel arg)))
                (some->> (.getDescription arg)
                         (not= ""))
                  (assoc :description (.getDescription arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getPrimaryPermission arg)
                         (not= ""))
                  (assoc :primaryPermission (.getPrimaryPermission arg))
                (.getStage arg) (assoc :stage (.name (.getStage arg)))
                (some->> (.getTitle arg)
                         (not= ""))
                  (assoc :title (.getTitle arg)))]
      (global/strict! :gcp.iam-admin.v1/Permission res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA permission which can be included by a role.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.Permission}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/Permission}
   [:apiDisabled
    {:optional true,
     :getter-doc
       "<pre>\nThe service API associated with the permission is not enabled.\n</pre>\n\n<code>bool api_disabled = 7;</code>\n\n@return The apiDisabled.",
     :setter-doc
       "<pre>\nThe service API associated with the permission is not enabled.\n</pre>\n\n<code>bool api_disabled = 7;</code>\n\n@param value The apiDisabled to set.\n@return This builder for chaining."}
    :boolean]
   [:customRolesSupportLevel
    {:optional true,
     :getter-doc
       "<pre>\nThe current custom role support level.\n</pre>\n\n<code>.google.iam.admin.v1.Permission.CustomRolesSupportLevel custom_roles_support_level = 6;\n</code>\n\n@return The customRolesSupportLevel.",
     :setter-doc
       "<pre>\nThe current custom role support level.\n</pre>\n\n<code>.google.iam.admin.v1.Permission.CustomRolesSupportLevel custom_roles_support_level = 6;\n</code>\n\n@param value The customRolesSupportLevel to set.\n@return This builder for chaining."}
    [:enum {:closed true} "SUPPORTED" "TESTING" "NOT_SUPPORTED"]]
   [:description
    {:optional true,
     :getter-doc
       "<pre>\nA brief description of what this Permission is used for.\nThis permission can ONLY be used in predefined roles.\n</pre>\n\n<code>string description = 3;</code>\n\n@return The description.",
     :setter-doc
       "<pre>\nA brief description of what this Permission is used for.\nThis permission can ONLY be used in predefined roles.\n</pre>\n\n<code>string description = 3;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe name of this Permission.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe name of this Permission.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:primaryPermission
    {:optional true,
     :getter-doc
       "<pre>\nThe preferred name for this permission. If present, then this permission is\nan alias of, and equivalent to, the listed primary_permission.\n</pre>\n\n<code>string primary_permission = 8;</code>\n\n@return The primaryPermission.",
     :setter-doc
       "<pre>\nThe preferred name for this permission. If present, then this permission is\nan alias of, and equivalent to, the listed primary_permission.\n</pre>\n\n<code>string primary_permission = 8;</code>\n\n@param value The primaryPermission to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:stage
    {:optional true,
     :getter-doc
       "<pre>\nThe current launch stage of the permission.\n</pre>\n\n<code>.google.iam.admin.v1.Permission.PermissionLaunchStage stage = 5;</code>\n\n@return The stage.",
     :setter-doc
       "<pre>\nThe current launch stage of the permission.\n</pre>\n\n<code>.google.iam.admin.v1.Permission.PermissionLaunchStage stage = 5;</code>\n\n@param value The stage to set.\n@return This builder for chaining."}
    [:enum {:closed true} "ALPHA" "BETA" "GA" "DEPRECATED"]]
   [:title
    {:optional true,
     :getter-doc
       "<pre>\nThe title of this Permission.\n</pre>\n\n<code>string title = 2;</code>\n\n@return The title.",
     :setter-doc
       "<pre>\nThe title of this Permission.\n</pre>\n\n<code>string title = 2;</code>\n\n@param value The title to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.Permission"
                          {:gcp.iam-admin.v1/Permission schema,
                           :gcp.iam-admin.v1/Permission.CustomRolesSupportLevel
                             CustomRolesSupportLevel-schema,
                           :gcp.iam-admin.v1/Permission.PermissionLaunchStage
                             PermissionLaunchStage-schema})