(ns gcp.cloudbuild.CloudBuildSettings
  {:fqcn "com.google.cloud.devtools.cloudbuild.v1.CloudBuildSettings"}
  (:require
   [gcp.cloudbuild.settings :as settings]
   [gcp.global :as g])
  (:import
   (com.google.cloud.devtools.cloudbuild.v1 CloudBuildSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.cloudbuild/CloudBuildSettings}
   (g/instance-schema com.google.cloud.devtools.cloudbuild.v1.CloudBuildSettings)
   :gcp.cloudbuild/Settings])

(defn ^CloudBuildSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (settings/build-settings CloudBuildSettings #(CloudBuildSettings/newBuilder) arg)))

(g/include-registry! "gcp.cloudbuild.CloudBuildSettings"
                     {:gcp.cloudbuild/CloudBuildSettings schema})
