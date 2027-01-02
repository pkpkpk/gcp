;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.UpdateInstanceRequest
  {:doc
     "Request message for updating an Instance.\n\nProtobuf type `google.cloud.run.v2.UpdateInstanceRequest`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.UpdateInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798842887334
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842887334 :standard 1798842887335 :stress 1798842887336}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:47.617543371Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.Instance :as Instance])
  (:import [com.google.cloud.run.v2 UpdateInstanceRequest
            UpdateInstanceRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/UpdateInstanceRequest arg :from-edn)
  (let [builder (UpdateInstanceRequest/newBuilder)]
    (when (some? (get arg :allowMissing))
      (.setAllowMissing builder (get arg :allowMissing)))
    (when (some? (get arg :instance))
      (.setInstance builder (Instance/from-edn (get arg :instance))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^UpdateInstanceRequest arg]
  (when arg
    (let [res (cond-> {:instance (Instance/to-edn (.getInstance arg))}
                (.getAllowMissing arg) (assoc :allowMissing
                                         (.getAllowMissing arg))
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg)))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.run.v2/UpdateInstanceRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for updating an Instance.\n\nProtobuf type `google.cloud.run.v2.UpdateInstanceRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/UpdateInstanceRequest}
   [:allowMissing
    {:optional true,
     :doc
       "Optional. If set to `true`, and if the Instance does not exist, it will\ncreate a new one. The caller must have `run.instances.create` permissions\nif this is set to `true` and the Instance does not exist.\n\n`bool allow_missing = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:instance
    {:doc
       "Required. The Instance to be updated.\n\n`.google.cloud.run.v2.Instance instance = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.run.v2/Instance]
   [:updateMask
    {:optional true,
     :doc
       "Optional. The list of fields to be updated.\n\n`.google.protobuf.FieldMask update_mask = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/FieldMask]
   [:validateOnly
    {:optional true,
     :doc
       "Optional. Indicates that the request should be validated and default values\npopulated, without persisting the request or updating any resources.\n\n`bool validate_only = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]])

(global/include-registry! "gcp.run.v2.UpdateInstanceRequest"
                          {:gcp.run.v2/UpdateInstanceRequest schema})