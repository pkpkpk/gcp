(ns gcp.pubsub.SchemaServiceSettings
  {:fqcn "com.google.cloud.pubsub.v1.SchemaServiceSettings"}
  (:require
   [gcp.global :as g])
  (:import
   (com.google.api.gax.core NoCredentialsProvider)
   (com.google.api.gax.grpc GrpcTransportChannel)
   (com.google.api.gax.rpc FixedTransportChannelProvider TransportChannelProvider)
   (com.google.cloud.pubsub.v1 SchemaServiceSettings)
   (io.grpc ManagedChannel ManagedChannelBuilder)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.pubsub/SchemaServiceSettings}
   (g/instance-schema com.google.cloud.pubsub.v1.SchemaServiceSettings)
   [:maybe [:map {:closed true}]]])

(defn ^SchemaServiceSettings from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.pubsub/SchemaServiceSettings arg)
   (if (instance? SchemaServiceSettings arg)
     arg
     (let [builder (SchemaServiceSettings/newBuilder)]
       (when-let [emulator-host (System/getenv "PUBSUB_EMULATOR_HOST")]
         (let [channel            ^ManagedChannel (-> (ManagedChannelBuilder/forTarget emulator-host)
                                                      (.usePlaintext)
                                                      (.build))
               transport-provider ^TransportChannelProvider (FixedTransportChannelProvider/create (GrpcTransportChannel/create channel))]
           (.shouldAutoClose transport-provider)
           (.setTransportChannelProvider builder transport-provider)
           (.setCredentialsProvider builder (NoCredentialsProvider/create))))
       (.build builder)))))

(g/include-registry! "gcp.pubsub.SchemaServiceSettings"
                      {:gcp.pubsub/SchemaServiceSettings schema})
