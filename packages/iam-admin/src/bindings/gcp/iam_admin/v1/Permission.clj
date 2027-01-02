;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.Permission
  {:doc
     "A permission which can be included by a role.\n\nProtobuf type `google.iam.admin.v1.Permission`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.Permission"
   :gcp.dev/certification
     {:base-seed 1798842871257
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842871257 :standard 1798842871258 :stress 1798842871259}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:31.264249352Z"}}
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
      "A stage representing a permission's lifecycle phase.\n\nProtobuf enum `google.iam.admin.v1.Permission.PermissionLaunchStage`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.iam-admin.v1/Permission.PermissionLaunchStage} "ALPHA" "BETA"
   "GA" "DEPRECATED"])

(def CustomRolesSupportLevel-schema
  [:enum
   {:closed true,
    :doc
      "The state of the permission with regards to custom roles.\n\nProtobuf enum `google.iam.admin.v1.Permission.CustomRolesSupportLevel`",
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
      "A permission which can be included by a role.\n\nProtobuf type `google.iam.admin.v1.Permission`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/Permission}
   [:apiDisabled
    {:optional true,
     :doc
       "The service API associated with the permission is not enabled.\n\n`bool api_disabled = 7;`"}
    :boolean]
   [:customRolesSupportLevel
    {:optional true,
     :doc
       "The current custom role support level.\n\n`.google.iam.admin.v1.Permission.CustomRolesSupportLevel custom_roles_support_level = 6;`"}
    [:enum {:closed true} "SUPPORTED" "TESTING" "NOT_SUPPORTED"]]
   [:description
    {:optional true,
     :doc
       "A brief description of what this Permission is used for.\nThis permission can ONLY be used in predefined roles.\n\n`string description = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true, :doc "The name of this Permission.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:primaryPermission
    {:optional true,
     :doc
       "The preferred name for this permission. If present, then this permission is\nan alias of, and equivalent to, the listed primary_permission.\n\n`string primary_permission = 8;`"}
    [:string {:min 1, :gen/max 1}]]
   [:stage
    {:optional true,
     :doc
       "The current launch stage of the permission.\n\n`.google.iam.admin.v1.Permission.PermissionLaunchStage stage = 5;`"}
    [:enum {:closed true} "ALPHA" "BETA" "GA" "DEPRECATED"]]
   [:title
    {:optional true,
     :doc "The title of this Permission.\n\n`string title = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.Permission"
                          {:gcp.iam-admin.v1/Permission schema,
                           :gcp.iam-admin.v1/Permission.CustomRolesSupportLevel
                             CustomRolesSupportLevel-schema,
                           :gcp.iam-admin.v1/Permission.PermissionLaunchStage
                             PermissionLaunchStage-schema})