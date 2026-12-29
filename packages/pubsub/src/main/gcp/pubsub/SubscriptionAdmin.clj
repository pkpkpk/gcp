(ns gcp.pubsub.SubscriptionAdmin
  (:require
   [clojure.string :as string]
   [gcp.dwim :as dwim]
   [gcp.foreign.com.google.iam.v1 :as iam]
   [gcp.global :as g]
   [gcp.global.util :as gu]
   [gcp.pubsub.SubscriptionAdminSettings :as SubscriptionAdminSettings]
   [gcp.pubsub.v1.AcknowledgeRequest :as AcknowledgeRequest]
   [gcp.pubsub.v1.CreateSnapshotRequest :as CreateSnapshotRequest]
   [gcp.pubsub.v1.DeleteSnapshotRequest :as DeleteSnapshotRequest]
   [gcp.pubsub.v1.DeleteSubscriptionRequest :as DeleteSubscriptionRequest]
   [gcp.pubsub.v1.GetSnapshotRequest :as GetSnapshotRequest]
   [gcp.pubsub.v1.GetSubscriptionRequest :as GetSubscriptionRequest]
   [gcp.pubsub.v1.ListSnapshotsRequest :as ListSnapshotsRequest]
   [gcp.pubsub.v1.ListSubscriptionsRequest :as ListSubscriptionsRequest]
   [gcp.pubsub.v1.ModifyAckDeadlineRequest :as ModifyAckDeadlineRequest]
   [gcp.pubsub.v1.ModifyPushConfigRequest :as ModifyPushConfigRequest]
   [gcp.pubsub.v1.ProjectName :as ProjectName]
   [gcp.pubsub.v1.PullRequest :as PullRequest]
   [gcp.pubsub.v1.PullResponse :as PullResponse]
   [gcp.pubsub.v1.PushConfig :as PushConfig]
   [gcp.pubsub.v1.SeekRequest :as SeekRequest]
   [gcp.pubsub.v1.SeekResponse :as SeekResponse]
   [gcp.pubsub.v1.Snapshot :as Snapshot]
   [gcp.pubsub.v1.SnapshotName :as SnapshotName]
   [gcp.pubsub.v1.Subscription :as Subscription]
   [gcp.pubsub.v1.SubscriptionName :as SubscriptionName]
   [gcp.pubsub.v1.TopicName :as TopicName]
   [gcp.pubsub.v1.UpdateSnapshotRequest :as UpdateSnapshotRequest]
   [gcp.pubsub.v1.UpdateSubscriptionRequest :as UpdateSubscriptionRequest]
   [malli.core :as m])
  (:import
   (com.google.api.gax.rpc NotFoundException)
   (com.google.cloud.pubsub.v1 SubscriptionAdminClient)
   (com.google.protobuf FieldMask)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? SubscriptionAdminClient arg)
         arg
         (or (get @*clients arg)
             (let [client (SubscriptionAdminClient/create (SubscriptionAdminSettings/from-edn arg))]
               (swap! *clients assoc arg client)
               client))))))

(defn emulator-client
  "nil if the PUBSUB_EMULATOR_HOST environment variable is not set."
  []
  (when (System/getenv "PUBSUB_EMULATOR_HOST")
    (client)))

(defn emulator-client!
  "Throws if PUBSUB_EMULATOR_HOST is not set"
  []
  (or (emulator-client)
      (throw (Exception. "PUBSUB_EMULATOR_HOST is not set."))))

(def registry
  {:gcp.pubsub.SubscriptionAdmin/client
   [:or
    {:gcp/key       :gcp.pubsub.SubscriptionAdmin/client
     :doc           "A SubscriptionAdminClient instance, SubscriptionAdminSettings map/instance, or nil for the default client."
     :error/message "a SubscriptionAdminClient, SubscriptionAdminSettings, or nil for default"}
    (g/instance-schema com.google.cloud.pubsub.v1.SubscriptionAdminClient)
    :gcp.pubsub/SubscriptionAdminSettings]

   :gcp.pubsub.SubscriptionAdmin/project-path
   [:re
    {:doc           "A GCP project resource path in the form 'projects/{project}'."
     :error/message "project resource path ('projects/{project}')"
     :error/example "projects/my-project"}
    #"^projects/[^/]+$"]

   :gcp.pubsub.SubscriptionAdmin/project-id
   [:re
    {:doc           "A GCP project ID (non-empty string without '/')."
     :error/message "project ID"
     :error/example "my-project"}
    #"^[^/]+$"]

   :gcp.pubsub.SubscriptionAdmin/subscription-path
   [:re
    {:doc           "A Pub/Sub subscription resource path in the form 'projects/{project}/subscriptions/{subscription}'."
     :error/message "subscription resource path ('projects/{project}/subscriptions/{subscription}')"
     :error/example "projects/my-project/subscriptions/my-sub"}
    #"^projects/[^/]+/subscriptions/[^/]+$"]

   :gcp.pubsub.SubscriptionAdmin/subscription-shorthand
   [:re
    {:doc           "A Pub/Sub subscription shorthand in the form '{project}.{subscription}'."
     :error/message "subscription shorthand ('{project}.{subscription}')"
     :error/example "my-project.my-sub"}
    #"^[^/.]+\.[^/]+$"]

   :gcp.pubsub.SubscriptionAdmin/subscription-ref
   [:or
    {:doc           "A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'."
     :error/message "subscription path ('projects/{project}/subscriptions/{subscription}') or '{project}.{subscription}'"}
    [:ref :gcp.pubsub.SubscriptionAdmin/subscription-path]
    [:ref :gcp.pubsub.SubscriptionAdmin/subscription-shorthand]]

   :gcp.pubsub.SubscriptionAdmin/topic-path
   [:re
    {:doc           "A Pub/Sub topic resource path in the form 'projects/{project}/topics/{topic}'."
     :error/message "topic resource path ('projects/{project}/topics/{topic}')"
     :error/example "projects/my-project/topics/my-topic"}
    #"^projects/[^/]+/topics/[^/]+$"]

   :gcp.pubsub.SubscriptionAdmin/topic-shorthand
   [:re
    {:doc           "A Pub/Sub topic shorthand in the form '{project}.{topic}'."
     :error/message "topic shorthand ('{project}.{topic}')"
     :error/example "my-project.my-topic"}
    #"^[^/.]+\.[^/]+$"]

   :gcp.pubsub.SubscriptionAdmin/topic-ref
   [:or
    {:doc           "A Pub/Sub topic reference as 'projects/{project}/topics/{topic}' or '{project}.{topic}'."
     :error/message "topic path ('projects/{project}/topics/{topic}') or '{project}.{topic}'"}
    [:ref :gcp.pubsub.SubscriptionAdmin/topic-path]
    [:ref :gcp.pubsub.SubscriptionAdmin/topic-shorthand]]

   :gcp.pubsub.SubscriptionAdmin/SubscriptionList
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.listSubscriptions"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SubscriptionList]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request :gcp.pubsub.v1/ListSubscriptionsRequest]]

   :gcp.pubsub.SubscriptionAdmin/GetSubscriptionRequest
   (m/form (gu/assoc :gcp.pubsub.v1/GetSubscriptionRequest
                     :subscription [:ref :gcp.pubsub.SubscriptionAdmin/subscription-path]))

   :gcp.pubsub.SubscriptionAdmin/SubscriptionGet
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.getSubscription"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SubscriptionGet]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request [:ref :gcp.pubsub.SubscriptionAdmin/GetSubscriptionRequest]]]

   :gcp.pubsub.SubscriptionAdmin/CreateSubscriptionRequest
   (m/form (-> :gcp.pubsub.v1/Subscription
               (gu/assoc :name [:or :non-empty-string [:ref :gcp.pubsub.SubscriptionAdmin/subscription-path] :gcp.pubsub.v1/SubscriptionName])
               (gu/assoc :topic [:or :non-empty-string [:ref :gcp.pubsub.SubscriptionAdmin/topic-path] :gcp.pubsub.v1/TopicName])))

   :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.createSubscription"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request [:ref :gcp.pubsub.SubscriptionAdmin/CreateSubscriptionRequest]]]

   :gcp.pubsub.SubscriptionAdmin/DeleteSubscriptionRequest
   (m/form (gu/assoc :gcp.pubsub.v1/DeleteSubscriptionRequest
                     :subscription [:ref :gcp.pubsub.SubscriptionAdmin/subscription-path]))

   :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.deleteSubscription"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request [:ref :gcp.pubsub.SubscriptionAdmin/DeleteSubscriptionRequest]]]

   :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.updateSubscription"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request {:optional true} :gcp.pubsub.v1/UpdateSubscriptionRequest]
    [:subscription {:optional true} :gcp.pubsub.v1/Subscription]
    [:updateMask {:optional true}
     [:or (g/instance-schema com.google.protobuf.FieldMask)
      [:sequential {:min 1} :non-empty-string]]]]

   :gcp.pubsub.SubscriptionAdmin/PullRequest
   (m/form (gu/assoc :gcp.pubsub.v1/PullRequest
                     :subscription [:ref :gcp.pubsub.SubscriptionAdmin/subscription-path]))

   :gcp.pubsub.SubscriptionAdmin/SubscriptionPull
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.pull"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SubscriptionPull]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request [:ref :gcp.pubsub.SubscriptionAdmin/PullRequest]]
    [:returnImmediately {:optional true} :boolean]]

   :gcp.pubsub.SubscriptionAdmin/AcknowledgeRequest
   (m/form (gu/assoc :gcp.pubsub.v1/AcknowledgeRequest
                     :subscription [:ref :gcp.pubsub.SubscriptionAdmin/subscription-path]))

   :gcp.pubsub.SubscriptionAdmin/SubscriptionAcknowledge
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.acknowledge"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SubscriptionAcknowledge]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request [:ref :gcp.pubsub.SubscriptionAdmin/AcknowledgeRequest]]]

   :gcp.pubsub.SubscriptionAdmin/ModifyAckDeadlineRequest
   (m/form (gu/assoc :gcp.pubsub.v1/ModifyAckDeadlineRequest
                     :subscription [:ref :gcp.pubsub.SubscriptionAdmin/subscription-path]))

   :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyAckDeadline
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.modifyAckDeadline"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyAckDeadline]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request [:ref :gcp.pubsub.SubscriptionAdmin/ModifyAckDeadlineRequest]]]

   :gcp.pubsub.SubscriptionAdmin/ModifyPushConfigRequest
   (m/form (gu/assoc :gcp.pubsub.v1/ModifyPushConfigRequest
                     :subscription [:ref :gcp.pubsub.SubscriptionAdmin/subscription-path]))

   :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyPushConfig
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.modifyPushConfig"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyPushConfig]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request [:ref :gcp.pubsub.SubscriptionAdmin/ModifyPushConfigRequest]]]

   :gcp.pubsub.SubscriptionAdmin/snapshot-path
   [:re
    {:doc           "A Pub/Sub snapshot resource path in the form 'projects/{project}/snapshots/{snapshot}'."
     :error/message "snapshot resource path ('projects/{project}/snapshots/{snapshot}')"
     :error/example "projects/my-project/snapshots/my-snap"}
    #"^projects/[^/]+/snapshots/[^/]+$"]

   :gcp.pubsub.SubscriptionAdmin/snapshot-shorthand
   [:re
    {:doc           "A Pub/Sub snapshot shorthand in the form '{project}.{snapshot}'."
     :error/message "snapshot shorthand ('{project}.{snapshot}')"
     :error/example "my-project.my-snap"}
    #"^[^/.]+\.[^/]+$"]

   :gcp.pubsub.SubscriptionAdmin/snapshot-ref
   [:or
    {:doc           "A Pub/Sub snapshot reference as 'projects/{project}/snapshots/{snapshot}' or '{project}.{snapshot}'."
     :error/message "snapshot path ('projects/{project}/snapshots/{snapshot}') or '{project}.{snapshot}'"}
    [:ref :gcp.pubsub.SubscriptionAdmin/snapshot-path]
    [:ref :gcp.pubsub.SubscriptionAdmin/snapshot-shorthand]]

   :gcp.pubsub.SubscriptionAdmin/SnapshotList
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.listSnapshots"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SnapshotList]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request :gcp.pubsub.v1/ListSnapshotsRequest]]

   :gcp.pubsub.SubscriptionAdmin/GetSnapshotRequest
   (m/form (gu/assoc :gcp.pubsub.v1/GetSnapshotRequest
                     :snapshot [:ref :gcp.pubsub.SubscriptionAdmin/snapshot-path]))

   :gcp.pubsub.SubscriptionAdmin/SnapshotGet
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.getSnapshot"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SnapshotGet]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request [:ref :gcp.pubsub.SubscriptionAdmin/GetSnapshotRequest]]]

   :gcp.pubsub.SubscriptionAdmin/CreateSnapshotRequest
   (m/form (-> :gcp.pubsub.v1/CreateSnapshotRequest
               (gu/assoc :name [:ref :gcp.pubsub.SubscriptionAdmin/snapshot-path])
               (gu/assoc :subscription [:ref :gcp.pubsub.SubscriptionAdmin/subscription-path])))

   :gcp.pubsub.SubscriptionAdmin/SnapshotCreate
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.createSnapshot"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SnapshotCreate]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request [:ref :gcp.pubsub.SubscriptionAdmin/CreateSnapshotRequest]]]

   :gcp.pubsub.SubscriptionAdmin/SnapshotUpdate
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.updateSnapshot"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SnapshotUpdate]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request {:optional true} :gcp.pubsub.v1/UpdateSnapshotRequest]
    [:snapshot {:optional true} :gcp.pubsub.v1/Snapshot]
    [:updateMask {:optional true}
     [:or (g/instance-schema com.google.protobuf.FieldMask)
      [:sequential {:min 1} :non-empty-string]]]]

   :gcp.pubsub.SubscriptionAdmin/DeleteSnapshotRequest
   (m/form (gu/assoc :gcp.pubsub.v1/DeleteSnapshotRequest
                     :snapshot [:ref :gcp.pubsub.SubscriptionAdmin/snapshot-path]))

   :gcp.pubsub.SubscriptionAdmin/SnapshotDelete
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.deleteSnapshot"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SnapshotDelete]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request [:ref :gcp.pubsub.SubscriptionAdmin/DeleteSnapshotRequest]]]

   :gcp.pubsub.SubscriptionAdmin/SubscriptionSeek
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.seek"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SubscriptionSeek]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request :gcp.pubsub.v1/SeekRequest]]

   :gcp.pubsub.SubscriptionAdmin/SubscriptionGetIamPolicy
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SubscriptionGetIamPolicy]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]

   :gcp.pubsub.SubscriptionAdmin/SubscriptionSetIamPolicy
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SubscriptionSetIamPolicy]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]

   :gcp.pubsub.SubscriptionAdmin/SubscriptionTestIamPermissions
   [:map {:closed true :doc "cmd definition for SubscriptionAdminClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.pubsub.SubscriptionAdmin/SubscriptionTestIamPermissions]]
    [:subscriptionAdmin {:optional true} [:ref :gcp.pubsub.SubscriptionAdmin/client]]
    [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]})

(g/include-registry! "gcp.pubsub.SubscriptionAdmin" registry)

#!----------------------------------------------------------------------------------------------------------------------

(defn conform-project-resource-string [project]
  (if (g/valid? :gcp.pubsub.SubscriptionAdmin/project-path project)
    project
    (str "projects/" project)))

(defn conform-subscription-resource-string [subscription]
  (if (g/valid? :gcp.pubsub.SubscriptionAdmin/subscription-path subscription)
    subscription
    (let [[project subscription-id] (string/split subscription #"\.")]
      (if subscription-id
        (str "projects/" project "/subscriptions/" subscription-id)
        (throw (ex-info "Invalid subscription string. Must be 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'" {:subscription subscription}))))))

(defn conform-topic-resource-string [topic]
  (if (g/valid? :gcp.pubsub.SubscriptionAdmin/topic-path topic)
    topic
    (let [[project topic-id] (string/split topic #"\.")]
      (if topic-id
        (str "projects/" project "/topics/" topic-id)
        (throw (ex-info "Invalid topic string. Must be 'projects/{project}/topics/{topic}' or '{project}.{topic}'" {:topic topic}))))))

(defn- resolve-subscription-ref
  [{:keys [subscriptionRef subscriptionName project subscription]}]
  (cond
    subscriptionName (str (SubscriptionName/from-edn subscriptionName))
    subscriptionRef  (conform-subscription-resource-string subscriptionRef)
    (and project subscription) (str "projects/" project "/subscriptions/" subscription)
    :else            (conform-subscription-resource-string subscription)))

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! SubscriptionList

(def ^:private SubscriptionList-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionList]]]
      [:request [:catn [:request :gcp.pubsub.v1/ListSubscriptionsRequest]]]
      [:projectName [:catn [:projectName :gcp.pubsub.v1/ProjectName]]]
      [:projectPath [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-path]]]
      [:project [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.pubsub.v1/ListSubscriptionsRequest]]]
      [:client-projectName [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:projectName :gcp.pubsub.v1/ProjectName]]]
      [:client-projectPath [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:project :gcp.pubsub.SubscriptionAdmin/project-path]]]
      [:client-project [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:project :gcp.pubsub.SubscriptionAdmin/project-id]]]]})

(dwim/defdwim ->SubscriptionList
              {:facade    gcp.pubsub/list-subscriptions
               :cmd       :gcp.pubsub.SubscriptionAdmin/SubscriptionList
               :returns   {:collection :lazy-seq, :schema :gcp.pubsub.v1/Subscription}
               :arities   SubscriptionList-arities
               :normalize (fn [{:keys [cmd client project projectName request]}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SubscriptionList))
                                (let [resolved-req (cond
                                                     request     (update request :project conform-project-resource-string)
                                                     projectName {:project (str (ProjectName/from-edn projectName))}
                                                     :else       {:project (conform-project-resource-string project)})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SubscriptionList
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionList [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)
        response (.listSubscriptions client (ListSubscriptionsRequest/from-edn request))]
    (map Subscription/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SubscriptionGet

(def ^:private SubscriptionGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionGet]]]
      [:request [:catn [:request :gcp.pubsub.SubscriptionAdmin/GetSubscriptionRequest]]]
      [:subscriptionName [:catn [:subscriptionName :gcp.pubsub.v1/SubscriptionName]]]
      [:subscriptionRef [:catn [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.pubsub.SubscriptionAdmin/GetSubscriptionRequest]]]
      [:client-subscriptionName [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionName :gcp.pubsub.v1/SubscriptionName]]]
      [:client-subscriptionRef [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref]]]
      [:project-subscription [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:project :gcp.pubsub.SubscriptionAdmin/project-id]
      [:subscription :non-empty-string]]})

(dwim/defdwim ->SubscriptionGet
              {:facade    gcp.pubsub/get-subscription
               :cmd       :gcp.pubsub.SubscriptionAdmin/SubscriptionGet
               :returns   {:schema :gcp.pubsub.v1/Subscription, :nullable? true}
               :arities   SubscriptionGet-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SubscriptionGet))
                                (let [resolved-req (or request {:subscription (resolve-subscription-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SubscriptionGet
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionGet [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)]
    (try
      (when-some [res (Subscription/to-edn (.getSubscription client (GetSubscriptionRequest/from-edn request)))]
        (with-meta res {:gcp/key :gcp.pubsub.v1/Subscription}))
      (catch NotFoundException _
        nil))))

#!----------------------------------------------------------------------------------------------------------------------
#! SubscriptionCreate

(def ^:private SubscriptionCreate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate]]]
      [:request [:catn [:request :gcp.pubsub.SubscriptionAdmin/CreateSubscriptionRequest]]]
      [:subscriptionName [:catn [:subscriptionName :gcp.pubsub.v1/SubscriptionName]]]
      [:subscriptionRef [:catn [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.pubsub.SubscriptionAdmin/CreateSubscriptionRequest]]]
      [:client-subscriptionName [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionName :gcp.pubsub.v1/SubscriptionName]]]
      [:client-subscriptionRef [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref]]]
      [:subscription-topic [:catn [:subscription :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:topic :gcp.pubsub.SubscriptionAdmin/topic-ref]]]
      [:project-subscription [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string]]]]
   3 [:altn
      [:client-project-subscription [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string]]]
      [:client-subscription-topic [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscription :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:topic :gcp.pubsub.SubscriptionAdmin/topic-ref]]]
      [:project-subscription-topic [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string] [:topic :non-empty-string]]]]
   4 [:altn
      [:client-project-subscription-topic [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string] [:topic :non-empty-string]]]
      [:project-subscription-topic-push [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string] [:topic :non-empty-string] [:pushConfig :gcp.pubsub.v1/PushConfig]]]]
   5 [:altn
      [:client-project-subscription-topic-push [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string] [:topic :non-empty-string] [:pushConfig :gcp.pubsub.v1/PushConfig]]]
      [:project-subscription-topic-push-ack [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string] [:topic :non-empty-string] [:pushConfig :gcp.pubsub.v1/PushConfig] [:ackDeadlineSeconds :i32]]]]
   6 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:project :gcp.pubsub.SubscriptionAdmin/project-id]
      [:subscription :non-empty-string]
      [:topic :non-empty-string]
      [:pushConfig :gcp.pubsub.v1/PushConfig]
      [:ackDeadlineSeconds :i32]]})

(dwim/defdwim ->SubscriptionCreate
              {:facade    gcp.pubsub/create-subscription
               :cmd       :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate
               :returns   {:schema :gcp.pubsub.v1/Subscription}
               :arities   SubscriptionCreate-arities
               :normalize (fn [{:keys [cmd client project topic pushConfig ackDeadlineSeconds request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate))
                                (let [req (or request
                                              (cond-> {:name (resolve-subscription-ref m)}
                                                topic
                                                (assoc :topic (if project
                                                                (cond
                                                                  (string/includes? topic "/topics/") topic
                                                                  (string/includes? topic ".") (conform-topic-resource-string topic)
                                                                  :else (str "projects/" project "/topics/" topic))
                                                                (conform-topic-resource-string topic)))
                                                (some? pushConfig) (assoc :pushConfig pushConfig)
                                                (some? ackDeadlineSeconds) (assoc :ackDeadlineSeconds ackDeadlineSeconds)))
                                      resolved-req (cond-> req
                                                     (map? (:name req)) (assoc :name (str (SubscriptionName/from-edn (:name req))))
                                                     (map? (:topic req)) (assoc :topic (str (TopicName/from-edn (:topic req)))))]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)
        response (.createSubscription client (Subscription/from-edn request))]
    (Subscription/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! SubscriptionDelete

(def ^:private SubscriptionDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete]]]
      [:request [:catn [:request :gcp.pubsub.SubscriptionAdmin/DeleteSubscriptionRequest]]]
      [:subscriptionName [:catn [:subscriptionName :gcp.pubsub.v1/SubscriptionName]]]
      [:subscriptionRef [:catn [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.pubsub.SubscriptionAdmin/DeleteSubscriptionRequest]]]
      [:client-subscriptionName [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionName :gcp.pubsub.v1/SubscriptionName]]]
      [:client-subscriptionRef [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref]]]
      [:project-subscription [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:project :gcp.pubsub.SubscriptionAdmin/project-id]
      [:subscription :non-empty-string]]})

(dwim/defdwim ->SubscriptionDelete
              {:facade    gcp.pubsub/delete-subscription
               :cmd       :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete
               :returns   {:schema :nil}
               :arities   SubscriptionDelete-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete))
                                (let [resolved-req (or request {:subscription (resolve-subscription-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)]
    (.deleteSubscription client (DeleteSubscriptionRequest/from-edn request))))

#!----------------------------------------------------------------------------------------------------------------------
#! Helpers

(defn- ->field-mask ^FieldMask [mask]
  (if (instance? FieldMask mask)
    mask
    (.build (doto (FieldMask/newBuilder) (.addAllPaths mask)))))

(defn conform-snapshot-resource-string [snapshot]
  (if (g/valid? :gcp.pubsub.SubscriptionAdmin/snapshot-path snapshot)
    snapshot
    (let [[project snap-id] (string/split snapshot #"\.")]
      (if snap-id
        (str "projects/" project "/snapshots/" snap-id)
        (throw (ex-info "Invalid snapshot string. Must be 'projects/{project}/snapshots/{snapshot}' or '{project}.{snapshot}'" {:snapshot snapshot}))))))

(defn- resolve-snapshot-ref
  [{:keys [snapshotRef snapshotName project snapshot]}]
  (cond
    snapshotName (str (SnapshotName/from-edn snapshotName))
    snapshotRef  (conform-snapshot-resource-string snapshotRef)
    (and project snapshot) (str "projects/" project "/snapshots/" snapshot)
    :else        (conform-snapshot-resource-string snapshot)))

#!----------------------------------------------------------------------------------------------------------------------
#! SubscriptionUpdate

(def ^:private SubscriptionUpdate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate]]]
      [:request [:catn [:request :gcp.pubsub.v1/UpdateSubscriptionRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.pubsub.v1/UpdateSubscriptionRequest]]]
      [:sub-mask [:catn [:subscription :gcp.pubsub.v1/Subscription]
                  [:updateMask [:or (g/instance-schema com.google.protobuf.FieldMask)
                                [:sequential {:min 1} :non-empty-string]]]]]]
   3 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:subscription :gcp.pubsub.v1/Subscription]
      [:updateMask [:or (g/instance-schema com.google.protobuf.FieldMask)
                    [:sequential {:min 1} :non-empty-string]]]]})

(dwim/defdwim ->SubscriptionUpdate
              {:facade    gcp.pubsub/update-subscription
               :cmd       :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate
               :returns   {:schema :gcp.pubsub.v1/Subscription}
               :arities   SubscriptionUpdate-arities
               :normalize (fn [{:keys [cmd client request subscription updateMask]}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate))
                                (cond-> {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate}
                                  (some? client) (assoc :subscriptionAdmin client)
                                  request (assoc :request request)
                                  subscription (assoc :subscription subscription)
                                  updateMask (assoc :updateMask updateMask))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate [{:keys [subscriptionAdmin request subscription updateMask]}]
  (let [client (client subscriptionAdmin)]
    (Subscription/to-edn
      (if updateMask
        (.updateSubscription client (Subscription/from-edn subscription) (->field-mask updateMask))
        (.updateSubscription client (UpdateSubscriptionRequest/from-edn (or request {:subscription subscription})))))))

#!----------------------------------------------------------------------------------------------------------------------
#! SubscriptionPull

(def ^:private SubscriptionPull-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionPull]]]
      [:request [:catn [:request :gcp.pubsub.SubscriptionAdmin/PullRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.pubsub.SubscriptionAdmin/PullRequest]]]
      [:subName-max [:catn [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:maxMessages :i32]]]
      [:subRef-max [:catn [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:maxMessages :i32]]]]
   3 [:altn
      [:client-subName-max [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:maxMessages :i32]]]
      [:client-subRef-max [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:maxMessages :i32]]]
      [:project-sub-max [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string] [:maxMessages :i32]]]
      [:subName-imm-max [:catn [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:returnImmediately :boolean] [:maxMessages :i32]]]
      [:subRef-imm-max [:catn [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:returnImmediately :boolean] [:maxMessages :i32]]]]
   4 [:altn
      [:client-project-sub-max [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string] [:maxMessages :i32]]]
      [:client-subName-imm-max [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:returnImmediately :boolean] [:maxMessages :i32]]]
      [:client-subRef-imm-max [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:returnImmediately :boolean] [:maxMessages :i32]]]
      [:project-sub-imm-max [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string] [:returnImmediately :boolean] [:maxMessages :i32]]]]
   5 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:project :gcp.pubsub.SubscriptionAdmin/project-id]
      [:subscription :non-empty-string]
      [:returnImmediately :boolean]
      [:maxMessages :i32]]})

(dwim/defdwim ->SubscriptionPull
              {:facade    gcp.pubsub/pull
               :cmd       :gcp.pubsub.SubscriptionAdmin/SubscriptionPull
               :returns   {:schema :gcp.pubsub.v1/PullResponse}
               :arities   SubscriptionPull-arities
               :normalize (fn [{:keys [cmd client request maxMessages returnImmediately] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SubscriptionPull))
                                (let [resolved-req (or request
                                                       {:subscription (resolve-subscription-ref m)
                                                        :maxMessages  maxMessages})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SubscriptionPull
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)
                                    (some? returnImmediately) (assoc :returnImmediately returnImmediately)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionPull [{:keys [subscriptionAdmin request returnImmediately]}]
  (let [client (client subscriptionAdmin)]
    (PullResponse/to-edn
      (if (some? returnImmediately)
        (.pull client ^String (:subscription request) (boolean returnImmediately) (int (:maxMessages request)))
        (.pull client (PullRequest/from-edn request))))))

#!----------------------------------------------------------------------------------------------------------------------
#! SubscriptionAcknowledge

(def ^:private SubscriptionAcknowledge-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionAcknowledge]]]
      [:request [:catn [:request :gcp.pubsub.SubscriptionAdmin/AcknowledgeRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.pubsub.SubscriptionAdmin/AcknowledgeRequest]]]
      [:subName-acks [:catn [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:ackIds [:sequential :non-empty-string]]]]
      [:subRef-acks [:catn [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:ackIds [:sequential :non-empty-string]]]]]
   3 [:altn
      [:client-subName-acks [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:ackIds [:sequential :non-empty-string]]]]
      [:client-subRef-acks [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:ackIds [:sequential :non-empty-string]]]]
      [:project-sub-acks [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string] [:ackIds [:sequential :non-empty-string]]]]]
   4 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:project :gcp.pubsub.SubscriptionAdmin/project-id]
      [:subscription :non-empty-string]
      [:ackIds [:sequential :non-empty-string]]]})

(dwim/defdwim ->SubscriptionAcknowledge
              {:facade    gcp.pubsub/acknowledge
               :cmd       :gcp.pubsub.SubscriptionAdmin/SubscriptionAcknowledge
               :returns   {:schema :nil}
               :arities   SubscriptionAcknowledge-arities
               :normalize (fn [{:keys [cmd client request ackIds] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SubscriptionAcknowledge))
                                (let [resolved-req (or request {:subscription (resolve-subscription-ref m)
                                                                :ackIds       (vec ackIds)})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SubscriptionAcknowledge
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionAcknowledge [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)]
    (.acknowledge client (AcknowledgeRequest/from-edn request))))

#!----------------------------------------------------------------------------------------------------------------------
#! SubscriptionModifyAckDeadline

(def ^:private SubscriptionModifyAckDeadline-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyAckDeadline]]]
      [:request [:catn [:request :gcp.pubsub.SubscriptionAdmin/ModifyAckDeadlineRequest]]]]
   2 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:request :gcp.pubsub.SubscriptionAdmin/ModifyAckDeadlineRequest]]
   3 [:altn
      [:subName-acks-deadline [:catn [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:ackIds [:sequential :non-empty-string]] [:ackDeadlineSeconds :i32]]]
      [:subRef-acks-deadline [:catn [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:ackIds [:sequential :non-empty-string]] [:ackDeadlineSeconds :i32]]]]
   4 [:altn
      [:client-subName-acks-deadline [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:ackIds [:sequential :non-empty-string]] [:ackDeadlineSeconds :i32]]]
      [:client-subRef-acks-deadline [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:ackIds [:sequential :non-empty-string]] [:ackDeadlineSeconds :i32]]]
      [:project-sub-acks-deadline [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string] [:ackIds [:sequential :non-empty-string]] [:ackDeadlineSeconds :i32]]]]
   5 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:project :gcp.pubsub.SubscriptionAdmin/project-id]
      [:subscription :non-empty-string]
      [:ackIds [:sequential :non-empty-string]]
      [:ackDeadlineSeconds :i32]]})

(dwim/defdwim ->SubscriptionModifyAckDeadline
              {:facade    gcp.pubsub/modify-ack-deadline
               :cmd       :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyAckDeadline
               :returns   {:schema :nil}
               :arities   SubscriptionModifyAckDeadline-arities
               :normalize (fn [{:keys [cmd client request ackIds ackDeadlineSeconds] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyAckDeadline))
                                (let [resolved-req (or request {:subscription       (resolve-subscription-ref m)
                                                                :ackIds             (vec ackIds)
                                                                :ackDeadlineSeconds ackDeadlineSeconds})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyAckDeadline
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyAckDeadline [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)]
    (.modifyAckDeadline client (ModifyAckDeadlineRequest/from-edn request))))

#!----------------------------------------------------------------------------------------------------------------------
#! SubscriptionModifyPushConfig

(def ^:private SubscriptionModifyPushConfig-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyPushConfig]]]
      [:request [:catn [:request :gcp.pubsub.SubscriptionAdmin/ModifyPushConfigRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.pubsub.SubscriptionAdmin/ModifyPushConfigRequest]]]
      [:subName-push [:catn [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:pushConfig :gcp.pubsub.v1/PushConfig]]]
      [:subRef-push [:catn [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:pushConfig :gcp.pubsub.v1/PushConfig]]]]
   3 [:altn
      [:client-subName-push [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:pushConfig :gcp.pubsub.v1/PushConfig]]]
      [:client-subRef-push [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:pushConfig :gcp.pubsub.v1/PushConfig]]]
      [:project-sub-push [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string] [:pushConfig :gcp.pubsub.v1/PushConfig]]]]
   4 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:project :gcp.pubsub.SubscriptionAdmin/project-id]
      [:subscription :non-empty-string]
      [:pushConfig :gcp.pubsub.v1/PushConfig]]})

(dwim/defdwim ->SubscriptionModifyPushConfig
              {:facade    gcp.pubsub/modify-push-config
               :cmd       :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyPushConfig
               :returns   {:schema :nil}
               :arities   SubscriptionModifyPushConfig-arities
               :normalize (fn [{:keys [cmd client request pushConfig] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyPushConfig))
                                (let [resolved-req (or request {:subscription (resolve-subscription-ref m)
                                                                :pushConfig   pushConfig})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyPushConfig
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyPushConfig [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)]
    (.modifyPushConfig client (ModifyPushConfigRequest/from-edn request))))

#!----------------------------------------------------------------------------------------------------------------------
#! SnapshotList

(def ^:private SnapshotList-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SnapshotList]]]
      [:request [:catn [:request :gcp.pubsub.v1/ListSnapshotsRequest]]]
      [:projectName [:catn [:projectName :gcp.pubsub.v1/ProjectName]]]
      [:projectPath [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-path]]]
      [:project [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.pubsub.v1/ListSnapshotsRequest]]]
      [:client-projectName [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:projectName :gcp.pubsub.v1/ProjectName]]]
      [:client-projectPath [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:project :gcp.pubsub.SubscriptionAdmin/project-path]]]
      [:client-project [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:project :gcp.pubsub.SubscriptionAdmin/project-id]]]]})

(dwim/defdwim ->SnapshotList
              {:facade    gcp.pubsub/list-snapshots
               :cmd       :gcp.pubsub.SubscriptionAdmin/SnapshotList
               :returns   {:collection :lazy-seq, :schema :gcp.pubsub.v1/Snapshot}
               :arities   SnapshotList-arities
               :normalize (fn [{:keys [cmd client project projectName request]}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SnapshotList))
                                (let [resolved-req (cond
                                                     request     (update request :project conform-project-resource-string)
                                                     projectName {:project (str (ProjectName/from-edn projectName))}
                                                     :else       {:project (conform-project-resource-string project)})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SnapshotList
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SnapshotList [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)
        response (.listSnapshots client (ListSnapshotsRequest/from-edn request))]
    (map Snapshot/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SnapshotGet

(def ^:private SnapshotGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SnapshotGet]]]
      [:request [:catn [:request :gcp.pubsub.SubscriptionAdmin/GetSnapshotRequest]]]
      [:snapshotName [:catn [:snapshotName :gcp.pubsub.v1/SnapshotName]]]
      [:snapshotRef [:catn [:snapshotRef :gcp.pubsub.SubscriptionAdmin/snapshot-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.pubsub.SubscriptionAdmin/GetSnapshotRequest]]]
      [:client-snapshotName [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:snapshotName :gcp.pubsub.v1/SnapshotName]]]
      [:client-snapshotRef [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:snapshotRef :gcp.pubsub.SubscriptionAdmin/snapshot-ref]]]
      [:project-snapshot [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:snapshot :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:project :gcp.pubsub.SubscriptionAdmin/project-id]
      [:snapshot :non-empty-string]]})

(dwim/defdwim ->SnapshotGet
              {:facade    gcp.pubsub/get-snapshot
               :cmd       :gcp.pubsub.SubscriptionAdmin/SnapshotGet
               :returns   {:schema :gcp.pubsub.v1/Snapshot, :nullable? true}
               :arities   SnapshotGet-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SnapshotGet))
                                (let [resolved-req (or request {:snapshot (resolve-snapshot-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SnapshotGet
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SnapshotGet [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)]
    (try
      (Snapshot/to-edn (.getSnapshot client (GetSnapshotRequest/from-edn request)))
      (catch NotFoundException _
        nil))))

#!----------------------------------------------------------------------------------------------------------------------
#! SnapshotCreate

(def ^:private SnapshotCreate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SnapshotCreate]]]
      [:request [:catn [:request :gcp.pubsub.SubscriptionAdmin/CreateSnapshotRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.pubsub.SubscriptionAdmin/CreateSnapshotRequest]]]
      [:snapName-subName [:catn [:snapshotName :gcp.pubsub.v1/SnapshotName] [:subscriptionName :gcp.pubsub.v1/SubscriptionName]]]
      [:snapRef-subRef [:catn [:snapshotRef :gcp.pubsub.SubscriptionAdmin/snapshot-ref] [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref]]]]
   3 [:altn
      [:client-snapName-subName [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:snapshotName :gcp.pubsub.v1/SnapshotName] [:subscriptionName :gcp.pubsub.v1/SubscriptionName]]]
      [:client-snapRef-subRef [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:snapshotRef :gcp.pubsub.SubscriptionAdmin/snapshot-ref] [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref]]]
      [:project-snap-sub [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:snapshot :non-empty-string] [:subscription :non-empty-string]]]]
   4 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:project :gcp.pubsub.SubscriptionAdmin/project-id]
      [:snapshot :non-empty-string]
      [:subscription :non-empty-string]]})

(dwim/defdwim ->SnapshotCreate
              {:facade    gcp.pubsub/create-snapshot
               :cmd       :gcp.pubsub.SubscriptionAdmin/SnapshotCreate
               :returns   {:schema :gcp.pubsub.v1/Snapshot}
               :arities   SnapshotCreate-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SnapshotCreate))
                                (let [resolved-req (or request
                                                       {:name         (resolve-snapshot-ref m)
                                                        :subscription (resolve-subscription-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SnapshotCreate
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SnapshotCreate [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)]
    (Snapshot/to-edn (.createSnapshot client (CreateSnapshotRequest/from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SnapshotUpdate

(def ^:private SnapshotUpdate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SnapshotUpdate]]]
      [:request [:catn [:request :gcp.pubsub.v1/UpdateSnapshotRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.pubsub.v1/UpdateSnapshotRequest]]]
      [:snap-mask [:catn [:snapshot :gcp.pubsub.v1/Snapshot]
                   [:updateMask [:or (g/instance-schema com.google.protobuf.FieldMask)
                                 [:sequential {:min 1} :non-empty-string]]]]]]
   3 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:snapshot :gcp.pubsub.v1/Snapshot]
      [:updateMask [:or (g/instance-schema com.google.protobuf.FieldMask)
                    [:sequential {:min 1} :non-empty-string]]]]})

(dwim/defdwim ->SnapshotUpdate
              {:facade    gcp.pubsub/update-snapshot
               :cmd       :gcp.pubsub.SubscriptionAdmin/SnapshotUpdate
               :returns   {:schema :gcp.pubsub.v1/Snapshot}
               :arities   SnapshotUpdate-arities
               :normalize (fn [{:keys [cmd client request snapshot updateMask]}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SnapshotUpdate))
                                (cond-> {:op :gcp.pubsub.SubscriptionAdmin/SnapshotUpdate}
                                  (some? client) (assoc :subscriptionAdmin client)
                                  request (assoc :request request)
                                  snapshot (assoc :snapshot snapshot)
                                  updateMask (assoc :updateMask updateMask))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SnapshotUpdate [{:keys [subscriptionAdmin request snapshot updateMask]}]
  (let [client (client subscriptionAdmin)]
    (Snapshot/to-edn
      (if updateMask
        (.updateSnapshot client (Snapshot/from-edn snapshot) (->field-mask updateMask))
        (.updateSnapshot client (UpdateSnapshotRequest/from-edn (or request {:snapshot snapshot})))))))

#!----------------------------------------------------------------------------------------------------------------------
#! SnapshotDelete

(def ^:private SnapshotDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SnapshotDelete]]]
      [:request [:catn [:request :gcp.pubsub.SubscriptionAdmin/DeleteSnapshotRequest]]]
      [:snapshotName [:catn [:snapshotName :gcp.pubsub.v1/SnapshotName]]]
      [:snapshotRef [:catn [:snapshotRef :gcp.pubsub.SubscriptionAdmin/snapshot-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.pubsub.SubscriptionAdmin/DeleteSnapshotRequest]]]
      [:client-snapshotName [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:snapshotName :gcp.pubsub.v1/SnapshotName]]]
      [:client-snapshotRef [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:snapshotRef :gcp.pubsub.SubscriptionAdmin/snapshot-ref]]]
      [:project-snapshot [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:snapshot :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:project :gcp.pubsub.SubscriptionAdmin/project-id]
      [:snapshot :non-empty-string]]})

(dwim/defdwim ->SnapshotDelete
              {:facade    gcp.pubsub/delete-snapshot
               :cmd       :gcp.pubsub.SubscriptionAdmin/SnapshotDelete
               :returns   {:schema :nil}
               :arities   SnapshotDelete-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SnapshotDelete))
                                (let [resolved-req (or request {:snapshot (resolve-snapshot-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SnapshotDelete
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SnapshotDelete [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)]
    (.deleteSnapshot client (DeleteSnapshotRequest/from-edn request))))

#!----------------------------------------------------------------------------------------------------------------------
#! SubscriptionSeek

(def ^:private SubscriptionSeek-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionSeek]]]
      [:request [:catn [:request :gcp.pubsub.v1/SeekRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.pubsub.v1/SeekRequest]]]
      [:subName-snapName [:catn [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:snapshotName :gcp.pubsub.v1/SnapshotName]]]
      [:subRef-snapRef [:catn [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:snapshotRef :gcp.pubsub.SubscriptionAdmin/snapshot-ref]]]
      [:subRef-time [:catn [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:time :gcp.foreign.com.google.protobuf/Timestamp]]]]
   3 [:altn
      [:client-subName-snapName [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:snapshotName :gcp.pubsub.v1/SnapshotName]]]
      [:client-subRef-snapRef [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:snapshotRef :gcp.pubsub.SubscriptionAdmin/snapshot-ref]]]
      [:client-subRef-time [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:time :gcp.foreign.com.google.protobuf/Timestamp]]]]})

(dwim/defdwim ->SubscriptionSeek
              {:facade    gcp.pubsub/seek
               :cmd       :gcp.pubsub.SubscriptionAdmin/SubscriptionSeek
               :returns   {:schema :gcp.pubsub.v1/SeekResponse}
               :arities   SubscriptionSeek-arities
               :normalize (fn [{:keys [cmd client request time] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SubscriptionSeek))
                                (let [resolved-req (or request
                                                       (cond-> {:subscription (resolve-subscription-ref m)}
                                                         time (assoc :time time)
                                                         (not time) (assoc :snapshot (resolve-snapshot-ref m))))]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SubscriptionSeek
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionSeek [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)]
    (SeekResponse/to-edn (.seek client (SeekRequest/from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SubscriptionGetIamPolicy

(def ^:private SubscriptionGetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionGetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:subscriptionName [:catn [:subscriptionName :gcp.pubsub.v1/SubscriptionName]]]
      [:subscriptionRef [:catn [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:client-subscriptionName [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionName :gcp.pubsub.v1/SubscriptionName]]]
      [:client-subscriptionRef [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref]]]
      [:project-subscription [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:project :gcp.pubsub.SubscriptionAdmin/project-id]
      [:subscription :non-empty-string]]})

(dwim/defdwim ->SubscriptionGetIamPolicy
              {:facade    gcp.pubsub/get-subscription-iam-policy
               :cmd       :gcp.pubsub.SubscriptionAdmin/SubscriptionGetIamPolicy
               :returns   {:schema :gcp.foreign.com.google.iam.v1/Policy}
               :arities   SubscriptionGetIamPolicy-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SubscriptionGetIamPolicy))
                                (let [resolved-req (or request {:resource (resolve-subscription-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SubscriptionGetIamPolicy
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionGetIamPolicy [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)]
    (iam/Policy-to-edn (.getIamPolicy client (iam/GetIamPolicyRequest-from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SubscriptionSetIamPolicy

(def ^:private SubscriptionSetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionSetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]
      [:subName-policy [:catn [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:policy :gcp.foreign.com.google.iam.v1/Policy]]]
      [:subRef-policy [:catn [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:policy :gcp.foreign.com.google.iam.v1/Policy]]]]
   3 [:altn
      [:client-subName-policy [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:policy :gcp.foreign.com.google.iam.v1/Policy]]]
      [:client-subRef-policy [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:policy :gcp.foreign.com.google.iam.v1/Policy]]]
      [:project-sub-policy [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string] [:policy :gcp.foreign.com.google.iam.v1/Policy]]]]
   4 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:project :gcp.pubsub.SubscriptionAdmin/project-id]
      [:subscription :non-empty-string]
      [:policy :gcp.foreign.com.google.iam.v1/Policy]]})

(dwim/defdwim ->SubscriptionSetIamPolicy
              {:facade    gcp.pubsub/set-subscription-iam-policy
               :cmd       :gcp.pubsub.SubscriptionAdmin/SubscriptionSetIamPolicy
               :returns   {:schema :gcp.foreign.com.google.iam.v1/Policy}
               :arities   SubscriptionSetIamPolicy-arities
               :normalize (fn [{:keys [cmd client request policy] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SubscriptionSetIamPolicy))
                                (let [resolved-req (or request {:resource (resolve-subscription-ref m)
                                                                :policy   policy})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SubscriptionSetIamPolicy
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionSetIamPolicy [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)]
    (iam/Policy-to-edn (.setIamPolicy client (iam/SetIamPolicyRequest-from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! SubscriptionTestIamPermissions

(def ^:private SubscriptionTestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.SubscriptionAdmin/SubscriptionTestIamPermissions]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]
      [:subName-perms [:catn [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:permissions [:sequential :string]]]]
      [:subRef-perms [:catn [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:permissions [:sequential :string]]]]]
   3 [:altn
      [:client-subName-perms [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionName :gcp.pubsub.v1/SubscriptionName] [:permissions [:sequential :string]]]]
      [:client-subRef-perms [:catn [:client :gcp.pubsub.SubscriptionAdmin/client] [:subscriptionRef :gcp.pubsub.SubscriptionAdmin/subscription-ref] [:permissions [:sequential :string]]]]
      [:project-sub-perms [:catn [:project :gcp.pubsub.SubscriptionAdmin/project-id] [:subscription :non-empty-string] [:permissions [:sequential :string]]]]]
   4 [:catn
      [:client :gcp.pubsub.SubscriptionAdmin/client]
      [:project :gcp.pubsub.SubscriptionAdmin/project-id]
      [:subscription :non-empty-string]
      [:permissions [:sequential :string]]]})

(dwim/defdwim ->SubscriptionTestIamPermissions
              {:facade    gcp.pubsub/test-subscription-iam-permissions
               :cmd       :gcp.pubsub.SubscriptionAdmin/SubscriptionTestIamPermissions
               :returns   {:schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse}
               :arities   SubscriptionTestIamPermissions-arities
               :normalize (fn [{:keys [cmd client request permissions] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SubscriptionTestIamPermissions))
                                (let [resolved-req (or request {:resource    (resolve-subscription-ref m)
                                                                :permissions (vec permissions)})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SubscriptionTestIamPermissions
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionTestIamPermissions [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)]
    (iam/TestIamPermissionsResponse-to-edn
      (.testIamPermissions client (iam/TestIamPermissionsRequest-from-edn request)))))
