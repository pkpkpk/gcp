(ns gcp.pubsub
  (:require
   [gcp.global.manifest :as manifest]
   [gcp.pubsub.SubscriptionAdmin :as SubscriptionAdmin]
   [gcp.pubsub.TopicAdmin :as TopicAdmin]))

(def subscription-admin-client SubscriptionAdmin/client)

(def topic-admin-client TopicAdmin/client)

#!----------------------------------------------------------------------------------------------------------------------
#! Topic Administration

(defn list-topics [& args]
  (TopicAdmin/execute! (TopicAdmin/->TopicList (vec args))))

(defn get-topic [& args]
  (TopicAdmin/execute! (TopicAdmin/->TopicGet (vec args))))

(defn list-topic-subscriptions [& args]
  (TopicAdmin/execute! (TopicAdmin/->TopicListSubscriptions (vec args))))

(defn create-topic [& args]
  (TopicAdmin/execute! (TopicAdmin/->TopicCreate (vec args))))

(defn delete-topic [& args]
  (TopicAdmin/execute! (TopicAdmin/->TopicDelete (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
#! Subscription Administration

(defn list-subscriptions [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionList (vec args))))

(defn get-subscription [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionGet (vec args))))

(defn create-subscription [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionCreate (vec args))))

(defn delete-subscription [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionDelete (vec args))))
