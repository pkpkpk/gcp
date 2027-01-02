;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.ServiceDirectoryConfig
  {:doc
     "ServiceDirectoryConfig represents Service Directory configuration for a\nconnection.\n\nProtobuf type `google.devtools.cloudbuild.v2.ServiceDirectoryConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.ServiceDirectoryConfig"
   :gcp.dev/certification
     {:base-seed 1798854182909
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854182909 :standard 1798854182910 :stress 1798854182911}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:02.912316918Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 ServiceDirectoryConfig
            ServiceDirectoryConfig$Builder]))

(declare from-edn to-edn)

(defn ^ServiceDirectoryConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/ServiceDirectoryConfig arg :from-edn)
  (let [builder (ServiceDirectoryConfig/newBuilder)]
    (when (some? (get arg :service)) (.setService builder (get arg :service)))
    (.build builder)))

(defn to-edn
  [^ServiceDirectoryConfig arg]
  (when arg
    (let [res (cond-> {:service (.getService arg)})]
      (global/strict! :gcp.cloudbuild.v2/ServiceDirectoryConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "ServiceDirectoryConfig represents Service Directory configuration for a\nconnection.\n\nProtobuf type `google.devtools.cloudbuild.v2.ServiceDirectoryConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/ServiceDirectoryConfig}
   [:service
    {:doc
       "Required. The Service Directory service name.\nFormat:\nprojects/{project}/locations/{location}/namespaces/{namespace}/services/{service}.\n\n`string service = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.ServiceDirectoryConfig"
                          {:gcp.cloudbuild.v2/ServiceDirectoryConfig schema})