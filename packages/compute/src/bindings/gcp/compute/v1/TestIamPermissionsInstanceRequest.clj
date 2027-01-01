;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.TestIamPermissionsInstanceRequest
  {:doc
     "<pre>\nA request message for Instances.TestIamPermissions. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.TestIamPermissionsInstanceRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.TestIamPermissionsInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798810107402
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810107402 :standard 1798810107403 :stress 1798810107404}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:27.414441180Z"}}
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
      "<pre>\nA request message for Instances.TestIamPermissions. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.TestIamPermissionsInstanceRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/TestIamPermissionsInstanceRequest}
   [:project
    {:getter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>string project = 227560217 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The project.",
     :setter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>string project = 227560217 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The project to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:resource
    {:getter-doc
       "<pre>\nName or id of the resource for this request.\n</pre>\n\n<code>string resource = 195806222 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The resource.",
     :setter-doc
       "<pre>\nName or id of the resource for this request.\n</pre>\n\n<code>string resource = 195806222 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The resource to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:testPermissionsRequestResource
    {:getter-doc
       "<pre>\nThe body resource for this request\n</pre>\n\n<code>\n.google.cloud.compute.v1.TestPermissionsRequest test_permissions_request_resource = 439214758 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The testPermissionsRequestResource.",
     :setter-doc
       "<pre>\nThe body resource for this request\n</pre>\n\n<code>\n.google.cloud.compute.v1.TestPermissionsRequest test_permissions_request_resource = 439214758 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.compute.v1/TestPermissionsRequest]
   [:zone
    {:getter-doc
       "<pre>\nThe name of the zone for this request.\n</pre>\n\n<code>string zone = 3744684 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The zone.",
     :setter-doc
       "<pre>\nThe name of the zone for this request.\n</pre>\n\n<code>string zone = 3744684 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The zone to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.TestIamPermissionsInstanceRequest"
                          {:gcp.compute.v1/TestIamPermissionsInstanceRequest
                             schema})