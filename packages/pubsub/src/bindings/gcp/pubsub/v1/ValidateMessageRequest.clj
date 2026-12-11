;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ValidateMessageRequest
  {:doc
     "<pre>\nRequest for the `ValidateMessage` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ValidateMessageRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ValidateMessageRequest"
   :gcp.dev/certification
     {:base-seed 1797003951662
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003951662 :standard 1797003951663 :stress 1797003951664}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:52.789381432Z"}}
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
  {:post [(global/strict! :gcp.pubsub.v1/ValidateMessageRequest % :to-edn)]}
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.getEncoding arg) (assoc :encoding (.name (.getEncoding arg)))
                (.getMessage arg) (assoc :message
                                    (protobuf/ByteString-to-edn (.getMessage
                                                                  arg))))
          res (case (.name (.getSchemaSpecCase arg))
                "NAME" (assoc res :name (.getName arg))
                "SCHEMA" (assoc res :schema (Schema/to-edn (.getSchema arg)))
                res)]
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