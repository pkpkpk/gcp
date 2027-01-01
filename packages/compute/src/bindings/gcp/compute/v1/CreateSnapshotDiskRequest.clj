;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.CreateSnapshotDiskRequest
  {:doc
     "<pre>\nA request message for Disks.CreateSnapshot. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.CreateSnapshotDiskRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.CreateSnapshotDiskRequest"
   :gcp.dev/certification
     {:base-seed 1798810105221
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810105221 :standard 1798810105222 :stress 1798810105223}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:25.270093300Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.Snapshot :as Snapshot]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 CreateSnapshotDiskRequest
            CreateSnapshotDiskRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateSnapshotDiskRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/CreateSnapshotDiskRequest arg :from-edn)
  (let [builder (CreateSnapshotDiskRequest/newBuilder)]
    (when (some? (get arg :disk)) (.setDisk builder (get arg :disk)))
    (when (some? (get arg :guestFlush))
      (.setGuestFlush builder (get arg :guestFlush)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (when (some? (get arg :snapshotResource))
      (.setSnapshotResource builder
                            (Snapshot/from-edn (get arg :snapshotResource))))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^CreateSnapshotDiskRequest arg]
  (when arg
    (let [res (cond-> {:disk (.getDisk arg),
                       :project (.getProject arg),
                       :snapshotResource (Snapshot/to-edn (.getSnapshotResource
                                                            arg)),
                       :zone (.getZone arg)}
                (.hasGuestFlush arg) (assoc :guestFlush (.getGuestFlush arg))
                (.hasRequestId arg) (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.compute.v1/CreateSnapshotDiskRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA request message for Disks.CreateSnapshot. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.CreateSnapshotDiskRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/CreateSnapshotDiskRequest}
   [:disk
    {:getter-doc
       "<pre>\nName of the persistent disk to snapshot.\n</pre>\n\n<code>string disk = 3083677 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The disk.",
     :setter-doc
       "<pre>\nName of the persistent disk to snapshot.\n</pre>\n\n<code>string disk = 3083677 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The disk to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:guestFlush
    {:optional true,
     :getter-doc
       "<pre>\n[Input Only] Whether to attempt an application consistent snapshot by\ninforming the OS to prepare for the snapshot process.\n</pre>\n\n<code>optional bool guest_flush = 385550813;</code>\n\n@return The guestFlush.",
     :setter-doc
       "<pre>\n[Input Only] Whether to attempt an application consistent snapshot by\ninforming the OS to prepare for the snapshot process.\n</pre>\n\n<code>optional bool guest_flush = 385550813;</code>\n\n@param value The guestFlush to set.\n@return This builder for chaining."}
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
   [:snapshotResource
    {:getter-doc
       "<pre>\nThe body resource for this request\n</pre>\n\n<code>\n.google.cloud.compute.v1.Snapshot snapshot_resource = 481319977 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The snapshotResource.",
     :setter-doc
       "<pre>\nThe body resource for this request\n</pre>\n\n<code>\n.google.cloud.compute.v1.Snapshot snapshot_resource = 481319977 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.compute.v1/Snapshot]
   [:zone
    {:getter-doc
       "<pre>\nThe name of the zone for this request.\n</pre>\n\n<code>\nstring zone = 3744684 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"zone\"];\n</code>\n\n@return The zone.",
     :setter-doc
       "<pre>\nThe name of the zone for this request.\n</pre>\n\n<code>\nstring zone = 3744684 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"zone\"];\n</code>\n\n@param value The zone to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.CreateSnapshotDiskRequest"
                          {:gcp.compute.v1/CreateSnapshotDiskRequest schema})