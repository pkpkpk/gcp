;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.Schema
  {:doc "A schema resource.\n\nProtobuf type `google.pubsub.v1.Schema`"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.pubsub.v1.Schema"
   :gcp.dev/certification
     {:base-seed 1798842877946
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842877946 :standard 1798842877947 :stress 1798842877948}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:37.978824544Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.pubsub.v1.CompiledProtoSchema :as CompiledProtoSchema])
  (:import [com.google.protobuf Timestamp]
           [com.google.pubsub.v1 Schema Schema$Builder Schema$ConfigurationCase
            Schema$Type]))

(declare from-edn
         to-edn
         Type-from-edn
         Type-to-edn
         ConfigurationCase-from-edn
         ConfigurationCase-to-edn)

(def Type-schema
  [:enum
   {:closed true,
    :doc
      "Possible schema definition types.\n\nProtobuf enum `google.pubsub.v1.Schema.Type`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.pubsub.v1/Schema.Type} "TYPE_UNSPECIFIED" "PROTOCOL_BUFFER"
   "AVRO"])

(def ConfigurationCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.pubsub.v1/Schema.ConfigurationCase} "COMPILED_PROTO_SCHEMA"
   "CONFIGURATION_NOT_SET"])

(defn ^Schema from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/Schema arg :from-edn)
  (let [builder (Schema/newBuilder)]
    (when (some? (get arg :definition))
      (.setDefinition builder (get arg :definition)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :revisionCreateTime))
      (.setRevisionCreateTime builder
                              (protobuf/Timestamp-from-edn
                                (get arg :revisionCreateTime))))
    (when (some? (get arg :revisionId))
      (.setRevisionId builder (get arg :revisionId)))
    (when (some? (get arg :type))
      (.setType builder (Schema$Type/valueOf (get arg :type))))
    (cond (contains? arg :compiledProtoSchema)
            (.setCompiledProtoSchema builder
                                     (CompiledProtoSchema/from-edn
                                       (get arg :compiledProtoSchema))))
    (.build builder)))

(defn to-edn
  [^Schema arg]
  (when arg
    (let [res (let [res (cond-> {:name (.getName arg)}
                          (some->> (.getDefinition arg)
                                   (not= ""))
                            (assoc :definition (.getDefinition arg))
                          (.hasRevisionCreateTime arg)
                            (assoc :revisionCreateTime
                              (protobuf/Timestamp-to-edn (.getRevisionCreateTime
                                                           arg)))
                          (some->> (.getRevisionId arg)
                                   (not= ""))
                            (assoc :revisionId (.getRevisionId arg))
                          (.getType arg) (assoc :type (.name (.getType arg))))
                    res (case (.name (.getConfigurationCase arg))
                          "COMPILED_PROTO_SCHEMA"
                            (assoc res
                              :compiledProtoSchema (CompiledProtoSchema/to-edn
                                                     (.getCompiledProtoSchema
                                                       arg)))
                          res)]
                res)]
      (global/strict! :gcp.pubsub.v1/Schema res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc "A schema resource.\n\nProtobuf type `google.pubsub.v1.Schema`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.pubsub.v1/Schema}
   [:map {:closed true}
    [:compiledProtoSchema
     {:optional true,
      :doc
        "Optional. Configuration for a schema provided as a pre-compiled Protocol\nBuffer FileDescriptorSet. The `type` field above must be set to\nPROTOCOL_BUFFER.\n\n`.google.pubsub.v1.CompiledProtoSchema compiled_proto_schema = 8 [(.google.api.field_behavior) = OPTIONAL];`"}
     :gcp.pubsub.v1/CompiledProtoSchema]
    [:definition
     {:optional true,
      :doc
        "The definition of the schema. This should contain a string representing\nthe full definition of the schema that is a valid schema definition of\nthe type specified in `type`.\n\n`string definition = 3;`"}
     [:string {:min 1, :gen/max 1}]]
    [:name
     {:doc
        "Required. Name of the schema.\nFormat is `projects/{project}/schemas/{schema}`.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED];`"}
     [:string {:min 1, :gen/max 1}]]
    [:revisionCreateTime
     {:optional true,
      :read-only true,
      :doc
        "Output only. The timestamp that the revision was created.\n\n`.google.protobuf.Timestamp revision_create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:revisionId
     {:optional true,
      :read-only true,
      :doc
        "Output only. Immutable. The revision ID of the schema.\n\n`string revision_id = 4 [(.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = OUTPUT_ONLY];`"}
     [:string {:min 1, :gen/max 1}]]
    [:type
     {:optional true,
      :doc
        "The type of the schema definition.\n\n`.google.pubsub.v1.Schema.Type type = 2;`"}
     [:enum {:closed true} "TYPE_UNSPECIFIED" "PROTOCOL_BUFFER" "AVRO"]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:compiledProtoSchema}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:compiledProtoSchema})) 1)))]])

(global/include-registry! "gcp.pubsub.v1.Schema"
                          {:gcp.pubsub.v1/Schema schema,
                           :gcp.pubsub.v1/Schema.ConfigurationCase
                             ConfigurationCase-schema,
                           :gcp.pubsub.v1/Schema.Type Type-schema})