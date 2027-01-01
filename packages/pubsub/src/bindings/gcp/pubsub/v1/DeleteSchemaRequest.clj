;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.DeleteSchemaRequest
  {:doc
     "<pre>\nRequest for the `DeleteSchema` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DeleteSchemaRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.DeleteSchemaRequest"
   :gcp.dev/certification
     {:base-seed 1798637204194
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637204194 :standard 1798637204195 :stress 1798637204196}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:44.197642743Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.pubsub.v1/DeleteSchemaRequest res :to-edn)
      res)))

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