;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.PubsubConfig
  {:doc
     "PubsubConfig describes the configuration of a trigger that\ncreates a build whenever a Pub/Sub message is published.\n\nProtobuf type `google.devtools.cloudbuild.v1.PubsubConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.PubsubConfig"
   :gcp.dev/certification
     {:base-seed 1798854189995
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854189995 :standard 1798854189996 :stress 1798854189997}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:10.000954356Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 PubsubConfig PubsubConfig$Builder
            PubsubConfig$State]))

(declare from-edn to-edn State-from-edn State-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "Enumerates potential issues with the underlying Pub/Sub subscription\nconfiguration.\n\nProtobuf enum `google.devtools.cloudbuild.v1.PubsubConfig.State`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/PubsubConfig.State} "STATE_UNSPECIFIED" "OK"
   "SUBSCRIPTION_DELETED" "TOPIC_DELETED" "SUBSCRIPTION_MISCONFIGURED"])

(defn ^PubsubConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/PubsubConfig arg :from-edn)
  (let [builder (PubsubConfig/newBuilder)]
    (when (some? (get arg :serviceAccountEmail))
      (.setServiceAccountEmail builder (get arg :serviceAccountEmail)))
    (when (some? (get arg :state))
      (.setState builder (PubsubConfig$State/valueOf (get arg :state))))
    (when (some? (get arg :subscription))
      (.setSubscription builder (get arg :subscription)))
    (when (some? (get arg :topic)) (.setTopic builder (get arg :topic)))
    (.build builder)))

(defn to-edn
  [^PubsubConfig arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getServiceAccountEmail arg)
                         (not= ""))
                  (assoc :serviceAccountEmail (.getServiceAccountEmail arg))
                (.getState arg) (assoc :state (.name (.getState arg)))
                (some->> (.getSubscription arg)
                         (not= ""))
                  (assoc :subscription (.getSubscription arg))
                (some->> (.getTopic arg)
                         (not= ""))
                  (assoc :topic (.getTopic arg)))]
      (global/strict! :gcp.cloudbuild.v1/PubsubConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "PubsubConfig describes the configuration of a trigger that\ncreates a build whenever a Pub/Sub message is published.\n\nProtobuf type `google.devtools.cloudbuild.v1.PubsubConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/PubsubConfig}
   [:serviceAccountEmail
    {:optional true,
     :doc
       "Service account that will make the push request.\n\n`string service_account_email = 3 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:state
    {:optional true,
     :doc
       "Potential issues with the underlying Pub/Sub subscription configuration.\nOnly populated on get requests.\n\n`.google.devtools.cloudbuild.v1.PubsubConfig.State state = 4;`"}
    [:enum {:closed true} "STATE_UNSPECIFIED" "OK" "SUBSCRIPTION_DELETED"
     "TOPIC_DELETED" "SUBSCRIPTION_MISCONFIGURED"]]
   [:subscription
    {:optional true,
     :read-only true,
     :doc
       "Output only. Name of the subscription. Format is\n`projects/{project}/subscriptions/{subscription}`.\n\n`string subscription = 1 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:topic
    {:optional true,
     :doc
       "Optional. The name of the topic from which this subscription is receiving\nmessages. Format is `projects/{project}/topics/{topic}`.\n\n`string topic = 2 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.PubsubConfig"
                          {:gcp.cloudbuild.v1/PubsubConfig schema,
                           :gcp.cloudbuild.v1/PubsubConfig.State State-schema})