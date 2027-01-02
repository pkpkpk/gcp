;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.UpdateKmsKeyDiskRequest
  {:doc
     "A request message for Disks.UpdateKmsKey. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.UpdateKmsKeyDiskRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.UpdateKmsKeyDiskRequest"
   :gcp.dev/certification
     {:base-seed 1798842830754
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842830754 :standard 1798842830755 :stress 1798842830756}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:50.759110916Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.DiskUpdateKmsKeyRequest :as DiskUpdateKmsKeyRequest]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 UpdateKmsKeyDiskRequest
            UpdateKmsKeyDiskRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdateKmsKeyDiskRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/UpdateKmsKeyDiskRequest arg :from-edn)
  (let [builder (UpdateKmsKeyDiskRequest/newBuilder)]
    (when (some? (get arg :disk)) (.setDisk builder (get arg :disk)))
    (when (some? (get arg :diskUpdateKmsKeyRequestResource))
      (.setDiskUpdateKmsKeyRequestResource
        builder
        (DiskUpdateKmsKeyRequest/from-edn
          (get arg :diskUpdateKmsKeyRequestResource))))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^UpdateKmsKeyDiskRequest arg]
  (when arg
    (let [res (cond-> {:disk (.getDisk arg),
                       :diskUpdateKmsKeyRequestResource
                         (DiskUpdateKmsKeyRequest/to-edn
                           (.getDiskUpdateKmsKeyRequestResource arg)),
                       :project (.getProject arg),
                       :zone (.getZone arg)}
                (.hasRequestId arg) (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.compute.v1/UpdateKmsKeyDiskRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Disks.UpdateKmsKey. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.UpdateKmsKeyDiskRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/UpdateKmsKeyDiskRequest}
   [:disk
    {:doc
       "Name of the Disk resource, should conform to RFC1035.\n\n`string disk = 3083677 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:diskUpdateKmsKeyRequestResource
    {:doc
       "The body resource for this request\n\n`.google.cloud.compute.v1.DiskUpdateKmsKeyRequest disk_update_kms_key_request_resource = 178025952 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.compute.v1/DiskUpdateKmsKeyRequest]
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

(global/include-registry! "gcp.compute.v1.UpdateKmsKeyDiskRequest"
                          {:gcp.compute.v1/UpdateKmsKeyDiskRequest schema})