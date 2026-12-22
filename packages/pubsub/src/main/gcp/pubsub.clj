(ns gcp.pubsub
  (:require
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]
   [gcp.pubsub.SchemaService :as SchemaService]
   [gcp.pubsub.SubscriptionAdmin :as SubscriptionAdmin]
   [gcp.pubsub.TopicAdmin :as TopicAdmin]))

(defn discover
  "Unified discovery & validation entry point for gcp.pubsub."
  ([] (discovery/discover 'gcp.pubsub))
  ([action & args] (apply discovery/discover 'gcp.pubsub action args)))

(def subscription-admin-client SubscriptionAdmin/client)

(def topic-admin-client TopicAdmin/client)

(def schema-service-client SchemaService/client)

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

(defn update-topic [& args]
  (TopicAdmin/execute! (TopicAdmin/->TopicUpdate (vec args))))

(defn publish [& args]
  (TopicAdmin/execute! (TopicAdmin/->TopicPublish (vec args))))

(defn list-topic-snapshots [& args]
  (TopicAdmin/execute! (TopicAdmin/->TopicListSnapshots (vec args))))

(defn detach-subscription [& args]
  (TopicAdmin/execute! (TopicAdmin/->SubscriptionDetach (vec args))))

(defn get-topic-iam-policy [& args]
  (TopicAdmin/execute! (TopicAdmin/->TopicGetIamPolicy (vec args))))

(defn set-topic-iam-policy [& args]
  (TopicAdmin/execute! (TopicAdmin/->TopicSetIamPolicy (vec args))))

(defn test-topic-iam-permissions [& args]
  (TopicAdmin/execute! (TopicAdmin/->TopicTestIamPermissions (vec args))))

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

(defn update-subscription [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionUpdate (vec args))))

(defn pull [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionPull (vec args))))

(defn acknowledge [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionAcknowledge (vec args))))

(defn modify-ack-deadline [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionModifyAckDeadline (vec args))))

(defn modify-push-config [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionModifyPushConfig (vec args))))

(defn list-snapshots [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotList (vec args))))

(defn get-snapshot [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotGet (vec args))))

(defn create-snapshot [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotCreate (vec args))))

(defn update-snapshot [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotUpdate (vec args))))

(defn delete-snapshot [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SnapshotDelete (vec args))))

(defn seek [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionSeek (vec args))))

(defn get-subscription-iam-policy [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionGetIamPolicy (vec args))))

(defn set-subscription-iam-policy [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionSetIamPolicy (vec args))))

(defn test-subscription-iam-permissions [& args]
  (SubscriptionAdmin/execute! (SubscriptionAdmin/->SubscriptionTestIamPermissions (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
#! Schema Administration

(defn list-schemas [& args]
  (SchemaService/execute! (SchemaService/->SchemaList (vec args))))

(defn get-schema [& args]
  (SchemaService/execute! (SchemaService/->SchemaGet (vec args))))

(defn create-schema [& args]
  (SchemaService/execute! (SchemaService/->SchemaCreate (vec args))))

(defn delete-schema [& args]
  (SchemaService/execute! (SchemaService/->SchemaDelete (vec args))))

(defn list-schema-revisions [& args]
  (SchemaService/execute! (SchemaService/->SchemaListRevisions (vec args))))

(defn commit-schema [& args]
  (SchemaService/execute! (SchemaService/->SchemaCommit (vec args))))

(defn rollback-schema [& args]
  (SchemaService/execute! (SchemaService/->SchemaRollback (vec args))))

(defn delete-schema-revision [& args]
  (SchemaService/execute! (SchemaService/->SchemaDeleteRevision (vec args))))

(defn validate-schema [& args]
  (SchemaService/execute! (SchemaService/->SchemaValidate (vec args))))

(defn validate-message [& args]
  (SchemaService/execute! (SchemaService/->MessageValidate (vec args))))

(defn get-schema-iam-policy [& args]
  (SchemaService/execute! (SchemaService/->SchemaGetIamPolicy (vec args))))

(defn set-schema-iam-policy [& args]
  (SchemaService/execute! (SchemaService/->SchemaSetIamPolicy (vec args))))

(defn test-schema-iam-permissions [& args]
  (SchemaService/execute! (SchemaService/->SchemaTestIamPermissions (vec args))))
