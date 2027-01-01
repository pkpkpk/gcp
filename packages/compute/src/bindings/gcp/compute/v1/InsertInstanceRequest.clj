;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InsertInstanceRequest
  {:doc
     "<pre>\nA request message for Instances.Insert. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InsertInstanceRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InsertInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798810105888
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810105888 :standard 1798810105889 :stress 1798810105890}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:25.997055042Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.Instance :as Instance]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InsertInstanceRequest
            InsertInstanceRequest$Builder]))

(declare from-edn to-edn)

(defn ^InsertInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InsertInstanceRequest arg :from-edn)
  (let [builder (InsertInstanceRequest/newBuilder)]
    (when (some? (get arg :instanceResource))
      (.setInstanceResource builder
                            (Instance/from-edn (get arg :instanceResource))))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (when (some? (get arg :sourceInstanceTemplate))
      (.setSourceInstanceTemplate builder (get arg :sourceInstanceTemplate)))
    (when (some? (get arg :sourceMachineImage))
      (.setSourceMachineImage builder (get arg :sourceMachineImage)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^InsertInstanceRequest arg]
  (when arg
    (let [res (cond-> {:instanceResource (Instance/to-edn (.getInstanceResource
                                                            arg)),
                       :project (.getProject arg),
                       :zone (.getZone arg)}
                (.hasRequestId arg) (assoc :requestId (.getRequestId arg))
                (.hasSourceInstanceTemplate arg) (assoc :sourceInstanceTemplate
                                                   (.getSourceInstanceTemplate
                                                     arg))
                (.hasSourceMachineImage arg) (assoc :sourceMachineImage
                                               (.getSourceMachineImage arg)))]
      (global/strict! :gcp.compute.v1/InsertInstanceRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA request message for Instances.Insert. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InsertInstanceRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InsertInstanceRequest}
   [:instanceResource
    {:getter-doc
       "<pre>\nThe body resource for this request\n</pre>\n\n<code>\n.google.cloud.compute.v1.Instance instance_resource = 215988344 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The instanceResource.",
     :setter-doc
       "<pre>\nThe body resource for this request\n</pre>\n\n<code>\n.google.cloud.compute.v1.Instance instance_resource = 215988344 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.compute.v1/Instance]
   [:project
    {:getter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>\nstring project = 227560217 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"project\"];\n</code>\n\n@return The project.",
     :setter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>\nstring project = 227560217 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"project\"];\n</code>\n\n@param value The project to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nAn optional request ID to identify requests. Specify a unique request ID so\nthat if you must retry your request, the server will know to ignore the\nrequest if it has already been completed.\n\nFor example, consider a situation where you make an initial request and\nthe request times out. If you make the request again with the same\nrequest ID, the server can check if original operation with the same\nrequest ID was received, and if so, will ignore the second request. This\nprevents clients from accidentally creating duplicate commitments.\n\nThe request ID must be\na valid UUID with the exception that zero UUID is not supported\n(00000000-0000-0000-0000-000000000000).\n</pre>\n\n<code>optional string request_id = 37109963;</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nAn optional request ID to identify requests. Specify a unique request ID so\nthat if you must retry your request, the server will know to ignore the\nrequest if it has already been completed.\n\nFor example, consider a situation where you make an initial request and\nthe request times out. If you make the request again with the same\nrequest ID, the server can check if original operation with the same\nrequest ID was received, and if so, will ignore the second request. This\nprevents clients from accidentally creating duplicate commitments.\n\nThe request ID must be\na valid UUID with the exception that zero UUID is not supported\n(00000000-0000-0000-0000-000000000000).\n</pre>\n\n<code>optional string request_id = 37109963;</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:sourceInstanceTemplate
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies instance template to create the instance.\n\nThis field is optional. It can be a full or partial URL. For example, the\nfollowing are all valid URLs to an instance template:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/global/instanceTemplates/instanceTemplate\n- projects/project/global/instanceTemplates/instanceTemplate\n- global/instanceTemplates/instanceTemplate\n</pre>\n\n<code>optional string source_instance_template = 332423616;</code>\n\n@return The sourceInstanceTemplate.",
     :setter-doc
       "<pre>\nSpecifies instance template to create the instance.\n\nThis field is optional. It can be a full or partial URL. For example, the\nfollowing are all valid URLs to an instance template:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/global/instanceTemplates/instanceTemplate\n- projects/project/global/instanceTemplates/instanceTemplate\n- global/instanceTemplates/instanceTemplate\n</pre>\n\n<code>optional string source_instance_template = 332423616;</code>\n\n@param value The sourceInstanceTemplate to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:sourceMachineImage
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the machine image to use to create the instance.\n\nThis field is optional. It can be a full or partial URL. For example, the\nfollowing are all valid URLs to a machine image:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/global/global/machineImages/machineImage\n- projects/project/global/global/machineImages/machineImage\n- global/machineImages/machineImage\n</pre>\n\n<code>optional string source_machine_image = 21769791;</code>\n\n@return The sourceMachineImage.",
     :setter-doc
       "<pre>\nSpecifies the machine image to use to create the instance.\n\nThis field is optional. It can be a full or partial URL. For example, the\nfollowing are all valid URLs to a machine image:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/global/global/machineImages/machineImage\n- projects/project/global/global/machineImages/machineImage\n- global/machineImages/machineImage\n</pre>\n\n<code>optional string source_machine_image = 21769791;</code>\n\n@param value The sourceMachineImage to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:zone
    {:getter-doc
       "<pre>\nThe name of the zone for this request.\n</pre>\n\n<code>\nstring zone = 3744684 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"zone\"];\n</code>\n\n@return The zone.",
     :setter-doc
       "<pre>\nThe name of the zone for this request.\n</pre>\n\n<code>\nstring zone = 3744684 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"zone\"];\n</code>\n\n@param value The zone to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.InsertInstanceRequest"
                          {:gcp.compute.v1/InsertInstanceRequest schema})