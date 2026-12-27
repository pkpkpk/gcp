(ns gcp.tasks.CloudTasksSettings
  {:fqcn "com.google.cloud.tasks.v2.CloudTasksSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.core FixedCredentialsProvider)
   (com.google.api.gax.rpc FixedHeaderProvider)
   (com.google.auth Credentials)
   (com.google.cloud.tasks.v2 CloudTasksSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.tasks/CloudTasksSettings}
   (g/instance-schema com.google.cloud.tasks.v2.CloudTasksSettings)
   [:maybe
    [:map {:closed true}
     [:endpoint {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:headers {:optional true} [:map-of :string :string]]
     [:credentials {:optional true} (g/instance-schema com.google.auth.Credentials)]]]])

(defn ^CloudTasksSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.tasks/CloudTasksSettings arg)
   (if (instance? CloudTasksSettings arg)
     arg
     (let [{:keys [endpoint quotaProjectId headers credentials]} arg
           builder (CloudTasksSettings/newBuilder)]
       (when endpoint
         (.setEndpoint builder endpoint))
       (when quotaProjectId
         (.setQuotaProjectId builder quotaProjectId))
       (when (seq headers)
         (.setHeaderProvider builder (FixedHeaderProvider/create headers)))
       (when credentials
         (.setCredentialsProvider builder (FixedCredentialsProvider/create ^Credentials credentials)))
       (.build builder)))))

(g/include-registry! "gcp.tasks.CloudTasksSettings"
                     {:gcp.tasks/CloudTasksSettings schema})
