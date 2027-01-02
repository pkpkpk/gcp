;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.TestPermissionsRequest
  {:doc "Protobuf type `google.cloud.compute.v1.TestPermissionsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.TestPermissionsRequest"
   :gcp.dev/certification
     {:base-seed 1798842833070
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842833070 :standard 1798842833071 :stress 1798842833072}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:53.077969596Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 TestPermissionsRequest
            TestPermissionsRequest$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^TestPermissionsRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/TestPermissionsRequest arg :from-edn)
  (let [builder (TestPermissionsRequest/newBuilder)]
    (when (seq (get arg :permissions))
      (.addAllPermissions builder (seq (get arg :permissions))))
    (.build builder)))

(defn to-edn
  [^TestPermissionsRequest arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getPermissionsList arg))
                  (assoc :permissions
                    (protobuf/ProtocolStringList-to-edn (.getPermissionsList
                                                          arg))))]
      (global/strict! :gcp.compute.v1/TestPermissionsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.TestPermissionsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/TestPermissionsRequest}
   [:permissions
    {:optional true,
     :doc
       "The set of permissions to check for the 'resource'. Permissions with\nwildcards (such as '*' or 'storage.*') are not allowed.\n\n`repeated string permissions = 59962500;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.compute.v1.TestPermissionsRequest"
                          {:gcp.compute.v1/TestPermissionsRequest schema})