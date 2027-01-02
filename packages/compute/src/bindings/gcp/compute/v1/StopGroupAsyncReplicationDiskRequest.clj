;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.StopGroupAsyncReplicationDiskRequest
  {:doc
     "A request message for Disks.StopGroupAsyncReplication. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.StopGroupAsyncReplicationDiskRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.StopGroupAsyncReplicationDiskRequest"
   :gcp.dev/certification
     {:base-seed 1798842828643
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842828643 :standard 1798842828644 :stress 1798842828645}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:48.648868745Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.DisksStopGroupAsyncReplicationResource :as
             DisksStopGroupAsyncReplicationResource]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 StopGroupAsyncReplicationDiskRequest
            StopGroupAsyncReplicationDiskRequest$Builder]))

(declare from-edn to-edn)

(defn ^StopGroupAsyncReplicationDiskRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/StopGroupAsyncReplicationDiskRequest
                  arg
                  :from-edn)
  (let [builder (StopGroupAsyncReplicationDiskRequest/newBuilder)]
    (when (some? (get arg :disksStopGroupAsyncReplicationResourceResource))
      (.setDisksStopGroupAsyncReplicationResourceResource
        builder
        (DisksStopGroupAsyncReplicationResource/from-edn
          (get arg :disksStopGroupAsyncReplicationResourceResource))))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^StopGroupAsyncReplicationDiskRequest arg]
  (when arg
    (let [res (cond-> {:disksStopGroupAsyncReplicationResourceResource
                         (DisksStopGroupAsyncReplicationResource/to-edn
                           (.getDisksStopGroupAsyncReplicationResourceResource
                             arg)),
                       :project (.getProject arg),
                       :zone (.getZone arg)}
                (.hasRequestId arg) (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.compute.v1/StopGroupAsyncReplicationDiskRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Disks.StopGroupAsyncReplication. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.StopGroupAsyncReplicationDiskRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/StopGroupAsyncReplicationDiskRequest}
   [:disksStopGroupAsyncReplicationResourceResource
    {:doc
       "The body resource for this request\n\n`.google.cloud.compute.v1.DisksStopGroupAsyncReplicationResource disks_stop_group_async_replication_resource_resource = 346815509 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.compute.v1/DisksStopGroupAsyncReplicationResource]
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
       "The name of the zone for this request. This must be the zone of the primary\nor secondary disks in the consistency group.\n\n`string zone = 3744684 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"zone\"];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.StopGroupAsyncReplicationDiskRequest"
                          {:gcp.compute.v1/StopGroupAsyncReplicationDiskRequest
                             schema})