(ns gcp.cloudbuild.RepositoryManagerSettings
  {:fqcn "com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerSettings"}
  (:require
   [gcp.cloudbuild.settings :as settings]
   [gcp.global :as g])
  (:import
   (com.google.cloud.devtools.cloudbuild.v2 RepositoryManagerSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.cloudbuild/RepositoryManagerSettings}
   (g/instance-schema com.google.cloud.devtools.cloudbuild.v2.RepositoryManagerSettings)
   :gcp.cloudbuild/Settings])

(defn ^RepositoryManagerSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (settings/build-settings RepositoryManagerSettings #(RepositoryManagerSettings/newBuilder) arg)))

(g/include-registry! "gcp.cloudbuild.RepositoryManagerSettings"
                     {:gcp.cloudbuild/RepositoryManagerSettings schema})
