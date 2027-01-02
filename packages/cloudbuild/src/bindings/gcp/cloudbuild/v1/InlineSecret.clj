;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.InlineSecret
  {:doc
     "Pairs a set of secret environment variables mapped to encrypted\nvalues with the Cloud KMS key to use to decrypt the value.\n\nProtobuf type `google.devtools.cloudbuild.v1.InlineSecret`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.InlineSecret"
   :gcp.dev/certification
     {:base-seed 1798854185384
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854185384 :standard 1798854185385 :stress 1798854185386}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:05.406218059Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 InlineSecret InlineSecret$Builder]
           [com.google.protobuf ByteString]))

(declare from-edn to-edn)

(defn ^InlineSecret from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/InlineSecret arg :from-edn)
  (let [builder (InlineSecret/newBuilder)]
    (when (seq (get arg :envMap))
      (.putAllEnvMap builder
                     (global/stringify-keys (get arg :envMap)
                                            protobuf/ByteString-from-edn)))
    (when (some? (get arg :kmsKeyName))
      (.setKmsKeyName builder (get arg :kmsKeyName)))
    (.build builder)))

(defn to-edn
  [^InlineSecret arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getEnvMapMap arg)) (assoc :envMap
                                            (global/keywordize-keys
                                              (.getEnvMapMap arg)
                                              protobuf/ByteString-to-edn))
                (some->> (.getKmsKeyName arg)
                         (not= ""))
                  (assoc :kmsKeyName (.getKmsKeyName arg)))]
      (global/strict! :gcp.cloudbuild.v1/InlineSecret res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Pairs a set of secret environment variables mapped to encrypted\nvalues with the Cloud KMS key to use to decrypt the value.\n\nProtobuf type `google.devtools.cloudbuild.v1.InlineSecret`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/InlineSecret}
   [:envMap
    {:optional true,
     :doc
       "Map of environment variable name to its encrypted value.\n\nSecret environment variables must be unique across all of a build's\nsecrets, and must be used by at least one build step. Values can be at most\n64 KB in size. There can be at most 100 secret values across all of a\nbuild's secrets.\n\n`map<string, bytes> env_map = 2;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.foreign.com.google.protobuf/ByteString]]
   [:kmsKeyName
    {:optional true,
     :doc
       "Resource name of Cloud KMS crypto key to decrypt the encrypted value.\nIn format: projects/*/locations/*/keyRings/*/cryptoKeys/*\n\n`string kms_key_name = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.InlineSecret"
                          {:gcp.cloudbuild.v1/InlineSecret schema})