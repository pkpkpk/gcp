;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.GetSchemaRequest
  {:doc
     "<pre>\nRequest for the GetSchema method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.GetSchemaRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.GetSchemaRequest"
   :gcp.dev/certification
     {:base-seed 1797003899287
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003899287 :standard 1797003899288 :stress 1797003899289}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:00.220536403Z"}}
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
  {:post [(global/strict! :gcp.pubsub.v1/GetSchemaRequest % :to-edn)]}
  (when arg
    (cond-> {:name (.getName arg)}
      (.getView arg) (assoc :view (.name (.getView arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the GetSchema method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.GetSchemaRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/GetSchemaRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the schema to get.\nFormat is `projects/{project}/schemas/{schema}`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the schema to get.\nFormat is `projects/{project}/schemas/{schema}`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:view
    {:optional true,
     :getter-doc
       "<pre>\nThe set of fields to return in the response. If not set, returns a Schema\nwith all fields filled out. Set to `BASIC` to omit the `definition`.\n</pre>\n\n<code>.google.pubsub.v1.SchemaView view = 2;</code>\n\n@return The view.",
     :setter-doc
       "<pre>\nThe set of fields to return in the response. If not set, returns a Schema\nwith all fields filled out. Set to `BASIC` to omit the `definition`.\n</pre>\n\n<code>.google.pubsub.v1.SchemaView view = 2;</code>\n\n@param value The view to set.\n@return This builder for chaining."}
    [:enum {:closed true} "SCHEMA_VIEW_UNSPECIFIED" "BASIC" "FULL"]]])

(global/include-registry! "gcp.pubsub.v1.GetSchemaRequest"
                          {:gcp.pubsub.v1/GetSchemaRequest schema})