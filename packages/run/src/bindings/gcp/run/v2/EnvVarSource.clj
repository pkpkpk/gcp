;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.EnvVarSource
  {:doc
     "<pre>\nEnvVarSource represents a source for the value of an EnvVar.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.EnvVarSource}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.EnvVarSource"
   :gcp.dev/certification
     {:base-seed 1798637206468
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637206468 :standard 1798637206469 :stress 1798637206470}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:46.471396473Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.hasSecretKeyRef arg) (assoc :secretKeyRef
                                         (SecretKeySelector/to-edn
                                           (.getSecretKeyRef arg))))]
      (global/strict! :gcp.run.v2/EnvVarSource res :to-edn)
      res)))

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