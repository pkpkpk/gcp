(ns gcp.run.WorkerPoolsSettings
  {:fqcn "com.google.cloud.run.v2.WorkerPoolsSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.core FixedCredentialsProvider)
   (com.google.api.gax.rpc FixedHeaderProvider)
   (com.google.auth Credentials)
   (com.google.cloud.run.v2 WorkerPoolsSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.run/WorkerPoolsSettings}
   (g/instance-schema com.google.cloud.run.v2.WorkerPoolsSettings)
   [:maybe
    [:map {:closed true}
     [:endpoint {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:headers {:optional true} [:map-of :string :string]]
     [:credentials {:optional true} (g/instance-schema com.google.auth.Credentials)]]]])

(defn ^WorkerPoolsSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.run/WorkerPoolsSettings arg)
   (if (instance? WorkerPoolsSettings arg)
     arg
     (let [{:keys [endpoint quotaProjectId headers credentials]} arg
           builder (WorkerPoolsSettings/newBuilder)]
       (when endpoint
         (.setEndpoint builder endpoint))
       (when quotaProjectId
         (.setQuotaProjectId builder quotaProjectId))
       (when (seq headers)
         (.setHeaderProvider builder (FixedHeaderProvider/create headers)))
       (when credentials
         (.setCredentialsProvider builder (FixedCredentialsProvider/create ^Credentials credentials)))
       (.build builder)))))

(g/include-registry! "gcp.run.WorkerPoolsSettings"
                     {:gcp.run/WorkerPoolsSettings schema})
