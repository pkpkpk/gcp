;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.UndeleteServiceAccountResponse
  {:doc "Protobuf type {@code google.iam.admin.v1.UndeleteServiceAccountResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.UndeleteServiceAccountResponse"
   :gcp.dev/certification
     {:base-seed 1798637257682
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637257682 :standard 1798637257683 :stress 1798637257684}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:37.686977248Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.hasRestoredAccount arg) (assoc :restoredAccount
                                            (ServiceAccount/to-edn
                                              (.getRestoredAccount arg))))]
      (global/strict! :gcp.iam-admin.v1/UndeleteServiceAccountResponse
                      res
                      :to-edn)
      res)))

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