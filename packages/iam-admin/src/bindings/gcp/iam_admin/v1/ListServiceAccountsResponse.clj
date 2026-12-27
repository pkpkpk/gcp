;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.ListServiceAccountsResponse
  {:doc
     "<pre>\nThe service account list response.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.ListServiceAccountsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.ListServiceAccountsResponse"
   :gcp.dev/certification
     {:base-seed 1798407184833
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798407184833 :standard 1798407184834 :stress 1798407184835}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:33:07.239872155Z"}}
  (:require [gcp.global :as global]
            [gcp.iam-admin.v1.ServiceAccount :as ServiceAccount])
  (:import [com.google.iam.admin.v1 ListServiceAccountsResponse
            ListServiceAccountsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListServiceAccountsResponse from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/ListServiceAccountsResponse arg :from-edn)
  (let [builder (ListServiceAccountsResponse/newBuilder)]
    (when (seq (get arg :accounts))
      (.addAllAccounts builder
                       (mapv ServiceAccount/from-edn (get arg :accounts))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^ListServiceAccountsResponse arg]
  {:post
     [(global/strict! :gcp.iam-admin.v1/ListServiceAccountsResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getAccountsList arg))
        (assoc :accounts (mapv ServiceAccount/to-edn (.getAccountsList arg)))
      (some->> (.getNextPageToken arg)
               (not= ""))
        (assoc :nextPageToken (.getNextPageToken arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe service account list response.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.ListServiceAccountsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/ListServiceAccountsResponse}
   [:accounts
    {:optional true,
     :getter-doc
       "<pre>\nThe list of matching service accounts.\n</pre>\n\n<code>repeated .google.iam.admin.v1.ServiceAccount accounts = 1;</code>",
     :setter-doc
       "<pre>\nThe list of matching service accounts.\n</pre>\n\n<code>repeated .google.iam.admin.v1.ServiceAccount accounts = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-admin.v1/ServiceAccount]]
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nTo retrieve the next page of results, set\n[ListServiceAccountsRequest.page_token][google.iam.admin.v1.ListServiceAccountsRequest.page_token]\nto this value.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nTo retrieve the next page of results, set\n[ListServiceAccountsRequest.page_token][google.iam.admin.v1.ListServiceAccountsRequest.page_token]\nto this value.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.ListServiceAccountsResponse"
                          {:gcp.iam-admin.v1/ListServiceAccountsResponse
                             schema})