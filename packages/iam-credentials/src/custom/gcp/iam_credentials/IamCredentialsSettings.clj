(ns gcp.iam-credentials.IamCredentialsSettings
  {:fqcn "com.google.cloud.iam.credentials.v1.IamCredentialsSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.rpc FixedHeaderProvider)
   (com.google.cloud.iam.credentials.v1 IamCredentialsSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.iam-credentials/IamCredentialsSettings}
   (g/instance-schema com.google.cloud.iam.credentials.v1.IamCredentialsSettings)
   [:maybe
    [:map {:closed true}
     [:endpoint {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:headers {:optional true} [:map-of :string :string]]]]])

(defn ^IamCredentialsSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.iam-credentials/IamCredentialsSettings arg)
   (if (instance? IamCredentialsSettings arg)
     arg
     (let [{:keys [endpoint quotaProjectId headers]} arg
           builder (IamCredentialsSettings/newBuilder)]
       (when endpoint
         (.setEndpoint builder endpoint))
       (when quotaProjectId
         (.setQuotaProjectId builder quotaProjectId))
       (when (seq headers)
         (.setHeaderProvider builder (FixedHeaderProvider/create headers)))
       (.build builder)))))

(g/include-registry! "gcp.iam-credentials.IamCredentialsSettings"
                     {:gcp.iam-credentials/IamCredentialsSettings schema})
