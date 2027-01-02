;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.TestIamPermissionsInstanceRequest
  {:doc
     "A request message for Instances.TestIamPermissions. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.TestIamPermissionsInstanceRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.TestIamPermissionsInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798842834570
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842834570 :standard 1798842834571 :stress 1798842834572}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:54.582994248Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.TestPermissionsRequest :as TestPermissionsRequest]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 TestIamPermissionsInstanceRequest
            TestIamPermissionsInstanceRequest$Builder]))

(declare from-edn to-edn)

(defn ^TestIamPermissionsInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/TestIamPermissionsInstanceRequest
                  arg
                  :from-edn)
  (let [builder (TestIamPermissionsInstanceRequest/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :resource))
      (.setResource builder (get arg :resource)))
    (when (some? (get arg :testPermissionsRequestResource))
      (.setTestPermissionsRequestResource
        builder
        (TestPermissionsRequest/from-edn
          (get arg :testPermissionsRequestResource))))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^TestIamPermissionsInstanceRequest arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg),
                       :resource (.getResource arg),
                       :testPermissionsRequestResource
                         (TestPermissionsRequest/to-edn
                           (.getTestPermissionsRequestResource arg)),
                       :zone (.getZone arg)})]
      (global/strict! :gcp.compute.v1/TestIamPermissionsInstanceRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Instances.TestIamPermissions. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.TestIamPermissionsInstanceRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/TestIamPermissionsInstanceRequest}
   [:project
    {:doc
       "Project ID for this request.\n\n`string project = 227560217 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:resource
    {:doc
       "Name or id of the resource for this request.\n\n`string resource = 195806222 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:testPermissionsRequestResource
    {:doc
       "The body resource for this request\n\n`.google.cloud.compute.v1.TestPermissionsRequest test_permissions_request_resource = 439214758 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.compute.v1/TestPermissionsRequest]
   [:zone
    {:doc
       "The name of the zone for this request.\n\n`string zone = 3744684 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.TestIamPermissionsInstanceRequest"
                          {:gcp.compute.v1/TestIamPermissionsInstanceRequest
                             schema})