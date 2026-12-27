;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.DeleteSchemaRequest
  {:doc
     "<pre>\nRequest for the `DeleteSchema` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DeleteSchemaRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.DeleteSchemaRequest"
   :gcp.dev/certification
     {:base-seed 1798407892516
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798407892516 :standard 1798407892517 :stress 1798407892518}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:45:02.354045832Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 DeleteSchemaRequest
            DeleteSchemaRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteSchemaRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/DeleteSchemaRequest arg :from-edn)
  (let [builder (DeleteSchemaRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^DeleteSchemaRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/DeleteSchemaRequest % :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the `DeleteSchema` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DeleteSchemaRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/DeleteSchemaRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. Name of the schema to delete.\nFormat is `projects/{project}/schemas/{schema}`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. Name of the schema to delete.\nFormat is `projects/{project}/schemas/{schema}`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.DeleteSchemaRequest"
                          {:gcp.pubsub.v1/DeleteSchemaRequest schema})