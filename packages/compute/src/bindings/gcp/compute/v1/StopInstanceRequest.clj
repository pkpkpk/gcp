;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.StopInstanceRequest
  {:doc
     "<pre>\nA request message for Instances.Stop. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.StopInstanceRequest}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.cloud.compute.v1.StopInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798810103757
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810103757 :standard 1798810103758 :stress 1798810103759}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:23.762613198Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 StopInstanceRequest
            StopInstanceRequest$Builder]))

(declare from-edn to-edn)

(defn ^StopInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/StopInstanceRequest arg :from-edn)
  (let [builder (StopInstanceRequest/newBuilder)]
    (when (some? (get arg :discardLocalSsd))
      (.setDiscardLocalSsd builder (get arg :discardLocalSsd)))
    (when (some? (get arg :instance))
      (.setInstance builder (get arg :instance)))
    (when (some? (get arg :noGracefulShutdown))
      (.setNoGracefulShutdown builder (get arg :noGracefulShutdown)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^StopInstanceRequest arg]
  (when arg
    (let [res (cond-> {:instance (.getInstance arg),
                       :project (.getProject arg),
                       :zone (.getZone arg)}
                (.hasDiscardLocalSsd arg) (assoc :discardLocalSsd
                                            (.getDiscardLocalSsd arg))
                (.hasNoGracefulShutdown arg) (assoc :noGracefulShutdown
                                               (.getNoGracefulShutdown arg))
                (.hasRequestId arg) (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.compute.v1/StopInstanceRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA request message for Instances.Stop. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.StopInstanceRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/StopInstanceRequest}
   [:discardLocalSsd
    {:optional true,
     :getter-doc
       "<pre>\nThis property is required if the instance has any attached Local SSD disks.\nIf false, Local SSD data will be preserved when the instance is suspended.\nIf true, the contents of any attached Local SSD disks will be discarded.\n</pre>\n\n<code>optional bool discard_local_ssd = 319517903;</code>\n\n@return The discardLocalSsd.",
     :setter-doc
       "<pre>\nThis property is required if the instance has any attached Local SSD disks.\nIf false, Local SSD data will be preserved when the instance is suspended.\nIf true, the contents of any attached Local SSD disks will be discarded.\n</pre>\n\n<code>optional bool discard_local_ssd = 319517903;</code>\n\n@param value The discardLocalSsd to set.\n@return This builder for chaining."}
    :boolean]
   [:instance
    {:getter-doc
       "<pre>\nName of the instance resource to stop.\n</pre>\n\n<code>string instance = 18257045 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The instance.",
     :setter-doc
       "<pre>\nName of the instance resource to stop.\n</pre>\n\n<code>string instance = 18257045 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The instance to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:noGracefulShutdown
    {:optional true,
     :getter-doc
       "<pre>\nIf set to true, Graceful Shutdown is skipped.\n</pre>\n\n<code>optional bool no_graceful_shutdown = 336255890;</code>\n\n@return The noGracefulShutdown.",
     :setter-doc
       "<pre>\nIf set to true, Graceful Shutdown is skipped.\n</pre>\n\n<code>optional bool no_graceful_shutdown = 336255890;</code>\n\n@param value The noGracefulShutdown to set.\n@return This builder for chaining."}
    :boolean]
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
   [:zone
    {:getter-doc
       "<pre>\nThe name of the zone for this request.\n</pre>\n\n<code>\nstring zone = 3744684 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"zone\"];\n</code>\n\n@return The zone.",
     :setter-doc
       "<pre>\nThe name of the zone for this request.\n</pre>\n\n<code>\nstring zone = 3744684 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"zone\"];\n</code>\n\n@param value The zone to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.StopInstanceRequest"
                          {:gcp.compute.v1/StopInstanceRequest schema})