;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.TestPermissionsResponse
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.TestPermissionsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.TestPermissionsResponse"
   :gcp.dev/certification
     {:base-seed 1798810101021
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101021 :standard 1798810101022 :stress 1798810101023}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.030802679Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 TestPermissionsResponse
            TestPermissionsResponse$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^TestPermissionsResponse from-edn
  [arg]
  (global/strict! :gcp.compute.v1/TestPermissionsResponse arg :from-edn)
  (let [builder (TestPermissionsResponse/newBuilder)]
    (when (seq (get arg :permissions))
      (.addAllPermissions builder (seq (get arg :permissions))))
    (.build builder)))

(defn to-edn
  [^TestPermissionsResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getPermissionsList arg))
                  (assoc :permissions
                    (protobuf/ProtocolStringList-to-edn (.getPermissionsList
                                                          arg))))]
      (global/strict! :gcp.compute.v1/TestPermissionsResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.TestPermissionsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/TestPermissionsResponse}
   [:permissions
    {:optional true,
     :getter-doc
       "<pre>\nA subset of `TestPermissionsRequest.permissions` that the caller is\nallowed.\n</pre>\n\n<code>repeated string permissions = 59962500;</code>\n\n@return A list containing the permissions.",
     :setter-doc
       "<pre>\nA subset of `TestPermissionsRequest.permissions` that the caller is\nallowed.\n</pre>\n\n<code>repeated string permissions = 59962500;</code>\n\n@param values The permissions to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.compute.v1.TestPermissionsResponse"
                          {:gcp.compute.v1/TestPermissionsResponse schema})