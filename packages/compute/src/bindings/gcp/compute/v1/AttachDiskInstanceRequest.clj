;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.AttachDiskInstanceRequest
  {:doc
     "<pre>\nA request message for Instances.AttachDisk. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AttachDiskInstanceRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.AttachDiskInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798810107245
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810107245 :standard 1798810107246 :stress 1798810107247}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:27.287781381Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.AttachedDisk :as AttachedDisk]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 AttachDiskInstanceRequest
            AttachDiskInstanceRequest$Builder]))

(declare from-edn to-edn)

(defn ^AttachDiskInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/AttachDiskInstanceRequest arg :from-edn)
  (let [builder (AttachDiskInstanceRequest/newBuilder)]
    (when (some? (get arg :attachedDiskResource))
      (.setAttachedDiskResource builder
                                (AttachedDisk/from-edn
                                  (get arg :attachedDiskResource))))
    (when (some? (get arg :forceAttach))
      (.setForceAttach builder (get arg :forceAttach)))
    (when (some? (get arg :instance))
      (.setInstance builder (get arg :instance)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^AttachDiskInstanceRequest arg]
  (when arg
    (let [res (cond-> {:attachedDiskResource (AttachedDisk/to-edn
                                               (.getAttachedDiskResource arg)),
                       :instance (.getInstance arg),
                       :project (.getProject arg),
                       :zone (.getZone arg)}
                (.hasForceAttach arg) (assoc :forceAttach (.getForceAttach arg))
                (.hasRequestId arg) (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.compute.v1/AttachDiskInstanceRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA request message for Instances.AttachDisk. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AttachDiskInstanceRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/AttachDiskInstanceRequest}
   [:attachedDiskResource
    {:getter-doc
       "<pre>\nThe body resource for this request\n</pre>\n\n<code>\n.google.cloud.compute.v1.AttachedDisk attached_disk_resource = 90605845 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The attachedDiskResource.",
     :setter-doc
       "<pre>\nThe body resource for this request\n</pre>\n\n<code>\n.google.cloud.compute.v1.AttachedDisk attached_disk_resource = 90605845 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.compute.v1/AttachedDisk]
   [:forceAttach
    {:optional true,
     :getter-doc
       "<pre>\nWhether to force attach the regional disk even if it's currently attached\nto another instance. If you try to force attach a zonal disk to an\ninstance, you will receive an error.\n</pre>\n\n<code>optional bool force_attach = 142758425;</code>\n\n@return The forceAttach.",
     :setter-doc
       "<pre>\nWhether to force attach the regional disk even if it's currently attached\nto another instance. If you try to force attach a zonal disk to an\ninstance, you will receive an error.\n</pre>\n\n<code>optional bool force_attach = 142758425;</code>\n\n@param value The forceAttach to set.\n@return This builder for chaining."}
    :boolean]
   [:instance
    {:getter-doc
       "<pre>\nThe instance name for this request.\n</pre>\n\n<code>string instance = 18257045 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The instance.",
     :setter-doc
       "<pre>\nThe instance name for this request.\n</pre>\n\n<code>string instance = 18257045 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The instance to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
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

(global/include-registry! "gcp.compute.v1.AttachDiskInstanceRequest"
                          {:gcp.compute.v1/AttachDiskInstanceRequest schema})