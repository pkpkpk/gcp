;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DeleteNetworkInterfaceInstanceRequest
  {:doc
     "A request message for Instances.DeleteNetworkInterface. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.DeleteNetworkInterfaceInstanceRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DeleteNetworkInterfaceInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798842834947
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842834947 :standard 1798842834948 :stress 1798842834949}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:54.952617315Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DeleteNetworkInterfaceInstanceRequest
            DeleteNetworkInterfaceInstanceRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteNetworkInterfaceInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DeleteNetworkInterfaceInstanceRequest
                  arg
                  :from-edn)
  (let [builder (DeleteNetworkInterfaceInstanceRequest/newBuilder)]
    (when (some? (get arg :instance))
      (.setInstance builder (get arg :instance)))
    (when (some? (get arg :networkInterfaceName))
      (.setNetworkInterfaceName builder (get arg :networkInterfaceName)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^DeleteNetworkInterfaceInstanceRequest arg]
  (when arg
    (let [res (cond-> {:instance (.getInstance arg),
                       :networkInterfaceName (.getNetworkInterfaceName arg),
                       :project (.getProject arg),
                       :zone (.getZone arg)}
                (.hasRequestId arg) (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.compute.v1/DeleteNetworkInterfaceInstanceRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Instances.DeleteNetworkInterface. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.DeleteNetworkInterfaceInstanceRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DeleteNetworkInterfaceInstanceRequest}
   [:instance
    {:doc
       "The instance name for this request stored as resource_id.\nName should conform to RFC1035 or be an unsigned long integer.\n\n`string instance = 18257045 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:networkInterfaceName
    {:doc
       "The name of the dynamic network interface to be deleted from the instance.\n\n`string network_interface_name = 381342722 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:project
    {:doc
       "Project ID for this request.\n\n`string project = 227560217 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"project\"];`"}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :doc
       "An optional request ID to identify requests. Specify a unique request ID so\nthat if you must retry your request, the server will know to ignore the\nrequest if it has already been completed.\n\nFor example, consider a situation where you make an initial request and\nthe request times out. If you make the request again with the same\nrequest ID, the server can check if original operation with the same\nrequest ID was received, and if so, will ignore the second request. This\nprevents clients from accidentally creating duplicate commitments.\n\nThe request ID must be\na valid UUID with the exception that zero UUID is not supported\n(00000000-0000-0000-0000-000000000000).\n\n`optional string request_id = 37109963;`"}
    [:string {:gen/max 1}]]
   [:zone
    {:doc
       "The name of the zone for this request.\n\n`string zone = 3744684 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"zone\"];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.DeleteNetworkInterfaceInstanceRequest"
                          {:gcp.compute.v1/DeleteNetworkInterfaceInstanceRequest
                             schema})