;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.UndeleteServiceAccountResponse
  {:doc "Protobuf type {@code google.iam.admin.v1.UndeleteServiceAccountResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.UndeleteServiceAccountResponse"
   :gcp.dev/certification
     {:base-seed 1798113663190
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798113663190 :standard 1798113663191 :stress 1798113663192}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:01:04.014773508Z"}}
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