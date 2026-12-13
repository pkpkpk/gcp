(ns gcp.developer-knowledge.DeveloperKnowledgeSettings
  {:fqcn "com.google.developers.knowledge.v1.DeveloperKnowledgeSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.rpc FixedHeaderProvider)
   (com.google.developers.knowledge.v1 DeveloperKnowledgeSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.developer-knowledge/DeveloperKnowledgeSettings}
   (g/instance-schema com.google.developers.knowledge.v1.DeveloperKnowledgeSettings)
   [:maybe
    [:map {:closed true}
     [:endpoint {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:apiKey {:optional true} :string]
     [:headers {:optional true} [:map-of :string :string]]]]])

(defn ^DeveloperKnowledgeSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.developer-knowledge/DeveloperKnowledgeSettings arg)
   (if (instance? DeveloperKnowledgeSettings arg)
     arg
     (let [{:keys [endpoint quotaProjectId apiKey headers]} arg
           builder (DeveloperKnowledgeSettings/newBuilder)
           all-headers (cond-> (or headers {})
                         apiKey (assoc "x-goog-api-key" apiKey))]
       (when endpoint
         (.setEndpoint builder endpoint))
       (when quotaProjectId
         (.setQuotaProjectId builder quotaProjectId))
       (when (seq all-headers)
         (.setHeaderProvider builder (FixedHeaderProvider/create all-headers)))
       (.build builder)))))

(g/include-registry! "gcp.developer-knowledge.DeveloperKnowledgeSettings"
                     {:gcp.developer-knowledge/DeveloperKnowledgeSettings schema})
