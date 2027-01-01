;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.TestIamPermissionsImageRequest
  {:doc
     "<pre>\nA request message for Images.TestIamPermissions. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.TestIamPermissionsImageRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.TestIamPermissionsImageRequest"
   :gcp.dev/certification
     {:base-seed 1798810106062
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810106062 :standard 1798810106063 :stress 1798810106064}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:26.071552518Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.TestPermissionsRequest :as TestPermissionsRequest]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 TestIamPermissionsImageRequest
            TestIamPermissionsImageRequest$Builder]))

(declare from-edn to-edn)

(defn ^TestIamPermissionsImageRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/TestIamPermissionsImageRequest arg :from-edn)
  (let [builder (TestIamPermissionsImageRequest/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :resource))
      (.setResource builder (get arg :resource)))
    (when (some? (get arg :testPermissionsRequestResource))
      (.setTestPermissionsRequestResource
        builder
        (TestPermissionsRequest/from-edn
          (get arg :testPermissionsRequestResource))))
    (.build builder)))

(defn to-edn
  [^TestIamPermissionsImageRequest arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg),
                       :resource (.getResource arg),
                       :testPermissionsRequestResource
                         (TestPermissionsRequest/to-edn
                           (.getTestPermissionsRequestResource arg))})]
      (global/strict! :gcp.compute.v1/TestIamPermissionsImageRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA request message for Images.TestIamPermissions. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.TestIamPermissionsImageRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/TestIamPermissionsImageRequest}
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
    :gcp.compute.v1/TestPermissionsRequest]])

(global/include-registry! "gcp.compute.v1.TestIamPermissionsImageRequest"
                          {:gcp.compute.v1/TestIamPermissionsImageRequest
                             schema})