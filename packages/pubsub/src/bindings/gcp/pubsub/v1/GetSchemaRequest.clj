;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.GetSchemaRequest
  {:doc
     "Request for the GetSchema method.\n\nProtobuf type `google.pubsub.v1.GetSchemaRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.GetSchemaRequest"
   :gcp.dev/certification
     {:base-seed 1798842876708
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842876708 :standard 1798842876709 :stress 1798842876710}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:36.713792089Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 GetSchemaRequest GetSchemaRequest$Builder
            SchemaView]))

(declare from-edn to-edn)

(defn ^GetSchemaRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/GetSchemaRequest arg :from-edn)
  (let [builder (GetSchemaRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :view))
      (.setView builder (SchemaView/valueOf (get arg :view))))
    (.build builder)))

(defn to-edn
  [^GetSchemaRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (.getView arg) (assoc :view (.name (.getView arg))))]
      (global/strict! :gcp.pubsub.v1/GetSchemaRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the GetSchema method.\n\nProtobuf type `google.pubsub.v1.GetSchemaRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/GetSchemaRequest}
   [:name
    {:doc
       "Required. The name of the schema to get.\nFormat is `projects/{project}/schemas/{schema}`.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:view
    {:optional true,
     :doc
       "The set of fields to return in the response. If not set, returns a Schema\nwith all fields filled out. Set to `BASIC` to omit the `definition`.\n\n`.google.pubsub.v1.SchemaView view = 2;`"}
    [:enum {:closed true} "SCHEMA_VIEW_UNSPECIFIED" "BASIC" "FULL"]]])

(global/include-registry! "gcp.pubsub.v1.GetSchemaRequest"
                          {:gcp.pubsub.v1/GetSchemaRequest schema})