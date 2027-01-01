;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.CompiledProtoSchema
  {:doc
     "<pre>\nConfiguration specific to compiled Protocol Buffer schemas.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.CompiledProtoSchema}"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.pubsub.v1.CompiledProtoSchema"
   :gcp.dev/certification
     {:base-seed 1798637202548
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637202548 :standard 1798637202549 :stress 1798637202550}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:42.564709559Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf ByteString]
           [com.google.pubsub.v1 CompiledProtoSchema
            CompiledProtoSchema$Builder]))

(declare from-edn to-edn)

(defn ^CompiledProtoSchema from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/CompiledProtoSchema arg :from-edn)
  (let [builder (CompiledProtoSchema/newBuilder)]
    (when (some? (get arg :compiledBytes))
      (.setCompiledBytes builder
                         (protobuf/ByteString-from-edn (get arg
                                                            :compiledBytes))))
    (when (some? (get arg :rootMessage))
      (.setRootMessage builder (get arg :rootMessage)))
    (.build builder)))

(defn to-edn
  [^CompiledProtoSchema arg]
  (when arg
    (let [res (cond-> {:compiledBytes (protobuf/ByteString-to-edn
                                        (.getCompiledBytes arg)),
                       :rootMessage (.getRootMessage arg)})]
      (global/strict! :gcp.pubsub.v1/CompiledProtoSchema res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nConfiguration specific to compiled Protocol Buffer schemas.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.CompiledProtoSchema}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/CompiledProtoSchema}
   [:compiledBytes
    {:getter-doc
       "<pre>\nRequired. The compiled FileDescriptorSet binary.\n</pre>\n\n<code>bytes compiled_bytes = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The compiledBytes.",
     :setter-doc
       "<pre>\nRequired. The compiled FileDescriptorSet binary.\n</pre>\n\n<code>bytes compiled_bytes = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The compiledBytes to set.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ByteString]
   [:rootMessage
    {:getter-doc
       "<pre>\nRequired. The name of the root message type in the schema.\n</pre>\n\n<code>string root_message = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The rootMessage.",
     :setter-doc
       "<pre>\nRequired. The name of the root message type in the schema.\n</pre>\n\n<code>string root_message = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The rootMessage to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.CompiledProtoSchema"
                          {:gcp.pubsub.v1/CompiledProtoSchema schema})