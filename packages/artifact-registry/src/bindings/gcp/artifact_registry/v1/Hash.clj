;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.Hash
  {:doc
     "A hash of file content.\n\nProtobuf type `google.devtools.artifactregistry.v1.Hash`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.Hash"
   :gcp.dev/certification
     {:base-seed 1798842798496
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842798496 :standard 1798842798497 :stress 1798842798498}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:18.514910430Z"}}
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
      "The algorithm used to compute the hash.\n\nProtobuf enum `google.devtools.artifactregistry.v1.Hash.HashType`",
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
      "A hash of file content.\n\nProtobuf type `google.devtools.artifactregistry.v1.Hash`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/Hash}
   [:type
    {:optional true,
     :doc
       "The algorithm used to compute the hash value.\n\n`.google.devtools.artifactregistry.v1.Hash.HashType type = 1;`"}
    [:enum {:closed true} "HASH_TYPE_UNSPECIFIED" "SHA256" "MD5"
     "DIRSUM_SHA256"]]
   [:value {:optional true, :doc "The hash value.\n\n`bytes value = 2;`"}
    :gcp.foreign.com.google.protobuf/ByteString]])

(global/include-registry! "gcp.artifact-registry.v1.Hash"
                          {:gcp.artifact-registry.v1/Hash schema,
                           :gcp.artifact-registry.v1/Hash.HashType
                             HashType-schema})