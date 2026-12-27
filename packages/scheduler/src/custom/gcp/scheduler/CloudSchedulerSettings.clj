(ns gcp.scheduler.CloudSchedulerSettings
  {:fqcn "com.google.cloud.scheduler.v1.CloudSchedulerSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.core FixedCredentialsProvider)
   (com.google.api.gax.rpc FixedHeaderProvider)
   (com.google.auth Credentials)
   (com.google.cloud.scheduler.v1 CloudSchedulerSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.scheduler/CloudSchedulerSettings}
   (g/instance-schema com.google.cloud.scheduler.v1.CloudSchedulerSettings)
   [:maybe
    [:map {:closed true}
     [:endpoint {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:headers {:optional true} [:map-of :string :string]]
     [:credentials {:optional true} (g/instance-schema com.google.auth.Credentials)]]]])

(defn ^CloudSchedulerSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.scheduler/CloudSchedulerSettings arg)
   (if (instance? CloudSchedulerSettings arg)
     arg
     (let [{:keys [endpoint quotaProjectId headers credentials]} arg
           builder (CloudSchedulerSettings/newBuilder)]
       (when endpoint
         (.setEndpoint builder endpoint))
       (when quotaProjectId
         (.setQuotaProjectId builder quotaProjectId))
       (when (seq headers)
         (.setHeaderProvider builder (FixedHeaderProvider/create headers)))
       (when credentials
         (.setCredentialsProvider builder (FixedCredentialsProvider/create ^Credentials credentials)))
       (.build builder)))))

(g/include-registry! "gcp.scheduler.CloudSchedulerSettings"
                     {:gcp.scheduler/CloudSchedulerSettings schema})
