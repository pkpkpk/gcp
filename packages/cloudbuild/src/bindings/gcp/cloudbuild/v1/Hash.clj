;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.Hash
  {:doc
     "Container message for hash values.\n\nProtobuf type `google.devtools.cloudbuild.v1.Hash`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.Hash"
   :gcp.dev/certification
     {:base-seed 1798854184666
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854184666 :standard 1798854184667 :stress 1798854184668}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:04.686090377Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 Hash Hash$Builder Hash$HashType]
           [com.google.protobuf ByteString]))

(declare from-edn to-edn HashType-from-edn HashType-to-edn)

(def HashType-schema
  [:enum
   {:closed true,
    :doc
      "Specifies the hash algorithm, if any.\n\nProtobuf enum `google.devtools.cloudbuild.v1.Hash.HashType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/Hash.HashType} "NONE" "SHA256" "MD5"
   "GO_MODULE_H1" "SHA512" "DIRSUM_SHA256"])

(defn ^Hash from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/Hash arg :from-edn)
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
      (global/strict! :gcp.cloudbuild.v1/Hash res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Container message for hash values.\n\nProtobuf type `google.devtools.cloudbuild.v1.Hash`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/Hash}
   [:type
    {:optional true,
     :doc
       "The type of hash that was performed.\n\n`.google.devtools.cloudbuild.v1.Hash.HashType type = 1;`"}
    [:enum {:closed true} "NONE" "SHA256" "MD5" "GO_MODULE_H1" "SHA512"
     "DIRSUM_SHA256"]]
   [:value {:optional true, :doc "The hash value.\n\n`bytes value = 2;`"}
    :gcp.foreign.com.google.protobuf/ByteString]])

(global/include-registry! "gcp.cloudbuild.v1.Hash"
                          {:gcp.cloudbuild.v1/Hash schema,
                           :gcp.cloudbuild.v1/Hash.HashType HashType-schema})