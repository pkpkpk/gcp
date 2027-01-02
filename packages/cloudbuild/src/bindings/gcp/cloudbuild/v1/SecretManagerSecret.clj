;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.SecretManagerSecret
  {:doc
     "Pairs a secret environment variable with a SecretVersion in Secret Manager.\n\nProtobuf type `google.devtools.cloudbuild.v1.SecretManagerSecret`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.SecretManagerSecret"
   :gcp.dev/certification
     {:base-seed 1798854185436
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854185436 :standard 1798854185437 :stress 1798854185438}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:05.439597928Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 SecretManagerSecret
            SecretManagerSecret$Builder]))

(declare from-edn to-edn)

(defn ^SecretManagerSecret from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/SecretManagerSecret arg :from-edn)
  (let [builder (SecretManagerSecret/newBuilder)]
    (when (some? (get arg :env)) (.setEnv builder (get arg :env)))
    (when (some? (get arg :versionName))
      (.setVersionName builder (get arg :versionName)))
    (.build builder)))

(defn to-edn
  [^SecretManagerSecret arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getEnv arg)
                         (not= ""))
                  (assoc :env (.getEnv arg))
                (some->> (.getVersionName arg)
                         (not= ""))
                  (assoc :versionName (.getVersionName arg)))]
      (global/strict! :gcp.cloudbuild.v1/SecretManagerSecret res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Pairs a secret environment variable with a SecretVersion in Secret Manager.\n\nProtobuf type `google.devtools.cloudbuild.v1.SecretManagerSecret`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/SecretManagerSecret}
   [:env
    {:optional true,
     :doc
       "Environment variable name to associate with the secret.\nSecret environment variables must be unique across all of a build's\nsecrets, and must be used by at least one build step.\n\n`string env = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:versionName
    {:optional true,
     :doc
       "Resource name of the SecretVersion. In format:\nprojects/*/secrets/*/versions/*\n\n`string version_name = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.SecretManagerSecret"
                          {:gcp.cloudbuild.v1/SecretManagerSecret schema})