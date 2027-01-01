;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ValidateMessageRequest
  {:doc
     "<pre>\nRequest for the `ValidateMessage` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ValidateMessageRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ValidateMessageRequest"
   :gcp.dev/certification
     {:base-seed 1798637203760
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637203760 :standard 1798637203761 :stress 1798637203762}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:43.819173392Z"}}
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
    :doc nil,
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
      "<pre>\nRequest for the `ValidateMessage` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ValidateMessageRequest}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.pubsub.v1/ValidateMessageRequest}
   [:map {:closed true}
    [:encoding
     {:optional true,
      :getter-doc
        "<pre>\nThe encoding expected for messages\n</pre>\n\n<code>.google.pubsub.v1.Encoding encoding = 5;</code>\n\n@return The encoding.",
      :setter-doc
        "<pre>\nThe encoding expected for messages\n</pre>\n\n<code>.google.pubsub.v1.Encoding encoding = 5;</code>\n\n@param value The encoding to set.\n@return This builder for chaining."}
     [:enum {:closed true} "ENCODING_UNSPECIFIED" "JSON" "BINARY"]]
    [:message
     {:optional true,
      :getter-doc
        "<pre>\nMessage to validate against the provided `schema_spec`.\n</pre>\n\n<code>bytes message = 4;</code>\n\n@return The message.",
      :setter-doc
        "<pre>\nMessage to validate against the provided `schema_spec`.\n</pre>\n\n<code>bytes message = 4;</code>\n\n@param value The message to set.\n@return This builder for chaining."}
     :gcp.foreign.com.google.protobuf/ByteString]
    [:name
     {:optional true,
      :getter-doc
        "<pre>\nName of the schema against which to validate.\n\nFormat is `projects/{project}/schemas/{schema}`.\n</pre>\n\n<code>string name = 2 [(.google.api.resource_reference) = { ... }</code>\n\n@return The name.",
      :setter-doc
        "<pre>\nName of the schema against which to validate.\n\nFormat is `projects/{project}/schemas/{schema}`.\n</pre>\n\n<code>string name = 2 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The name to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:parent
     {:getter-doc
        "<pre>\nRequired. The name of the project in which to validate schemas.\nFormat is `projects/{project-id}`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
      :setter-doc
        "<pre>\nRequired. The name of the project in which to validate schemas.\nFormat is `projects/{project-id}`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:schema
     {:optional true,
      :getter-doc
        "<pre>\nAd-hoc schema against which to validate\n</pre>\n\n<code>.google.pubsub.v1.Schema schema = 3;</code>\n\n@return The schema.",
      :setter-doc
        "<pre>\nAd-hoc schema against which to validate\n</pre>\n\n<code>.google.pubsub.v1.Schema schema = 3;</code>"}
     :gcp.pubsub.v1/Schema]]
   [:fn
    {:error/message "Only one of these keys may be present: #{:schema :name}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:schema :name})) 1)))]])

(global/include-registry! "gcp.pubsub.v1.ValidateMessageRequest"
                          {:gcp.pubsub.v1/ValidateMessageRequest schema,
                           :gcp.pubsub.v1/ValidateMessageRequest.SchemaSpecCase
                             SchemaSpecCase-schema})