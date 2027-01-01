;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.UpdateInstanceRequest
  {:doc
     "<pre>\nRequest message for updating an Instance.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.UpdateInstanceRequest}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.UpdateInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798637212420
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637212420 :standard 1798637212421 :stress 1798637212422}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:52.690385654Z"}}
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
      "<pre>\nRequest message for updating an Instance.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.UpdateInstanceRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/UpdateInstanceRequest}
   [:allowMissing
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set to `true`, and if the Instance does not exist, it will\ncreate a new one. The caller must have `run.instances.create` permissions\nif this is set to `true` and the Instance does not exist.\n</pre>\n\n<code>bool allow_missing = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The allowMissing.",
     :setter-doc
       "<pre>\nOptional. If set to `true`, and if the Instance does not exist, it will\ncreate a new one. The caller must have `run.instances.create` permissions\nif this is set to `true` and the Instance does not exist.\n</pre>\n\n<code>bool allow_missing = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The allowMissing to set.\n@return This builder for chaining."}
    :boolean]
   [:instance
    {:getter-doc
       "<pre>\nRequired. The Instance to be updated.\n</pre>\n\n<code>.google.cloud.run.v2.Instance instance = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The instance.",
     :setter-doc
       "<pre>\nRequired. The Instance to be updated.\n</pre>\n\n<code>.google.cloud.run.v2.Instance instance = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.run.v2/Instance]
   [:updateMask
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The list of fields to be updated.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nOptional. The list of fields to be updated.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Indicates that the request should be validated and default values\npopulated, without persisting the request or updating any resources.\n</pre>\n\n<code>bool validate_only = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nOptional. Indicates that the request should be validated and default values\npopulated, without persisting the request or updating any resources.\n</pre>\n\n<code>bool validate_only = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.run.v2.UpdateInstanceRequest"
                          {:gcp.run.v2/UpdateInstanceRequest schema})