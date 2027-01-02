;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.UpdateServiceRequest
  {:doc
     "Request message for updating a service.\n\nProtobuf type `google.cloud.run.v2.UpdateServiceRequest`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.UpdateServiceRequest"
   :gcp.dev/certification
     {:base-seed 1798842886510
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842886510 :standard 1798842886511 :stress 1798842886512}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:46.836135371Z"}}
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
      "Request message for updating a service.\n\nProtobuf type `google.cloud.run.v2.UpdateServiceRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/UpdateServiceRequest}
   [:allowMissing
    {:optional true,
     :doc
       "Optional. If set to true, and if the Service does not exist, it will create\na new one. The caller must have 'run.services.create' permissions if this\nis set to true and the Service does not exist.\n\n`bool allow_missing = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:forceNewRevision
    {:optional true,
     :doc
       "Optional. If set to true, a new revision will be created from the template\neven if the system doesn't detect any changes from the previously deployed\nrevision.\n\nThis may be useful for cases where the underlying resources need to be\nrecreated or reinitialized. For example if the image is specified by label,\nbut the underlying image digest has changed) or if the container performs\ndeployment initialization work that needs to be performed again.\n\n`bool force_new_revision = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:service
    {:doc
       "Required. The Service to be updated.\n\n`.google.cloud.run.v2.Service service = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.run.v2/Service]
   [:updateMask
    {:optional true,
     :doc
       "Optional. The list of fields to be updated.\n\n`.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/FieldMask]
   [:validateOnly
    {:optional true,
     :doc
       "Indicates that the request should be validated and default values\npopulated, without persisting the request or updating any resources.\n\n`bool validate_only = 3;`"}
    :boolean]])

(global/include-registry! "gcp.run.v2.UpdateServiceRequest"
                          {:gcp.run.v2/UpdateServiceRequest schema})