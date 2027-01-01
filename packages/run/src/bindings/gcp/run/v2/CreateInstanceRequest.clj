;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.CreateInstanceRequest
  {:doc "Protobuf type {@code google.cloud.run.v2.CreateInstanceRequest}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.CreateInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798637214656
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637214656 :standard 1798637214657 :stress 1798637214658}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:54.920130384Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global]
            [gcp.run.v2.Instance :as Instance])
  (:import [com.google.cloud.run.v2 CreateInstanceRequest
            CreateInstanceRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/CreateInstanceRequest arg :from-edn)
  (let [builder (CreateInstanceRequest/newBuilder)]
    (when (some? (get arg :instance))
      (.setInstance builder (Instance/from-edn (get arg :instance))))
    (when (some? (get arg :instanceId))
      (.setInstanceId builder (get arg :instanceId)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^CreateInstanceRequest arg]
  (when arg
    (let [res (cond-> {:instance (Instance/to-edn (.getInstance arg)),
                       :parent (.getParent arg)}
                (some->> (.getInstanceId arg)
                         (not= ""))
                  (assoc :instanceId (.getInstanceId arg))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.run.v2/CreateInstanceRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type {@code google.cloud.run.v2.CreateInstanceRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/CreateInstanceRequest}
   [:instance
    {:getter-doc
       "<code>.google.cloud.run.v2.Instance instance = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The instance.",
     :setter-doc
       "<code>.google.cloud.run.v2.Instance instance = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.run.v2/Instance]
   [:instanceId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The unique identifier for the Instance. It must begin with\nletter, and cannot end with hyphen; must contain fewer than 50 characters.\nThe name of the instance becomes {parent}/instances/{instance_id}.\nIf not provided, the server will generate a unique `instance_id`.\n</pre>\n\n<code>string instance_id = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The instanceId.",
     :setter-doc
       "<pre>\nOptional. The unique identifier for the Instance. It must begin with\nletter, and cannot end with hyphen; must contain fewer than 50 characters.\nThe name of the instance becomes {parent}/instances/{instance_id}.\nIf not provided, the server will generate a unique `instance_id`.\n</pre>\n\n<code>string instance_id = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The instanceId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The location and project in which this Instance should be\ncreated.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The location and project in which this Instance should be\ncreated.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Indicates that the request should be validated and default values\npopulated, without persisting the request or creating any resources.\n</pre>\n\n<code>bool validate_only = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nOptional. Indicates that the request should be validated and default values\npopulated, without persisting the request or creating any resources.\n</pre>\n\n<code>bool validate_only = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.run.v2.CreateInstanceRequest"
                          {:gcp.run.v2/CreateInstanceRequest schema})