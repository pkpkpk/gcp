;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.SchemaSettings
  {:doc
     "Settings for validating messages published against a schema.\n\nProtobuf type `google.pubsub.v1.SchemaSettings`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.SchemaSettings"
   :gcp.dev/certification
     {:base-seed 1798842876377
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842876377 :standard 1798842876378 :stress 1798842876379}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:36.382752793Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 Encoding SchemaSettings
            SchemaSettings$Builder]))

(declare from-edn to-edn)

(defn ^SchemaSettings from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/SchemaSettings arg :from-edn)
  (let [builder (SchemaSettings/newBuilder)]
    (when (some? (get arg :encoding))
      (.setEncoding builder (Encoding/valueOf (get arg :encoding))))
    (when (some? (get arg :firstRevisionId))
      (.setFirstRevisionId builder (get arg :firstRevisionId)))
    (when (some? (get arg :lastRevisionId))
      (.setLastRevisionId builder (get arg :lastRevisionId)))
    (when (some? (get arg :schema)) (.setSchema builder (get arg :schema)))
    (.build builder)))

(defn to-edn
  [^SchemaSettings arg]
  (when arg
    (let [res (cond-> {:schema (.getSchema arg)}
                (.getEncoding arg) (assoc :encoding (.name (.getEncoding arg)))
                (some->> (.getFirstRevisionId arg)
                         (not= ""))
                  (assoc :firstRevisionId (.getFirstRevisionId arg))
                (some->> (.getLastRevisionId arg)
                         (not= ""))
                  (assoc :lastRevisionId (.getLastRevisionId arg)))]
      (global/strict! :gcp.pubsub.v1/SchemaSettings res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Settings for validating messages published against a schema.\n\nProtobuf type `google.pubsub.v1.SchemaSettings`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/SchemaSettings}
   [:encoding
    {:optional true,
     :doc
       "Optional. The encoding of messages validated against `schema`.\n\n`.google.pubsub.v1.Encoding encoding = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:enum {:closed true} "ENCODING_UNSPECIFIED" "JSON" "BINARY"]]
   [:firstRevisionId
    {:optional true,
     :doc
       "Optional. The minimum (inclusive) revision allowed for validating messages.\nIf empty or not present, allow any revision to be validated against\nlast_revision or any revision created before.\n\n`string first_revision_id = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:lastRevisionId
    {:optional true,
     :doc
       "Optional. The maximum (inclusive) revision allowed for validating messages.\nIf empty or not present, allow any revision to be validated against\nfirst_revision or any revision created after.\n\n`string last_revision_id = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:schema
    {:doc
       "Required. The name of the schema that messages published should be\nvalidated against. Format is `projects/{project}/schemas/{schema}`. The\nvalue of this field will be `_deleted-schema_` if the schema has been\ndeleted.\n\n`string schema = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.SchemaSettings"
                          {:gcp.pubsub.v1/SchemaSettings schema})