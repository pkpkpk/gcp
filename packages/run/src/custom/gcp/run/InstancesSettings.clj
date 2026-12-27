(ns gcp.run.InstancesSettings
  {:fqcn "com.google.cloud.run.v2.InstancesSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.core FixedCredentialsProvider)
   (com.google.api.gax.rpc FixedHeaderProvider)
   (com.google.auth Credentials)
   (com.google.cloud.run.v2 InstancesSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.run/InstancesSettings}
   (g/instance-schema com.google.cloud.run.v2.InstancesSettings)
   [:maybe
    [:map {:closed true}
     [:endpoint {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:headers {:optional true} [:map-of :string :string]]
     [:credentials {:optional true} (g/instance-schema com.google.auth.Credentials)]]]])

(defn ^InstancesSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.run/InstancesSettings arg)
   (if (instance? InstancesSettings arg)
     arg
     (let [{:keys [endpoint quotaProjectId headers credentials]} arg
           builder (InstancesSettings/newBuilder)]
       (when endpoint
         (.setEndpoint builder endpoint))
       (when quotaProjectId
         (.setQuotaProjectId builder quotaProjectId))
       (when (seq headers)
         (.setHeaderProvider builder (FixedHeaderProvider/create headers)))
       (when credentials
         (.setCredentialsProvider builder (FixedCredentialsProvider/create ^Credentials credentials)))
       (.build builder)))))

(g/include-registry! "gcp.run.InstancesSettings"
                     {:gcp.run/InstancesSettings schema})
