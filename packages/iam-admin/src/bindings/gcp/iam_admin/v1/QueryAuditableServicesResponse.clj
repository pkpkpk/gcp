;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.QueryAuditableServicesResponse
  {:doc
     "A response containing a list of auditable services for a resource.\n\nProtobuf type `google.iam.admin.v1.QueryAuditableServicesResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.QueryAuditableServicesResponse"
   :gcp.dev/certification
     {:base-seed 1798842871803
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842871803 :standard 1798842871804 :stress 1798842871805}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:31.809471777Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 QueryAuditableServicesResponse
            QueryAuditableServicesResponse$AuditableService
            QueryAuditableServicesResponse$AuditableService$Builder
            QueryAuditableServicesResponse$Builder]))

(declare from-edn to-edn AuditableService-from-edn AuditableService-to-edn)

(defn
  ^QueryAuditableServicesResponse$AuditableService AuditableService-from-edn
  [arg]
  (let [builder (QueryAuditableServicesResponse$AuditableService/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn
  AuditableService-to-edn
  [^QueryAuditableServicesResponse$AuditableService arg]
  (when arg
    (cond-> {}
      (some->> (.getName arg)
               (not= ""))
        (assoc :name (.getName arg)))))

(def AuditableService-schema
  [:map
   {:closed true,
    :doc
      "Contains information about an auditable service.\n\nProtobuf type `google.iam.admin.v1.QueryAuditableServicesResponse.AuditableService`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.iam-admin.v1/QueryAuditableServicesResponse.AuditableService}
   [:name
    {:optional true,
     :doc
       "Public name of the service.\nFor example, the service name for Cloud IAM is 'iam.googleapis.com'.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(defn ^QueryAuditableServicesResponse from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/QueryAuditableServicesResponse
                  arg
                  :from-edn)
  (let [builder (QueryAuditableServicesResponse/newBuilder)]
    (when (seq (get arg :services))
      (.addAllServices builder
                       (mapv AuditableService-from-edn (get arg :services))))
    (.build builder)))

(defn to-edn
  [^QueryAuditableServicesResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getServicesList arg)) (assoc :services
                                               (mapv AuditableService-to-edn
                                                 (.getServicesList arg))))]
      (global/strict! :gcp.iam-admin.v1/QueryAuditableServicesResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A response containing a list of auditable services for a resource.\n\nProtobuf type `google.iam.admin.v1.QueryAuditableServicesResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/QueryAuditableServicesResponse}
   [:services
    {:optional true,
     :doc
       "The auditable services for a resource.\n\n`repeated .google.iam.admin.v1.QueryAuditableServicesResponse.AuditableService services = 1;`"}
    [:sequential {:min 1, :gen/max 2}
     [:ref
      :gcp.iam-admin.v1/QueryAuditableServicesResponse.AuditableService]]]])

(global/include-registry!
  "gcp.iam-admin.v1.QueryAuditableServicesResponse"
  {:gcp.iam-admin.v1/QueryAuditableServicesResponse schema,
   :gcp.iam-admin.v1/QueryAuditableServicesResponse.AuditableService
     AuditableService-schema})