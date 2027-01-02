;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.SecretKeySelector
  {:doc
     "SecretEnvVarSource represents a source for the value of an EnvVar.\n\nProtobuf type `google.cloud.run.v2.SecretKeySelector`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.SecretKeySelector"
   :gcp.dev/certification
     {:base-seed 1798842880865
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842880865 :standard 1798842880866 :stress 1798842880867}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:40.868768990Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 SecretKeySelector
            SecretKeySelector$Builder]))

(declare from-edn to-edn)

(defn ^SecretKeySelector from-edn
  [arg]
  (global/strict! :gcp.run.v2/SecretKeySelector arg :from-edn)
  (let [builder (SecretKeySelector/newBuilder)]
    (when (some? (get arg :secret)) (.setSecret builder (get arg :secret)))
    (when (some? (get arg :version)) (.setVersion builder (get arg :version)))
    (.build builder)))

(defn to-edn
  [^SecretKeySelector arg]
  (when arg
    (let [res (cond-> {:secret (.getSecret arg)}
                (some->> (.getVersion arg)
                         (not= ""))
                  (assoc :version (.getVersion arg)))]
      (global/strict! :gcp.run.v2/SecretKeySelector res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "SecretEnvVarSource represents a source for the value of an EnvVar.\n\nProtobuf type `google.cloud.run.v2.SecretKeySelector`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/SecretKeySelector}
   [:secret
    {:doc
       "Required. The name of the secret in Cloud Secret Manager.\nFormat: {secret_name} if the secret is in the same project.\nprojects/{project}/secrets/{secret_name} if the secret is\nin a different project.\n\n`string secret = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:version
    {:optional true,
     :doc
       "The Cloud Secret Manager secret version.\nCan be 'latest' for the latest version, an integer for a specific version,\nor a version alias.\n\n`string version = 2 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.SecretKeySelector"
                          {:gcp.run.v2/SecretKeySelector schema})