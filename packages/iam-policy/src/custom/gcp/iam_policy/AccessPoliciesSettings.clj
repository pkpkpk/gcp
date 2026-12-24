(ns gcp.iam-policy.AccessPoliciesSettings
  {:fqcn "com.google.iam.v3.AccessPoliciesSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.rpc FixedHeaderProvider)
   (com.google.iam.v3 AccessPoliciesSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.iam-policy/AccessPoliciesSettings}
   (g/instance-schema com.google.iam.v3.AccessPoliciesSettings)
   [:maybe
    [:map {:closed true}
     [:endpoint {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:headers {:optional true} [:map-of :string :string]]]]])

(defn ^AccessPoliciesSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.iam-policy/AccessPoliciesSettings arg)
   (if (instance? AccessPoliciesSettings arg)
     arg
     (let [{:keys [endpoint quotaProjectId headers]} arg
           builder (AccessPoliciesSettings/newBuilder)]
       (when endpoint
         (.setEndpoint builder endpoint))
       (when quotaProjectId
         (.setQuotaProjectId builder quotaProjectId))
       (when (seq headers)
         (.setHeaderProvider builder (FixedHeaderProvider/create headers)))
       (.build builder)))))

(g/include-registry! "gcp.iam-policy.AccessPoliciesSettings"
                     {:gcp.iam-policy/AccessPoliciesSettings schema})
