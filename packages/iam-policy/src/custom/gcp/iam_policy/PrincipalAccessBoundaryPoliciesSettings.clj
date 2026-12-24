(ns gcp.iam-policy.PrincipalAccessBoundaryPoliciesSettings
  {:fqcn "com.google.iam.v3.PrincipalAccessBoundaryPoliciesSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.rpc FixedHeaderProvider)
   (com.google.iam.v3 PrincipalAccessBoundaryPoliciesSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.iam-policy/PrincipalAccessBoundaryPoliciesSettings}
   (g/instance-schema com.google.iam.v3.PrincipalAccessBoundaryPoliciesSettings)
   [:maybe
    [:map {:closed true}
     [:endpoint {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:headers {:optional true} [:map-of :string :string]]]]])

(defn ^PrincipalAccessBoundaryPoliciesSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.iam-policy/PrincipalAccessBoundaryPoliciesSettings arg)
   (if (instance? PrincipalAccessBoundaryPoliciesSettings arg)
     arg
     (let [{:keys [endpoint quotaProjectId headers]} arg
           builder (PrincipalAccessBoundaryPoliciesSettings/newBuilder)]
       (when endpoint
         (.setEndpoint builder endpoint))
       (when quotaProjectId
         (.setQuotaProjectId builder quotaProjectId))
       (when (seq headers)
         (.setHeaderProvider builder (FixedHeaderProvider/create headers)))
       (.build builder)))))

(g/include-registry! "gcp.iam-policy.PrincipalAccessBoundaryPoliciesSettings"
                     {:gcp.iam-policy/PrincipalAccessBoundaryPoliciesSettings schema})
