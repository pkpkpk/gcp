;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.DeadLetterPolicy
  {:doc
     "<pre>\nDead lettering is done on a best effort basis. The same message might be\ndead lettered multiple times.\n\nIf validation on any of the fields fails at subscription creation/updation,\nthe create/update subscription request will fail.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DeadLetterPolicy}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.DeadLetterPolicy"
   :gcp.dev/certification
     {:base-seed 1798407714925
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798407714925 :standard 1798407714926 :stress 1798407714927}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:42:06.367301751Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 DeadLetterPolicy DeadLetterPolicy$Builder]))

(declare from-edn to-edn)

(defn ^DeadLetterPolicy from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/DeadLetterPolicy arg :from-edn)
  (let [builder (DeadLetterPolicy/newBuilder)]
    (when (some? (get arg :deadLetterTopic))
      (.setDeadLetterTopic builder (get arg :deadLetterTopic)))
    (when (some? (get arg :maxDeliveryAttempts))
      (.setMaxDeliveryAttempts builder (int (get arg :maxDeliveryAttempts))))
    (.build builder)))

(defn to-edn
  [^DeadLetterPolicy arg]
  {:post [(global/strict! :gcp.pubsub.v1/DeadLetterPolicy % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getDeadLetterTopic arg)
               (not= ""))
        (assoc :deadLetterTopic (.getDeadLetterTopic arg))
      (.getMaxDeliveryAttempts arg) (assoc :maxDeliveryAttempts
                                      (.getMaxDeliveryAttempts arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDead lettering is done on a best effort basis. The same message might be\ndead lettered multiple times.\n\nIf validation on any of the fields fails at subscription creation/updation,\nthe create/update subscription request will fail.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DeadLetterPolicy}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/DeadLetterPolicy}
   [:deadLetterTopic
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The name of the topic to which dead letter messages should be\npublished. Format is `projects/{project}/topics/{topic}`.The Pub/Sub\nservice account associated with the enclosing subscription's parent project\n(i.e., service-{project_number}&#64;gcp-sa-pubsub.iam.gserviceaccount.com) must\nhave permission to Publish() to this topic.\n\nThe operation will fail if the topic does not exist.\nUsers should ensure that there is a subscription attached to this topic\nsince messages published to a topic with no subscriptions are lost.\n</pre>\n\n<code>\nstring dead_letter_topic = 1 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The deadLetterTopic.",
     :setter-doc
       "<pre>\nOptional. The name of the topic to which dead letter messages should be\npublished. Format is `projects/{project}/topics/{topic}`.The Pub/Sub\nservice account associated with the enclosing subscription's parent project\n(i.e., service-{project_number}&#64;gcp-sa-pubsub.iam.gserviceaccount.com) must\nhave permission to Publish() to this topic.\n\nThe operation will fail if the topic does not exist.\nUsers should ensure that there is a subscription attached to this topic\nsince messages published to a topic with no subscriptions are lost.\n</pre>\n\n<code>\nstring dead_letter_topic = 1 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The deadLetterTopic to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:maxDeliveryAttempts
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The maximum number of delivery attempts for any message. The\nvalue must be between 5 and 100.\n\nThe number of delivery attempts is defined as 1 + (the sum of number of\nNACKs and number of times the acknowledgment deadline has been exceeded\nfor the message).\n\nA NACK is any call to ModifyAckDeadline with a 0 deadline. Note that\nclient libraries may automatically extend ack_deadlines.\n\nThis field will be honored on a best effort basis.\n\nIf this parameter is 0, a default value of 5 is used.\n</pre>\n\n<code>int32 max_delivery_attempts = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The maxDeliveryAttempts.",
     :setter-doc
       "<pre>\nOptional. The maximum number of delivery attempts for any message. The\nvalue must be between 5 and 100.\n\nThe number of delivery attempts is defined as 1 + (the sum of number of\nNACKs and number of times the acknowledgment deadline has been exceeded\nfor the message).\n\nA NACK is any call to ModifyAckDeadline with a 0 deadline. Note that\nclient libraries may automatically extend ack_deadlines.\n\nThis field will be honored on a best effort basis.\n\nIf this parameter is 0, a default value of 5 is used.\n</pre>\n\n<code>int32 max_delivery_attempts = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The maxDeliveryAttempts to set.\n@return This builder for chaining."}
    :i32]])

(global/include-registry! "gcp.pubsub.v1.DeadLetterPolicy"
                          {:gcp.pubsub.v1/DeadLetterPolicy schema})