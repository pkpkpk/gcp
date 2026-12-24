(ns gcp.iam-policy.PoliciesSettings
  {:fqcn "com.google.iam.v2.PoliciesSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.rpc FixedHeaderProvider)
   (com.google.iam.v2 PoliciesSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.iam-policy/PoliciesSettings}
   (g/instance-schema com.google.iam.v2.PoliciesSettings)
   [:maybe
    [:map {:closed true}
     [:endpoint {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:headers {:optional true} [:map-of :string :string]]]]])

(defn ^PoliciesSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.iam-policy/PoliciesSettings arg)
   (if (instance? PoliciesSettings arg)
     arg
     (let [{:keys [endpoint quotaProjectId headers]} arg
           builder (PoliciesSettings/newBuilder)]
       (when endpoint
         (.setEndpoint builder endpoint))
       (when quotaProjectId
         (.setQuotaProjectId builder quotaProjectId))
       (when (seq headers)
         (.setHeaderProvider builder (FixedHeaderProvider/create headers)))
       (.build builder)))))

(g/include-registry! "gcp.iam-policy.PoliciesSettings"
                     {:gcp.iam-policy/PoliciesSettings schema})
