(ns gcp.run.TasksSettings
  {:fqcn "com.google.cloud.run.v2.TasksSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.core FixedCredentialsProvider)
   (com.google.api.gax.rpc FixedHeaderProvider)
   (com.google.auth Credentials)
   (com.google.cloud.run.v2 TasksSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.run/TasksSettings}
   (g/instance-schema com.google.cloud.run.v2.TasksSettings)
   [:maybe
    [:map {:closed true}
     [:endpoint {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:headers {:optional true} [:map-of :string :string]]
     [:credentials {:optional true} (g/instance-schema com.google.auth.Credentials)]]]])

(defn ^TasksSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.run/TasksSettings arg)
   (if (instance? TasksSettings arg)
     arg
     (let [{:keys [endpoint quotaProjectId headers credentials]} arg
           builder (TasksSettings/newBuilder)]
       (when endpoint
         (.setEndpoint builder endpoint))
       (when quotaProjectId
         (.setQuotaProjectId builder quotaProjectId))
       (when (seq headers)
         (.setHeaderProvider builder (FixedHeaderProvider/create headers)))
       (when credentials
         (.setCredentialsProvider builder (FixedCredentialsProvider/create ^Credentials credentials)))
       (.build builder)))))

(g/include-registry! "gcp.run.TasksSettings"
                     {:gcp.run/TasksSettings schema})
