(ns gcp.artifact-registry.ArtifactRegistrySettings
  {:fqcn "com.google.devtools.artifactregistry.v1.ArtifactRegistrySettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.core FixedCredentialsProvider)
   (com.google.api.gax.rpc FixedHeaderProvider)
   (com.google.auth Credentials)
   (com.google.devtools.artifactregistry.v1 ArtifactRegistrySettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.artifact-registry/ArtifactRegistrySettings}
   (g/instance-schema com.google.devtools.artifactregistry.v1.ArtifactRegistrySettings)
   [:maybe
    [:map {:closed true}
     [:endpoint {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:headers {:optional true} [:map-of :string :string]]
     [:credentials {:optional true} (g/instance-schema com.google.auth.Credentials)]]]])

(defn ^ArtifactRegistrySettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.artifact-registry/ArtifactRegistrySettings arg)
   (if (instance? ArtifactRegistrySettings arg)
     arg
     (let [{:keys [endpoint quotaProjectId headers credentials]} arg
           builder (ArtifactRegistrySettings/newBuilder)]
       (when endpoint
         (.setEndpoint builder endpoint))
       (when quotaProjectId
         (.setQuotaProjectId builder quotaProjectId))
       (when (seq headers)
         (.setHeaderProvider builder (FixedHeaderProvider/create headers)))
       (when credentials
         (.setCredentialsProvider builder (FixedCredentialsProvider/create ^Credentials credentials)))
       (.build builder)))))

(g/include-registry! "gcp.artifact-registry.ArtifactRegistrySettings"
                     {:gcp.artifact-registry/ArtifactRegistrySettings schema})
