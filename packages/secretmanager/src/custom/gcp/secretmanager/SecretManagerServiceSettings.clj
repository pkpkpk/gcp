(ns gcp.secretmanager.SecretManagerServiceSettings
  {:fqcn "com.google.cloud.secretmanager.v1.SecretManagerServiceSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.core FixedCredentialsProvider)
   (com.google.api.gax.rpc FixedHeaderProvider)
   (com.google.auth Credentials)
   (com.google.cloud.secretmanager.v1 SecretManagerServiceSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.secretmanager/SecretManagerServiceSettings}
   (g/instance-schema com.google.cloud.secretmanager.v1.SecretManagerServiceSettings)
   [:maybe
    [:map {:closed true}
     [:endpoint {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:headers {:optional true} [:map-of :string :string]]
     [:credentials {:optional true} (g/instance-schema com.google.auth.Credentials)]]]])

(defn ^SecretManagerServiceSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.secretmanager/SecretManagerServiceSettings arg)
   (if (instance? SecretManagerServiceSettings arg)
     arg
     (let [{:keys [endpoint quotaProjectId headers credentials]} arg
           builder (SecretManagerServiceSettings/newBuilder)]
       (when endpoint
         (.setEndpoint builder endpoint))
       (when quotaProjectId
         (.setQuotaProjectId builder quotaProjectId))
       (when (seq headers)
         (.setHeaderProvider builder (FixedHeaderProvider/create headers)))
       (when credentials
         (.setCredentialsProvider builder (FixedCredentialsProvider/create ^Credentials credentials)))
       (.build builder)))))

(g/include-registry! "gcp.secretmanager.SecretManagerServiceSettings"
                     {:gcp.secretmanager/SecretManagerServiceSettings schema})
