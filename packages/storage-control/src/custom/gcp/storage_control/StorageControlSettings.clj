(ns gcp.storage-control.StorageControlSettings
  {:fqcn "com.google.storage.control.v2.StorageControlSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.rpc FixedHeaderProvider)
   (com.google.storage.control.v2 StorageControlSettings)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage-control/StorageControlSettings}
   (g/instance-schema com.google.storage.control.v2.StorageControlSettings)
   [:maybe
    [:map {:closed true}
     [:endpoint {:optional true} :string]
     [:quotaProjectId {:optional true} :string]
     [:apiKey {:optional true} :string]
     [:headers {:optional true} [:map-of :string :string]]]]])

(defn ^StorageControlSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.storage-control/StorageControlSettings arg)
   (if (instance? StorageControlSettings arg)
     arg
     (let [{:keys [endpoint quotaProjectId apiKey headers]} arg
           builder (StorageControlSettings/newBuilder)
           all-headers (cond-> (or headers {})
                         apiKey (assoc "x-goog-api-key" apiKey))]
       (when endpoint
         (.setEndpoint builder endpoint))
       (when quotaProjectId
         (.setQuotaProjectId builder quotaProjectId))
       (when (seq all-headers)
         (.setHeaderProvider builder (FixedHeaderProvider/create all-headers)))
       (.build builder)))))

(g/include-registry! "gcp.storage-control.StorageControlSettings"
                     {:gcp.storage-control/StorageControlSettings schema})
