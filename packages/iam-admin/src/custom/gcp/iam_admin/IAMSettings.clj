(ns gcp.iam-admin.IAMSettings
  {:fqcn "com.google.cloud.iam.admin.v1.IAMSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.core FixedCredentialsProvider)
   (com.google.api.gax.rpc FixedHeaderProvider)
   (com.google.auth Credentials)
   (com.google.cloud.iam.admin.v1 IAMSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.iam-admin/IAMSettings}
   (g/instance-schema com.google.cloud.iam.admin.v1.IAMSettings)
   [:maybe
    [:map {:closed true}
     [:endpoint {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:headers {:optional true} [:map-of :string :string]]
     [:credentials {:optional true} (g/instance-schema com.google.auth.Credentials)]]]])

(defn ^IAMSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.iam-admin/IAMSettings arg)
   (if (instance? IAMSettings arg)
     arg
     (let [{:keys [endpoint quotaProjectId headers credentials]} arg
           builder (IAMSettings/newBuilder)]
       (when endpoint
         (.setEndpoint builder endpoint))
       (when quotaProjectId
         (.setQuotaProjectId builder quotaProjectId))
       (when (seq headers)
         (.setHeaderProvider builder (FixedHeaderProvider/create headers)))
       (when credentials
         (.setCredentialsProvider builder (FixedCredentialsProvider/create ^Credentials credentials)))
       (.build builder)))))

(g/include-registry! "gcp.iam-admin.IAMSettings"
                     {:gcp.iam-admin/IAMSettings schema})
