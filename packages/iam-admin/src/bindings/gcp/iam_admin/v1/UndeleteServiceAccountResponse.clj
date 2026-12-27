;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.UndeleteServiceAccountResponse
  {:doc "Protobuf type {@code google.iam.admin.v1.UndeleteServiceAccountResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.UndeleteServiceAccountResponse"
   :gcp.dev/certification
     {:base-seed 1798407176378
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798407176378 :standard 1798407176379 :stress 1798407176380}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:32:59.331843348Z"}}
  (:require [gcp.global :as global]
            [gcp.iam-admin.v1.ServiceAccount :as ServiceAccount])
  (:import [com.google.iam.admin.v1 UndeleteServiceAccountResponse
            UndeleteServiceAccountResponse$Builder]))

(declare from-edn to-edn)

(defn ^UndeleteServiceAccountResponse from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/UndeleteServiceAccountResponse
                  arg
                  :from-edn)
  (let [builder (UndeleteServiceAccountResponse/newBuilder)]
    (when (some? (get arg :restoredAccount))
      (.setRestoredAccount builder
                           (ServiceAccount/from-edn (get arg
                                                         :restoredAccount))))
    (.build builder)))

(defn to-edn
  [^UndeleteServiceAccountResponse arg]
  {:post [(global/strict! :gcp.iam-admin.v1/UndeleteServiceAccountResponse
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.hasRestoredAccount arg) (assoc :restoredAccount
                                  (ServiceAccount/to-edn (.getRestoredAccount
                                                           arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type {@code google.iam.admin.v1.UndeleteServiceAccountResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/UndeleteServiceAccountResponse}
   [:restoredAccount
    {:optional true,
     :getter-doc
       "<pre>\nMetadata for the restored service account.\n</pre>\n\n<code>.google.iam.admin.v1.ServiceAccount restored_account = 1;</code>\n\n@return The restoredAccount.",
     :setter-doc
       "<pre>\nMetadata for the restored service account.\n</pre>\n\n<code>.google.iam.admin.v1.ServiceAccount restored_account = 1;</code>"}
    :gcp.iam-admin.v1/ServiceAccount]])

(global/include-registry! "gcp.iam-admin.v1.UndeleteServiceAccountResponse"
                          {:gcp.iam-admin.v1/UndeleteServiceAccountResponse
                             schema})