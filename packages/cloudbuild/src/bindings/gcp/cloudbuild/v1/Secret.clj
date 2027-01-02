;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.Secret
  {:doc
     "Pairs a set of secret environment variables containing encrypted\nvalues with the Cloud KMS key to use to decrypt the value.\nNote: Use `kmsKeyName` with  `available_secrets` instead of using\n`kmsKeyName` with `secret`. For instructions see:\nhttps://cloud.google.com/cloud-build/docs/securing-builds/use-encrypted-credentials.\n\nProtobuf type `google.devtools.cloudbuild.v1.Secret`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.Secret"
   :gcp.dev/certification
     {:base-seed 1798854185326
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854185326 :standard 1798854185327 :stress 1798854185328}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:05.347963678Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 Secret Secret$Builder]
           [com.google.protobuf ByteString]))

(declare from-edn to-edn)

(defn ^Secret from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/Secret arg :from-edn)
  (let [builder (Secret/newBuilder)]
    (when (some? (get arg :kmsKeyName))
      (.setKmsKeyName builder (get arg :kmsKeyName)))
    (when (seq (get arg :secretEnv))
      (.putAllSecretEnv builder
                        (global/stringify-keys (get arg :secretEnv)
                                               protobuf/ByteString-from-edn)))
    (.build builder)))

(defn to-edn
  [^Secret arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getKmsKeyName arg)
                         (not= ""))
                  (assoc :kmsKeyName (.getKmsKeyName arg))
                (seq (.getSecretEnvMap arg)) (assoc :secretEnv
                                               (global/keywordize-keys
                                                 (.getSecretEnvMap arg)
                                                 protobuf/ByteString-to-edn)))]
      (global/strict! :gcp.cloudbuild.v1/Secret res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Pairs a set of secret environment variables containing encrypted\nvalues with the Cloud KMS key to use to decrypt the value.\nNote: Use `kmsKeyName` with  `available_secrets` instead of using\n`kmsKeyName` with `secret`. For instructions see:\nhttps://cloud.google.com/cloud-build/docs/securing-builds/use-encrypted-credentials.\n\nProtobuf type `google.devtools.cloudbuild.v1.Secret`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/Secret}
   [:kmsKeyName
    {:optional true,
     :doc
       "Cloud KMS key name to use to decrypt these envs.\n\n`string kms_key_name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:secretEnv
    {:optional true,
     :doc
       "Map of environment variable name to its encrypted value.\n\nSecret environment variables must be unique across all of a build's\nsecrets, and must be used by at least one build step. Values can be at most\n64 KB in size. There can be at most 100 secret values across all of a\nbuild's secrets.\n\n`map<string, bytes> secret_env = 3;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.foreign.com.google.protobuf/ByteString]]])

(global/include-registry! "gcp.cloudbuild.v1.Secret"
                          {:gcp.cloudbuild.v1/Secret schema})