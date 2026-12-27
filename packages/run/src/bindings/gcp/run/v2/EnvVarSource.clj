;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.EnvVarSource
  {:doc
     "<pre>\nEnvVarSource represents a source for the value of an EnvVar.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.EnvVarSource}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.EnvVarSource"
   :gcp.dev/certification
     {:base-seed 1798408267840
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408267840 :standard 1798408267841 :stress 1798408267842}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:51:10.341981423Z"}}
  (:require [gcp.global :as global]
            [gcp.run.v2.SecretKeySelector :as SecretKeySelector])
  (:import [com.google.cloud.run.v2 EnvVarSource EnvVarSource$Builder]))

(declare from-edn to-edn)

(defn ^EnvVarSource from-edn
  [arg]
  (global/strict! :gcp.run.v2/EnvVarSource arg :from-edn)
  (let [builder (EnvVarSource/newBuilder)]
    (when (some? (get arg :secretKeyRef))
      (.setSecretKeyRef builder
                        (SecretKeySelector/from-edn (get arg :secretKeyRef))))
    (.build builder)))

(defn to-edn
  [^EnvVarSource arg]
  {:post [(global/strict! :gcp.run.v2/EnvVarSource % :to-edn)]}
  (when arg
    (cond-> {}
      (.hasSecretKeyRef arg) (assoc :secretKeyRef
                               (SecretKeySelector/to-edn (.getSecretKeyRef
                                                           arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nEnvVarSource represents a source for the value of an EnvVar.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.EnvVarSource}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/EnvVarSource}
   [:secretKeyRef
    {:optional true,
     :getter-doc
       "<pre>\nSelects a secret and a specific version from Cloud Secret Manager.\n</pre>\n\n<code>.google.cloud.run.v2.SecretKeySelector secret_key_ref = 1;</code>\n\n@return The secretKeyRef.",
     :setter-doc
       "<pre>\nSelects a secret and a specific version from Cloud Secret Manager.\n</pre>\n\n<code>.google.cloud.run.v2.SecretKeySelector secret_key_ref = 1;</code>"}
    :gcp.run.v2/SecretKeySelector]])

(global/include-registry! "gcp.run.v2.EnvVarSource"
                          {:gcp.run.v2/EnvVarSource schema})