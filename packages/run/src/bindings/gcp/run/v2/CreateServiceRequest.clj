;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.CreateServiceRequest
  {:doc
     "Request message for creating a Service.\n\nProtobuf type `google.cloud.run.v2.CreateServiceRequest`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.CreateServiceRequest"
   :gcp.dev/certification
     {:base-seed 1798842883174
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842883174 :standard 1798842883175 :stress 1798842883176}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:43.508225031Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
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
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :service (Service/to-edn (.getService arg))}
                (some->> (.getServiceId arg)
                         (not= ""))
                  (assoc :serviceId (.getServiceId arg))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.run.v2/CreateServiceRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for creating a Service.\n\nProtobuf type `google.cloud.run.v2.CreateServiceRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/CreateServiceRequest}
   [:parent
    {:doc
       "Required. The location and project in which this service should be created.\nFormat: projects/{project}/locations/{location}, where {project} can be\nproject id or number. Only lowercase characters, digits, and hyphens.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:service
    {:doc
       "Required. The Service instance to create.\n\n`.google.cloud.run.v2.Service service = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.run.v2/Service]
   [:serviceId
    {:optional true,
     :doc
       "Optional. The unique identifier for the Service. It must begin with letter,\nand cannot end with hyphen; must contain fewer than 50 characters.\nThe name of the service becomes {parent}/services/{service_id}.\nIf not provided, the server will generate a unique `service_id`.\n\n`string service_id = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :doc
       "Indicates that the request should be validated and default values\npopulated, without persisting the request or creating any resources.\n\n`bool validate_only = 4;`"}
    :boolean]])

(global/include-registry! "gcp.run.v2.CreateServiceRequest"
                          {:gcp.run.v2/CreateServiceRequest schema})