;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.Hash
  {:doc
     "<pre>\nA hash of file content.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.Hash}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.Hash"
   :gcp.dev/certification
     {:base-seed 1798637250200
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637250200 :standard 1798637250201 :stress 1798637250202}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:30.217261667Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 Hash Hash$Builder
            Hash$HashType]
           [com.google.protobuf ByteString]))

(declare from-edn to-edn HashType-from-edn HashType-to-edn)

(def HashType-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe algorithm used to compute the hash.\n</pre>\n\nProtobuf enum {@code google.devtools.artifactregistry.v1.Hash.HashType}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/Hash.HashType} "HASH_TYPE_UNSPECIFIED"
   "SHA256" "MD5" "DIRSUM_SHA256"])

(defn ^Hash from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/Hash arg :from-edn)
  (let [builder (Hash/newBuilder)]
    (when (some? (get arg :type))
      (.setType builder (Hash$HashType/valueOf (get arg :type))))
    (when (some? (get arg :value))
      (.setValue builder (protobuf/ByteString-from-edn (get arg :value))))
    (.build builder)))

(defn to-edn
  [^Hash arg]
  (when arg
    (let [res (cond-> {}
                (.getType arg) (assoc :type (.name (.getType arg)))
                (.getValue arg)
                  (assoc :value (protobuf/ByteString-to-edn (.getValue arg))))]
      (global/strict! :gcp.artifact-registry.v1/Hash res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA hash of file content.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.Hash}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/Hash}
   [:type
    {:optional true,
     :getter-doc
       "<pre>\nThe algorithm used to compute the hash value.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Hash.HashType type = 1;</code>\n\n@return The type.",
     :setter-doc
       "<pre>\nThe algorithm used to compute the hash value.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.Hash.HashType type = 1;</code>\n\n@param value The type to set.\n@return This builder for chaining."}
    [:enum {:closed true} "HASH_TYPE_UNSPECIFIED" "SHA256" "MD5"
     "DIRSUM_SHA256"]]
   [:value
    {:optional true,
     :getter-doc
       "<pre>\nThe hash value.\n</pre>\n\n<code>bytes value = 2;</code>\n\n@return The value.",
     :setter-doc
       "<pre>\nThe hash value.\n</pre>\n\n<code>bytes value = 2;</code>\n\n@param value The value to set.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ByteString]])

(global/include-registry! "gcp.artifact-registry.v1.Hash"
                          {:gcp.artifact-registry.v1/Hash schema,
                           :gcp.artifact-registry.v1/Hash.HashType
                             HashType-schema})