;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ValidateSchemaRequest
  {:doc
     "Request for the `ValidateSchema` method.\n\nProtobuf type `google.pubsub.v1.ValidateSchemaRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ValidateSchemaRequest"
   :gcp.dev/certification
     {:base-seed 1798842879355
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842879355 :standard 1798842879356 :stress 1798842879357}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:39.394815501Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :schema (Schema/to-edn (.getSchema arg))})]
      (global/strict! :gcp.pubsub.v1/ValidateSchemaRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the `ValidateSchema` method.\n\nProtobuf type `google.pubsub.v1.ValidateSchemaRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ValidateSchemaRequest}
   [:parent
    {:doc
       "Required. The name of the project in which to validate schemas.\nFormat is `projects/{project-id}`.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:schema
    {:doc
       "Required. The schema object to validate.\n\n`.google.pubsub.v1.Schema schema = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.pubsub.v1/Schema]])

(global/include-registry! "gcp.pubsub.v1.ValidateSchemaRequest"
                          {:gcp.pubsub.v1/ValidateSchemaRequest schema})