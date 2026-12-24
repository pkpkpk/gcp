(ns gcp.iam-policy.PolicyBindingsSettings
  {:fqcn "com.google.iam.v3.PolicyBindingsSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.rpc FixedHeaderProvider)
   (com.google.iam.v3 PolicyBindingsSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.iam-policy/PolicyBindingsSettings}
   (g/instance-schema com.google.iam.v3.PolicyBindingsSettings)
   [:maybe
    [:map {:closed true}
     [:endpoint {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:headers {:optional true} [:map-of :string :string]]]]])

(defn ^PolicyBindingsSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.iam-policy/PolicyBindingsSettings arg)
   (if (instance? PolicyBindingsSettings arg)
     arg
     (let [{:keys [endpoint quotaProjectId headers]} arg
           builder (PolicyBindingsSettings/newBuilder)]
       (when endpoint
         (.setEndpoint builder endpoint))
       (when quotaProjectId
         (.setQuotaProjectId builder quotaProjectId))
       (when (seq headers)
         (.setHeaderProvider builder (FixedHeaderProvider/create headers)))
       (.build builder)))))

(g/include-registry! "gcp.iam-policy.PolicyBindingsSettings"
                     {:gcp.iam-policy/PolicyBindingsSettings schema})
