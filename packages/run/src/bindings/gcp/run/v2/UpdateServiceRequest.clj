;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.UpdateServiceRequest
  {:doc
     "<pre>\nRequest message for updating a service.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.UpdateServiceRequest}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.UpdateServiceRequest"
   :gcp.dev/certification
     {:base-seed 1798637211707
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637211707 :standard 1798637211708 :stress 1798637211709}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:52.019884743Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.Service :as Service])
  (:import [com.google.cloud.run.v2 UpdateServiceRequest
            UpdateServiceRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateServiceRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/UpdateServiceRequest arg :from-edn)
  (let [builder (UpdateServiceRequest/newBuilder)]
    (when (some? (get arg :allowMissing))
      (.setAllowMissing builder (get arg :allowMissing)))
    (when (some? (get arg :forceNewRevision))
      (.setForceNewRevision builder (get arg :forceNewRevision)))
    (when (some? (get arg :service))
      (.setService builder (Service/from-edn (get arg :service))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^UpdateServiceRequest arg]
  (when arg
    (let [res (cond-> {:service (Service/to-edn (.getService arg))}
                (.getAllowMissing arg) (assoc :allowMissing
                                         (.getAllowMissing arg))
                (.getForceNewRevision arg) (assoc :forceNewRevision
                                             (.getForceNewRevision arg))
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg)))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.run.v2/UpdateServiceRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for updating a service.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.UpdateServiceRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/UpdateServiceRequest}
   [:allowMissing
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set to true, and if the Service does not exist, it will create\na new one. The caller must have 'run.services.create' permissions if this\nis set to true and the Service does not exist.\n</pre>\n\n<code>bool allow_missing = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The allowMissing.",
     :setter-doc
       "<pre>\nOptional. If set to true, and if the Service does not exist, it will create\na new one. The caller must have 'run.services.create' permissions if this\nis set to true and the Service does not exist.\n</pre>\n\n<code>bool allow_missing = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The allowMissing to set.\n@return This builder for chaining."}
    :boolean]
   [:forceNewRevision
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set to true, a new revision will be created from the template\neven if the system doesn't detect any changes from the previously deployed\nrevision.\n\nThis may be useful for cases where the underlying resources need to be\nrecreated or reinitialized. For example if the image is specified by label,\nbut the underlying image digest has changed) or if the container performs\ndeployment initialization work that needs to be performed again.\n</pre>\n\n<code>bool force_new_revision = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The forceNewRevision.",
     :setter-doc
       "<pre>\nOptional. If set to true, a new revision will be created from the template\neven if the system doesn't detect any changes from the previously deployed\nrevision.\n\nThis may be useful for cases where the underlying resources need to be\nrecreated or reinitialized. For example if the image is specified by label,\nbut the underlying image digest has changed) or if the container performs\ndeployment initialization work that needs to be performed again.\n</pre>\n\n<code>bool force_new_revision = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The forceNewRevision to set.\n@return This builder for chaining."}
    :boolean]
   [:service
    {:getter-doc
       "<pre>\nRequired. The Service to be updated.\n</pre>\n\n<code>.google.cloud.run.v2.Service service = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The service.",
     :setter-doc
       "<pre>\nRequired. The Service to be updated.\n</pre>\n\n<code>.google.cloud.run.v2.Service service = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.run.v2/Service]
   [:updateMask
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The list of fields to be updated.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nOptional. The list of fields to be updated.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nIndicates that the request should be validated and default values\npopulated, without persisting the request or updating any resources.\n</pre>\n\n<code>bool validate_only = 3;</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nIndicates that the request should be validated and default values\npopulated, without persisting the request or updating any resources.\n</pre>\n\n<code>bool validate_only = 3;</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.run.v2.UpdateServiceRequest"
                          {:gcp.run.v2/UpdateServiceRequest schema})