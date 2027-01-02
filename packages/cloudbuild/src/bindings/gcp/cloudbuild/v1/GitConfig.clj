;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.GitConfig
  {:doc
     "GitConfig is a configuration for git operations.\n\nProtobuf type `google.devtools.cloudbuild.v1.GitConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.GitConfig"
   :gcp.dev/certification
     {:base-seed 1798854184468
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854184468 :standard 1798854184469 :stress 1798854184470}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:04.473758425Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 GitConfig GitConfig$Builder
            GitConfig$HttpConfig GitConfig$HttpConfig$Builder]))

(declare from-edn to-edn HttpConfig-from-edn HttpConfig-to-edn)

(defn ^GitConfig$HttpConfig HttpConfig-from-edn
  [arg]
  (let [builder (GitConfig$HttpConfig/newBuilder)]
    (when (some? (get arg :proxySecretVersionName))
      (.setProxySecretVersionName builder (get arg :proxySecretVersionName)))
    (.build builder)))

(defn HttpConfig-to-edn
  [^GitConfig$HttpConfig arg]
  (when arg
    (cond-> {}
      (some->> (.getProxySecretVersionName arg)
               (not= ""))
        (assoc :proxySecretVersionName (.getProxySecretVersionName arg)))))

(def HttpConfig-schema
  [:map
   {:closed true,
    :doc
      "HttpConfig is a configuration for HTTP related git operations.\n\nProtobuf type `google.devtools.cloudbuild.v1.GitConfig.HttpConfig`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/GitConfig.HttpConfig}
   [:proxySecretVersionName
    {:optional true,
     :doc
       "SecretVersion resource of the HTTP proxy URL. The Service Account used in\nthe build (either the default Service Account or\nuser-specified Service Account) should have\n`secretmanager.versions.access` permissions on this secret. The proxy URL\nshould be in format `[protocol://][user[:password]&#64;]proxyhost[:port]`.\n\n`string proxy_secret_version_name = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(defn ^GitConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/GitConfig arg :from-edn)
  (let [builder (GitConfig/newBuilder)]
    (when (some? (get arg :http))
      (.setHttp builder (HttpConfig-from-edn (get arg :http))))
    (.build builder)))

(defn to-edn
  [^GitConfig arg]
  (when arg
    (let [res (cond-> {}
                (.hasHttp arg) (assoc :http
                                 (HttpConfig-to-edn (.getHttp arg))))]
      (global/strict! :gcp.cloudbuild.v1/GitConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "GitConfig is a configuration for git operations.\n\nProtobuf type `google.devtools.cloudbuild.v1.GitConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/GitConfig}
   [:http
    {:optional true,
     :doc
       "Configuration for HTTP related git operations.\n\n`.google.devtools.cloudbuild.v1.GitConfig.HttpConfig http = 1;`"}
    [:ref :gcp.cloudbuild.v1/GitConfig.HttpConfig]]])

(global/include-registry! "gcp.cloudbuild.v1.GitConfig"
                          {:gcp.cloudbuild.v1/GitConfig schema,
                           :gcp.cloudbuild.v1/GitConfig.HttpConfig
                             HttpConfig-schema})