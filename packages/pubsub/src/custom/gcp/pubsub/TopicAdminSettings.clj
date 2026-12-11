(ns gcp.pubsub.TopicAdminSettings
  {:fqcn "com.google.cloud.pubsub.v1.TopicAdminSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.core NoCredentialsProvider)
   (com.google.api.gax.grpc GrpcTransportChannel)
   (com.google.api.gax.rpc FixedTransportChannelProvider TransportChannelProvider)
   (com.google.cloud.pubsub.v1 TopicAdminSettings)
   (io.grpc ManagedChannel ManagedChannelBuilder)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.pubsub/TopicAdminSettings}
   (g/instance-schema com.google.cloud.pubsub.v1.TopicAdminSettings)
   [:maybe [:map {:closed true}]]])

(defn ^TopicAdminSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.pubsub/TopicAdminSettings arg)
   (if (instance? TopicAdminSettings arg)
     arg
     (let [builder (TopicAdminSettings/newBuilder)]
       (when-let [emulator-host (System/getenv "PUBSUB_EMULATOR_HOST")]
         (let [channel            ^ManagedChannel (-> (ManagedChannelBuilder/forTarget emulator-host)
                                                      (.usePlaintext)
                                                      (.build))
               transport-provider ^TransportChannelProvider (FixedTransportChannelProvider/create (GrpcTransportChannel/create channel))]
           (.shouldAutoClose transport-provider)
           (.setTransportChannelProvider builder transport-provider)
           (.setCredentialsProvider builder (NoCredentialsProvider/create))))
       (.build builder)))))

(g/include-registry! "gcp.pubsub.TopicAdminSettings"
                      {:gcp.pubsub/TopicAdminSettings schema})
