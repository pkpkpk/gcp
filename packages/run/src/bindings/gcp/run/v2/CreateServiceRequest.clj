;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.CreateServiceRequest
  {:doc
     "<pre>\nRequest message for creating a Service.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.CreateServiceRequest}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.CreateServiceRequest"
   :gcp.dev/certification
     {:base-seed 1798408371301
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408371301 :standard 1798408371302 :stress 1798408371303}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:52:54.584902231Z"}}
  (:require [gcp.global :as global]
            [gcp.run.v2.Service :as Service])
  (:import [com.google.cloud.run.v2 CreateServiceRequest
            CreateServiceRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateServiceRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/CreateServiceRequest arg :from-edn)
  (let [builder (CreateServiceRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :service))
      (.setService builder (Service/from-edn (get arg :service))))
    (when (some? (get arg :serviceId))
      (.setServiceId builder (get arg :serviceId)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^CreateServiceRequest arg]
  {:post [(global/strict! :gcp.run.v2/CreateServiceRequest % :to-edn)]}
  (when arg
    (cond-> {:parent (.getParent arg),
             :service (Service/to-edn (.getService arg))}
      (some->> (.getServiceId arg)
               (not= ""))
        (assoc :serviceId (.getServiceId arg))
      (.getValidateOnly arg) (assoc :validateOnly (.getValidateOnly arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for creating a Service.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.CreateServiceRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/CreateServiceRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The location and project in which this service should be created.\nFormat: projects/{project}/locations/{location}, where {project} can be\nproject id or number. Only lowercase characters, digits, and hyphens.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The location and project in which this service should be created.\nFormat: projects/{project}/locations/{location}, where {project} can be\nproject id or number. Only lowercase characters, digits, and hyphens.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:service
    {:getter-doc
       "<pre>\nRequired. The Service instance to create.\n</pre>\n\n<code>.google.cloud.run.v2.Service service = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The service.",
     :setter-doc
       "<pre>\nRequired. The Service instance to create.\n</pre>\n\n<code>.google.cloud.run.v2.Service service = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.run.v2/Service]
   [:serviceId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The unique identifier for the Service. It must begin with letter,\nand cannot end with hyphen; must contain fewer than 50 characters.\nThe name of the service becomes {parent}/services/{service_id}.\nIf not provided, the server will generate a unique `service_id`.\n</pre>\n\n<code>string service_id = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The serviceId.",
     :setter-doc
       "<pre>\nOptional. The unique identifier for the Service. It must begin with letter,\nand cannot end with hyphen; must contain fewer than 50 characters.\nThe name of the service becomes {parent}/services/{service_id}.\nIf not provided, the server will generate a unique `service_id`.\n</pre>\n\n<code>string service_id = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The serviceId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nIndicates that the request should be validated and default values\npopulated, without persisting the request or creating any resources.\n</pre>\n\n<code>bool validate_only = 4;</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nIndicates that the request should be validated and default values\npopulated, without persisting the request or creating any resources.\n</pre>\n\n<code>bool validate_only = 4;</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.run.v2.CreateServiceRequest"
                          {:gcp.run.v2/CreateServiceRequest schema})