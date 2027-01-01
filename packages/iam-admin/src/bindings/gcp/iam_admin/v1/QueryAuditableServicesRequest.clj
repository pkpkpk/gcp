;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.QueryAuditableServicesRequest
  {:doc
     "<pre>\nA request to get the list of auditable services for a resource.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.QueryAuditableServicesRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.QueryAuditableServicesRequest"
   :gcp.dev/certification
     {:base-seed 1798637257060
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637257060 :standard 1798637257061 :stress 1798637257062}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:37.064263718Z"}}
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
      "<pre>\nA request to get the list of auditable services for a resource.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.QueryAuditableServicesRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/QueryAuditableServicesRequest}
   [:fullResourceName
    {:getter-doc
       "<pre>\nRequired. The full resource name to query from the list of auditable\nservices.\n\nThe name follows the Google Cloud Platform resource format.\nFor example, a Cloud Platform project with id `my-project` will be named\n`//cloudresourcemanager.googleapis.com/projects/my-project`.\n</pre>\n\n<code>string full_resource_name = 1;</code>\n\n@return The fullResourceName.",
     :setter-doc
       "<pre>\nRequired. The full resource name to query from the list of auditable\nservices.\n\nThe name follows the Google Cloud Platform resource format.\nFor example, a Cloud Platform project with id `my-project` will be named\n`//cloudresourcemanager.googleapis.com/projects/my-project`.\n</pre>\n\n<code>string full_resource_name = 1;</code>\n\n@param value The fullResourceName to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.QueryAuditableServicesRequest"
                          {:gcp.iam-admin.v1/QueryAuditableServicesRequest
                             schema})