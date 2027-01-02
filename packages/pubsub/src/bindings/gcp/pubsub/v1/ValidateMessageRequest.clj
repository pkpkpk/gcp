;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ValidateMessageRequest
  {:doc
     "Request for the `ValidateMessage` method.\n\nProtobuf type `google.pubsub.v1.ValidateMessageRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ValidateMessageRequest"
   :gcp.dev/certification
     {:base-seed 1798842879259
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842879259 :standard 1798842879260 :stress 1798842879261}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:39.323372149Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.pubsub.v1.Schema :as Schema])
  (:import [com.google.protobuf ByteString]
           [com.google.pubsub.v1 Encoding ValidateMessageRequest
            ValidateMessageRequest$Builder
            ValidateMessageRequest$SchemaSpecCase]))

(declare from-edn to-edn SchemaSpecCase-from-edn SchemaSpecCase-to-edn)

(def SchemaSpecCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.pubsub.v1/ValidateMessageRequest.SchemaSpecCase} "NAME"
   "SCHEMA" "SCHEMASPEC_NOT_SET"])

(defn ^ValidateMessageRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ValidateMessageRequest arg :from-edn)
  (let [builder (ValidateMessageRequest/newBuilder)]
    (when (some? (get arg :encoding))
      (.setEncoding builder (Encoding/valueOf (get arg :encoding))))
    (when (some? (get arg :message))
      (.setMessage builder (protobuf/ByteString-from-edn (get arg :message))))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (cond (contains? arg :name) (.setName builder (get arg :name))
          (contains? arg :schema)
            (.setSchema builder (Schema/from-edn (get arg :schema))))
    (.build builder)))

(defn to-edn
  [^ValidateMessageRequest arg]
  (when arg
    (let [res (let [res (cond-> {:parent (.getParent arg)}
                          (.getEncoding arg) (assoc :encoding
                                               (.name (.getEncoding arg)))
                          (.getMessage arg) (assoc :message
                                              (protobuf/ByteString-to-edn
                                                (.getMessage arg))))
                    res (case (.name (.getSchemaSpecCase arg))
                          "NAME" (assoc res :name (.getName arg))
                          "SCHEMA" (assoc res
                                     :schema (Schema/to-edn (.getSchema arg)))
                          res)]
                res)]
      (global/strict! :gcp.pubsub.v1/ValidateMessageRequest res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "Request for the `ValidateMessage` method.\n\nProtobuf type `google.pubsub.v1.ValidateMessageRequest`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.pubsub.v1/ValidateMessageRequest}
   [:map {:closed true}
    [:encoding
     {:optional true,
      :doc
        "The encoding expected for messages\n\n`.google.pubsub.v1.Encoding encoding = 5;`"}
     [:enum {:closed true} "ENCODING_UNSPECIFIED" "JSON" "BINARY"]]
    [:message
     {:optional true,
      :doc
        "Message to validate against the provided `schema_spec`.\n\n`bytes message = 4;`"}
     :gcp.foreign.com.google.protobuf/ByteString]
    [:name
     {:optional true,
      :doc
        "Name of the schema against which to validate.\n\nFormat is `projects/{project}/schemas/{schema}`.\n\n`string name = 2 [(.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:parent
     {:doc
        "Required. The name of the project in which to validate schemas.\nFormat is `projects/{project-id}`.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:schema
     {:optional true,
      :doc
        "Ad-hoc schema against which to validate\n\n`.google.pubsub.v1.Schema schema = 3;`"}
     :gcp.pubsub.v1/Schema]]
   [:fn
    {:error/message "Only one of these keys may be present: #{:schema :name}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:schema :name})) 1)))]])

(global/include-registry! "gcp.pubsub.v1.ValidateMessageRequest"
                          {:gcp.pubsub.v1/ValidateMessageRequest schema,
                           :gcp.pubsub.v1/ValidateMessageRequest.SchemaSpecCase
                             SchemaSpecCase-schema})