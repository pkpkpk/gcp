;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.ListServiceAccountsResponse
  {:doc
     "The service account list response.\n\nProtobuf type `google.iam.admin.v1.ListServiceAccountsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.ListServiceAccountsResponse"
   :gcp.dev/certification
     {:base-seed 1798842872603
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842872603 :standard 1798842872604 :stress 1798842872605}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:32.612298522Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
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
  (when arg
    (let [res (cond-> {}
                (seq (.getAccountsList arg)) (assoc :accounts
                                               (mapv ServiceAccount/to-edn
                                                 (.getAccountsList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict! :gcp.iam-admin.v1/ListServiceAccountsResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The service account list response.\n\nProtobuf type `google.iam.admin.v1.ListServiceAccountsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/ListServiceAccountsResponse}
   [:accounts
    {:optional true,
     :doc
       "The list of matching service accounts.\n\n`repeated .google.iam.admin.v1.ServiceAccount accounts = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-admin.v1/ServiceAccount]]
   [:nextPageToken
    {:optional true,
     :doc
       "To retrieve the next page of results, set\n[ListServiceAccountsRequest.page_token][google.iam.admin.v1.ListServiceAccountsRequest.page_token]\nto this value.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.ListServiceAccountsResponse"
                          {:gcp.iam-admin.v1/ListServiceAccountsResponse
                             schema})