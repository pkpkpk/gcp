;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ValidateSchemaRequest
  {:doc
     "<pre>\nRequest for the `ValidateSchema` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ValidateSchemaRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ValidateSchemaRequest"
   :gcp.dev/certification
     {:base-seed 1798407783105
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798407783105 :standard 1798407783106 :stress 1798407783107}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:43:14.863480618Z"}}
  (:require [gcp.global :as global]
            [gcp.pubsub.v1.Schema :as Schema])
  (:import [com.google.pubsub.v1 ValidateSchemaRequest
            ValidateSchemaRequest$Builder]))

(declare from-edn to-edn)

(defn ^ValidateSchemaRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ValidateSchemaRequest arg :from-edn)
  (let [builder (ValidateSchemaRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :schema))
      (.setSchema builder (Schema/from-edn (get arg :schema))))
    (.build builder)))

(defn to-edn
  [^ValidateSchemaRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/ValidateSchemaRequest % :to-edn)]}
  (when arg
    (cond-> {:parent (.getParent arg),
             :schema (Schema/to-edn (.getSchema arg))})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the `ValidateSchema` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ValidateSchemaRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ValidateSchemaRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The name of the project in which to validate schemas.\nFormat is `projects/{project-id}`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The name of the project in which to validate schemas.\nFormat is `projects/{project-id}`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:schema
    {:getter-doc
       "<pre>\nRequired. The schema object to validate.\n</pre>\n\n<code>.google.pubsub.v1.Schema schema = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The schema.",
     :setter-doc
       "<pre>\nRequired. The schema object to validate.\n</pre>\n\n<code>.google.pubsub.v1.Schema schema = 2 [(.google.api.field_behavior) = REQUIRED];</code>"}
    :gcp.pubsub.v1/Schema]])

(global/include-registry! "gcp.pubsub.v1.ValidateSchemaRequest"
                          {:gcp.pubsub.v1/ValidateSchemaRequest schema})