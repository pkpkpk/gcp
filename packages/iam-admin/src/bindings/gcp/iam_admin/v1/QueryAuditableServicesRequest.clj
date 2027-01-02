;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.QueryAuditableServicesRequest
  {:doc
     "A request to get the list of auditable services for a resource.\n\nProtobuf type `google.iam.admin.v1.QueryAuditableServicesRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.QueryAuditableServicesRequest"
   :gcp.dev/certification
     {:base-seed 1798842871570
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842871570 :standard 1798842871571 :stress 1798842871572}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:31.573442892Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 QueryAuditableServicesRequest
            QueryAuditableServicesRequest$Builder]))

(declare from-edn to-edn)

(defn ^QueryAuditableServicesRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/QueryAuditableServicesRequest arg :from-edn)
  (let [builder (QueryAuditableServicesRequest/newBuilder)]
    (when (some? (get arg :fullResourceName))
      (.setFullResourceName builder (get arg :fullResourceName)))
    (.build builder)))

(defn to-edn
  [^QueryAuditableServicesRequest arg]
  (when arg
    (let [res (cond-> {:fullResourceName (.getFullResourceName arg)})]
      (global/strict! :gcp.iam-admin.v1/QueryAuditableServicesRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request to get the list of auditable services for a resource.\n\nProtobuf type `google.iam.admin.v1.QueryAuditableServicesRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/QueryAuditableServicesRequest}
   [:fullResourceName
    {:doc
       "Required. The full resource name to query from the list of auditable\nservices.\n\nThe name follows the Google Cloud Platform resource format.\nFor example, a Cloud Platform project with id `my-project` will be named\n`//cloudresourcemanager.googleapis.com/projects/my-project`.\n\n`string full_resource_name = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.QueryAuditableServicesRequest"
                          {:gcp.iam-admin.v1/QueryAuditableServicesRequest
                             schema})