;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.CreateConnectionRequest
  {:doc
     "Message for creating a Connection\n\nProtobuf type `google.devtools.cloudbuild.v2.CreateConnectionRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.CreateConnectionRequest"
   :gcp.dev/certification
     {:base-seed 1798854194509
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854194509 :standard 1798854194510 :stress 1798854194511}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:14.574465438Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.cloudbuild.v2.Connection :as Connection]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 CreateConnectionRequest
            CreateConnectionRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateConnectionRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/CreateConnectionRequest arg :from-edn)
  (let [builder (CreateConnectionRequest/newBuilder)]
    (when (some? (get arg :connection))
      (.setConnection builder (Connection/from-edn (get arg :connection))))
    (when (some? (get arg :connectionId))
      (.setConnectionId builder (get arg :connectionId)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^CreateConnectionRequest arg]
  (when arg
    (let [res (cond-> {:connection (Connection/to-edn (.getConnection arg)),
                       :connectionId (.getConnectionId arg),
                       :parent (.getParent arg)})]
      (global/strict! :gcp.cloudbuild.v2/CreateConnectionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Message for creating a Connection\n\nProtobuf type `google.devtools.cloudbuild.v2.CreateConnectionRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/CreateConnectionRequest}
   [:connection
    {:doc
       "Required. The Connection to create.\n\n`.google.devtools.cloudbuild.v2.Connection connection = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v2/Connection]
   [:connectionId
    {:doc
       "Required. The ID to use for the Connection, which will become the final\ncomponent of the Connection's resource name. Names must be unique\nper-project per-location. Allows alphanumeric characters and any of\n-._~%!$&'()*+,;=&#64;.\n\n`string connection_id = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. Project and location where the connection will be created.\nFormat: `projects/*/locations/*`.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.CreateConnectionRequest"
                          {:gcp.cloudbuild.v2/CreateConnectionRequest schema})