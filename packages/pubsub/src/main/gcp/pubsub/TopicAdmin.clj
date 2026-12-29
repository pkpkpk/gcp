(ns gcp.pubsub.TopicAdmin
  (:require
   [clojure.string :as string]
   [gcp.dwim :as dwim]
   [gcp.foreign.com.google.iam.v1 :as iam]
   [gcp.global :as g]
   [gcp.global.util :as gu]
   [gcp.pubsub.TopicAdminSettings :as TopicAdminSettings]
   [gcp.pubsub.v1.DeleteTopicRequest :as DeleteTopicRequest]
   [gcp.pubsub.v1.DetachSubscriptionRequest :as DetachSubscriptionRequest]
   [gcp.pubsub.v1.DetachSubscriptionResponse :as DetachSubscriptionResponse]
   [gcp.pubsub.v1.GetTopicRequest :as GetTopicRequest]
   [gcp.pubsub.v1.ListTopicSnapshotsRequest :as ListTopicSnapshotsRequest]
   [gcp.pubsub.v1.ListTopicSubscriptionsRequest :as ListTopicSubscriptionsRequest]
   [gcp.pubsub.v1.ListTopicsRequest :as ListTopicsRequest]
   [gcp.pubsub.v1.ProjectName :as ProjectName]
   [gcp.pubsub.v1.PublishRequest :as PublishRequest]
   [gcp.pubsub.v1.PublishResponse :as PublishResponse]
   [gcp.pubsub.v1.PubsubMessage :as PubsubMessage]
   [gcp.pubsub.v1.Subscription :as Subscription]
   [gcp.pubsub.v1.SubscriptionName :as SubscriptionName]
   [gcp.pubsub.v1.Topic :as Topic]
   [gcp.pubsub.v1.TopicName :as TopicName]
   [gcp.pubsub.v1.UpdateTopicRequest :as UpdateTopicRequest]
   [malli.core :as m])
  (:import
   (com.google.api.gax.rpc NotFoundException)
   (com.google.cloud.pubsub.v1 TopicAdminClient)
   (com.google.protobuf FieldMask)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? TopicAdminClient arg)
         arg
         (or (get @*clients arg)
             (let [client (TopicAdminClient/create (TopicAdminSettings/from-edn arg))]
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
  {:gcp.pubsub.TopicAdmin/client
   [:or
    {:gcp/key       :gcp.pubsub.TopicAdmin/client
     :doc           "A TopicAdminClient instance, TopicAdminSettings map/instance, or nil for the default client."
     :error/message "a TopicAdminClient, TopicAdminSettings, or nil for default"}
    (g/instance-schema com.google.cloud.pubsub.v1.TopicAdminClient)
    :gcp.pubsub/TopicAdminSettings]

   :gcp.pubsub.TopicAdmin/project-path
   [:re
    {:doc           "A GCP project resource path in the form 'projects/{project}'."
     :error/message "project resource path ('projects/{project}')"
     :error/example "projects/my-project"}
    #"^projects/[^/]+$"]

   :gcp.pubsub.TopicAdmin/project-id
   [:re
    {:doc           "A GCP project ID (non-empty string without '/')."
     :error/message "project ID"
     :error/example "my-project"}
    #"^[^/]+$"]

   :gcp.pubsub.TopicAdmin/topic-path
   [:re
    {:doc           "A Pub/Sub topic resource path in the form 'projects/{project}/topics/{topic}'."
     :error/message "topic resource path ('projects/{project}/topics/{topic}')"
     :error/example "projects/my-project/topics/my-topic"}
    #"^projects/[^/]+/topics/[^/]+$"]

   :gcp.pubsub.TopicAdmin/topic-shorthand
   [:re
    {:doc           "A Pub/Sub topic shorthand in the form '{project}.{topic}'."
     :error/message "topic shorthand ('{project}.{topic}')"
     :error/example "my-project.my-topic"}
    #"^[^/.]+\.[^/]+$"]

   :gcp.pubsub.TopicAdmin/topic-ref
   [:or
    {:doc           "A Pub/Sub topic reference as 'projects/{project}/topics/{topic}' or '{project}.{topic}'."
     :error/message "topic path ('projects/{project}/topics/{topic}') or '{project}.{topic}'"}
    [:ref :gcp.pubsub.TopicAdmin/topic-path]
    [:ref :gcp.pubsub.TopicAdmin/topic-shorthand]]

   :gcp.pubsub.TopicAdmin/TopicList
   [:map {:closed true :doc "cmd definition for TopicAdminClient.listTopics"}
    [:op {:optional true} [:= :gcp.pubsub.TopicAdmin/TopicList]]
    [:topicAdmin {:optional true} [:ref :gcp.pubsub.TopicAdmin/client]]
    [:request :gcp.pubsub.v1/ListTopicsRequest]]

   :gcp.pubsub.TopicAdmin/GetTopicRequest
   (m/form (gu/assoc :gcp.pubsub.v1/GetTopicRequest :topic [:ref :gcp.pubsub.TopicAdmin/topic-path]))

   :gcp.pubsub.TopicAdmin/TopicGet
   [:map {:closed true :doc "cmd definition for TopicAdminClient.getTopic"}
    [:op {:optional true} [:= :gcp.pubsub.TopicAdmin/TopicGet]]
    [:topicAdmin {:optional true} [:ref :gcp.pubsub.TopicAdmin/client]]
    [:request [:ref :gcp.pubsub.TopicAdmin/GetTopicRequest]]]

   :gcp.pubsub.TopicAdmin/ListTopicSubscriptionsRequest
   (m/form (gu/assoc :gcp.pubsub.v1/ListTopicSubscriptionsRequest :topic [:ref :gcp.pubsub.TopicAdmin/topic-path]))

   :gcp.pubsub.TopicAdmin/TopicListSubscriptions
   [:map {:closed true :doc "cmd definition for TopicAdminClient.listTopicSubscriptions"}
    [:op {:optional true} [:= :gcp.pubsub.TopicAdmin/TopicListSubscriptions]]
    [:topicAdmin {:optional true} [:ref :gcp.pubsub.TopicAdmin/client]]
    [:request [:ref :gcp.pubsub.TopicAdmin/ListTopicSubscriptionsRequest]]]

   :gcp.pubsub.TopicAdmin/TopicCreate
   [:map {:closed true :doc "cmd definition for TopicAdminClient.createTopic"}
    [:op {:optional true} [:= :gcp.pubsub.TopicAdmin/TopicCreate]]
    [:topicAdmin {:optional true} [:ref :gcp.pubsub.TopicAdmin/client]]
    [:request :gcp.pubsub.v1/Topic]]

   :gcp.pubsub.TopicAdmin/DeleteTopicRequest
   (m/form (gu/assoc :gcp.pubsub.v1/DeleteTopicRequest :topic [:ref :gcp.pubsub.TopicAdmin/topic-path]))

   :gcp.pubsub.TopicAdmin/TopicDelete
   [:map {:closed true :doc "cmd definition for TopicAdminClient.deleteTopic"}
    [:op {:optional true} [:= :gcp.pubsub.TopicAdmin/TopicDelete]]
    [:topicAdmin {:optional true} [:ref :gcp.pubsub.TopicAdmin/client]]
    [:request [:ref :gcp.pubsub.TopicAdmin/DeleteTopicRequest]]]

   :gcp.pubsub.TopicAdmin/TopicUpdate
   [:map {:closed true :doc "cmd definition for TopicAdminClient.updateTopic"}
    [:op {:optional true} [:= :gcp.pubsub.TopicAdmin/TopicUpdate]]
    [:topicAdmin {:optional true} [:ref :gcp.pubsub.TopicAdmin/client]]
    [:request {:optional true} :gcp.pubsub.v1/UpdateTopicRequest]
    [:topic {:optional true} :gcp.pubsub.v1/Topic]
    [:updateMask {:optional true}
     [:or (g/instance-schema com.google.protobuf.FieldMask)
      [:sequential {:min 1} :non-empty-string]]]]

   :gcp.pubsub.TopicAdmin/PublishRequest
   (m/form (gu/assoc :gcp.pubsub.v1/PublishRequest :topic [:ref :gcp.pubsub.TopicAdmin/topic-path]))

   :gcp.pubsub.TopicAdmin/TopicPublish
   [:map {:closed true :doc "cmd definition for TopicAdminClient.publish"}
    [:op {:optional true} [:= :gcp.pubsub.TopicAdmin/TopicPublish]]
    [:topicAdmin {:optional true} [:ref :gcp.pubsub.TopicAdmin/client]]
    [:request [:ref :gcp.pubsub.TopicAdmin/PublishRequest]]]

   :gcp.pubsub.TopicAdmin/ListTopicSnapshotsRequest
   (m/form (gu/assoc :gcp.pubsub.v1/ListTopicSnapshotsRequest :topic [:ref :gcp.pubsub.TopicAdmin/topic-path]))

   :gcp.pubsub.TopicAdmin/TopicListSnapshots
   [:map {:closed true :doc "cmd definition for TopicAdminClient.listTopicSnapshots"}
    [:op {:optional true} [:= :gcp.pubsub.TopicAdmin/TopicListSnapshots]]
    [:topicAdmin {:optional true} [:ref :gcp.pubsub.TopicAdmin/client]]
    [:request [:ref :gcp.pubsub.TopicAdmin/ListTopicSnapshotsRequest]]]

   :gcp.pubsub.TopicAdmin/subscription-path
   [:re
    {:doc           "A Pub/Sub subscription resource path in the form 'projects/{project}/subscriptions/{subscription}'."
     :error/message "subscription resource path ('projects/{project}/subscriptions/{subscription}')"
     :error/example "projects/my-project/subscriptions/my-sub"}
    #"^projects/[^/]+/subscriptions/[^/]+$"]

   :gcp.pubsub.TopicAdmin/subscription-shorthand
   [:re
    {:doc           "A Pub/Sub subscription shorthand in the form '{project}.{subscription}'."
     :error/message "subscription shorthand ('{project}.{subscription}')"
     :error/example "my-project.my-sub"}
    #"^[^/.]+\.[^/]+$"]

   :gcp.pubsub.TopicAdmin/subscription-ref
   [:or
    {:doc           "A Pub/Sub subscription reference as 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'."
     :error/message "subscription path ('projects/{project}/subscriptions/{subscription}') or '{project}.{subscription}'"}
    [:ref :gcp.pubsub.TopicAdmin/subscription-path]
    [:ref :gcp.pubsub.TopicAdmin/subscription-shorthand]]

   :gcp.pubsub.TopicAdmin/DetachSubscriptionRequest
   (m/form (gu/assoc :gcp.pubsub.v1/DetachSubscriptionRequest :subscription [:ref :gcp.pubsub.TopicAdmin/subscription-path]))

   :gcp.pubsub.TopicAdmin/SubscriptionDetach
   [:map {:closed true :doc "cmd definition for TopicAdminClient.detachSubscription"}
    [:op {:optional true} [:= :gcp.pubsub.TopicAdmin/SubscriptionDetach]]
    [:topicAdmin {:optional true} [:ref :gcp.pubsub.TopicAdmin/client]]
    [:request [:ref :gcp.pubsub.TopicAdmin/DetachSubscriptionRequest]]]

   :gcp.pubsub.TopicAdmin/TopicGetIamPolicy
   [:map {:closed true :doc "cmd definition for TopicAdminClient.getIamPolicy"}
    [:op {:optional true} [:= :gcp.pubsub.TopicAdmin/TopicGetIamPolicy]]
    [:topicAdmin {:optional true} [:ref :gcp.pubsub.TopicAdmin/client]]
    [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]

   :gcp.pubsub.TopicAdmin/TopicSetIamPolicy
   [:map {:closed true :doc "cmd definition for TopicAdminClient.setIamPolicy"}
    [:op {:optional true} [:= :gcp.pubsub.TopicAdmin/TopicSetIamPolicy]]
    [:topicAdmin {:optional true} [:ref :gcp.pubsub.TopicAdmin/client]]
    [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]

   :gcp.pubsub.TopicAdmin/TopicTestIamPermissions
   [:map {:closed true :doc "cmd definition for TopicAdminClient.testIamPermissions"}
    [:op {:optional true} [:= :gcp.pubsub.TopicAdmin/TopicTestIamPermissions]]
    [:topicAdmin {:optional true} [:ref :gcp.pubsub.TopicAdmin/client]]
    [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]})

(g/include-registry! "gcp.pubsub.TopicAdmin" registry)

#!----------------------------------------------------------------------------------------------------------------------

(defn conform-project-resource-string [project]
  (if (g/valid? :gcp.pubsub.TopicAdmin/project-path project)
    project
    (str "projects/" project)))

(defn conform-topic-resource-string [topic]
  (if (g/valid? :gcp.pubsub.TopicAdmin/topic-path topic)
    topic
    (let [[project topic-id] (string/split topic #"\.")]
      (if topic-id
        (str "projects/" project "/topics/" topic-id)
        (throw (ex-info "Invalid topic string. Must be 'projects/{project}/topics/{topic}' or '{project}.{topic}'" {:topic topic}))))))

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! TopicList

(def ^:private TopicList-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.TopicAdmin/TopicList]]]
      [:request [:catn [:request :gcp.pubsub.v1/ListTopicsRequest]]]
      [:projectName [:catn [:projectName :gcp.pubsub.v1/ProjectName]]]
      [:projectPath [:catn [:project :gcp.pubsub.TopicAdmin/project-path]]]
      [:project [:catn [:project :gcp.pubsub.TopicAdmin/project-id]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.TopicAdmin/client] [:request :gcp.pubsub.v1/ListTopicsRequest]]]
      [:client-projectName [:catn [:client :gcp.pubsub.TopicAdmin/client] [:projectName :gcp.pubsub.v1/ProjectName]]]
      [:client-projectPath [:catn [:client :gcp.pubsub.TopicAdmin/client] [:project :gcp.pubsub.TopicAdmin/project-path]]]
      [:client-project [:catn [:client :gcp.pubsub.TopicAdmin/client] [:project :gcp.pubsub.TopicAdmin/project-id]]]]})

(dwim/defdwim ->TopicList
              {:facade    gcp.pubsub/list-topics
               :cmd       :gcp.pubsub.TopicAdmin/TopicList
               :returns   {:collection :lazy-seq, :schema :gcp.pubsub.v1/Topic}
               :arities   TopicList-arities
               :normalize (fn [{:keys [cmd client project projectName request]}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/TopicList))
                                (let [resolved-req (cond
                                                     request     (update request :project conform-project-resource-string)
                                                     projectName {:project (str (ProjectName/from-edn projectName))}
                                                     :else       {:project (conform-project-resource-string project)})]
                                  (cond-> {:op      :gcp.pubsub.TopicAdmin/TopicList
                                           :request resolved-req}
                                    (some? client) (assoc :topicAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.TopicAdmin/TopicList [{:keys [topicAdmin request]}]
  (let [client (client topicAdmin)
        response (.listTopics client (ListTopicsRequest/from-edn request))]
    (map Topic/to-edn (seq (.iterateAll response)))))

#!----------------------------------------------------------------------------------------------------------------------
#! TopicGet

(def ^:private TopicGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.TopicAdmin/TopicGet]]]
      [:request [:catn [:request :gcp.pubsub.TopicAdmin/GetTopicRequest]]]
      [:topicName [:catn [:topicName :gcp.pubsub.v1/TopicName]]]
      [:topicRef [:catn [:topicRef :gcp.pubsub.TopicAdmin/topic-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.TopicAdmin/client] [:request :gcp.pubsub.TopicAdmin/GetTopicRequest]]]
      [:client-topicName [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicName :gcp.pubsub.v1/TopicName]]]
      [:client-topicRef [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicRef :gcp.pubsub.TopicAdmin/topic-ref]]]
      [:project-topic [:catn [:project :gcp.pubsub.TopicAdmin/project-id] [:topic :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.TopicAdmin/client]
      [:project :gcp.pubsub.TopicAdmin/project-id]
      [:topic :non-empty-string]]})

(defn- resolve-topic-ref
  [{:keys [topicRef topicName project topic]}]
  (cond
    topicName (str (TopicName/from-edn topicName))
    topicRef  (conform-topic-resource-string topicRef)
    :else     (str "projects/" project "/topics/" topic)))

(dwim/defdwim ->TopicGet
              {:facade    gcp.pubsub/get-topic
               :cmd       :gcp.pubsub.TopicAdmin/TopicGet
               :returns   {:schema :gcp.pubsub.v1/Topic, :nullable? true}
               :arities   TopicGet-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/TopicGet))
                                (let [resolved-req (or request {:topic (resolve-topic-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.TopicAdmin/TopicGet
                                           :request resolved-req}
                                    (some? client) (assoc :topicAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.TopicAdmin/TopicGet [{:keys [topicAdmin request]}]
  (let [client (client topicAdmin)]
    (try
      (Topic/to-edn (.getTopic client (GetTopicRequest/from-edn request)))
      (catch NotFoundException _
        nil))))

#!----------------------------------------------------------------------------------------------------------------------
#! TopicListSubscriptions

(def ^:private TopicListSubscriptions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.TopicAdmin/TopicListSubscriptions]]]
      [:request [:catn [:request :gcp.pubsub.TopicAdmin/ListTopicSubscriptionsRequest]]]
      [:topicName [:catn [:topicName :gcp.pubsub.v1/TopicName]]]
      [:topicRef [:catn [:topicRef :gcp.pubsub.TopicAdmin/topic-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.TopicAdmin/client] [:request :gcp.pubsub.TopicAdmin/ListTopicSubscriptionsRequest]]]
      [:client-topicName [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicName :gcp.pubsub.v1/TopicName]]]
      [:client-topicRef [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicRef :gcp.pubsub.TopicAdmin/topic-ref]]]
      [:project-topic [:catn [:project :gcp.pubsub.TopicAdmin/project-id] [:topic :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.TopicAdmin/client]
      [:project :gcp.pubsub.TopicAdmin/project-id]
      [:topic :non-empty-string]]})

(dwim/defdwim ->TopicListSubscriptions
              {:facade    gcp.pubsub/list-topic-subscriptions
               :cmd       :gcp.pubsub.TopicAdmin/TopicListSubscriptions
               :returns   {:collection :lazy-seq, :schema :string, :nullable? true}
               :arities   TopicListSubscriptions-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/TopicListSubscriptions))
                                (let [resolved-req (or request {:topic (resolve-topic-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.TopicAdmin/TopicListSubscriptions
                                           :request resolved-req}
                                    (some? client) (assoc :topicAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.TopicAdmin/TopicListSubscriptions [{:keys [topicAdmin request]}]
  (let [client (client topicAdmin)
        response (.listTopicSubscriptions client (ListTopicSubscriptionsRequest/from-edn request))]
    ;TODO return is seq<string>
    ; (map Subscription/to-edn)
    (seq (.iterateAll response))))

#!----------------------------------------------------------------------------------------------------------------------
#! TopicCreate

(def ^:private TopicCreate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.TopicAdmin/TopicCreate]]]
      [:request [:catn [:request :gcp.pubsub.v1/Topic]]]
      [:topicName [:catn [:topicName :gcp.pubsub.v1/TopicName]]]
      [:topicRef [:catn [:topicRef :gcp.pubsub.TopicAdmin/topic-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.TopicAdmin/client] [:request :gcp.pubsub.v1/Topic]]]
      [:client-topicName [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicName :gcp.pubsub.v1/TopicName]]]
      [:client-topicRef [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicRef :gcp.pubsub.TopicAdmin/topic-ref]]]
      [:project-topic [:catn [:project :gcp.pubsub.TopicAdmin/project-id] [:topic :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.TopicAdmin/client]
      [:project :gcp.pubsub.TopicAdmin/project-id]
      [:topic :non-empty-string]]})

(dwim/defdwim ->TopicCreate
              {:facade    gcp.pubsub/create-topic
               :cmd       :gcp.pubsub.TopicAdmin/TopicCreate
               :returns   {:schema :gcp.pubsub.v1/Topic}
               :arities   TopicCreate-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/TopicCreate))
                                (let [resolved-req (or request {:name (resolve-topic-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.TopicAdmin/TopicCreate
                                           :request resolved-req}
                                    (some? client) (assoc :topicAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.TopicAdmin/TopicCreate [{:keys [topicAdmin request]}]
  (let [client (client topicAdmin)
        response (.createTopic client (Topic/from-edn request))]
    (Topic/to-edn response)))

#!----------------------------------------------------------------------------------------------------------------------
#! TopicDelete

(def ^:private TopicDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.TopicAdmin/TopicDelete]]]
      [:request [:catn [:request :gcp.pubsub.TopicAdmin/DeleteTopicRequest]]]
      [:topicName [:catn [:topicName :gcp.pubsub.v1/TopicName]]]
      [:topicRef [:catn [:topicRef :gcp.pubsub.TopicAdmin/topic-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.TopicAdmin/client] [:request :gcp.pubsub.TopicAdmin/DeleteTopicRequest]]]
      [:client-topicName [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicName :gcp.pubsub.v1/TopicName]]]
      [:client-topicRef [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicRef :gcp.pubsub.TopicAdmin/topic-ref]]]
      [:project-topic [:catn [:project :gcp.pubsub.TopicAdmin/project-id] [:topic :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.TopicAdmin/client]
      [:project :gcp.pubsub.TopicAdmin/project-id]
      [:topic :non-empty-string]]})

(dwim/defdwim ->TopicDelete
              {:facade    gcp.pubsub/delete-topic
               :cmd       :gcp.pubsub.TopicAdmin/TopicDelete
               :returns   {:schema :nil}
               :arities   TopicDelete-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/TopicDelete))
                                (let [resolved-req (or request {:topic (resolve-topic-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.TopicAdmin/TopicDelete
                                           :request resolved-req}
                                    (some? client) (assoc :topicAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.TopicAdmin/TopicDelete [{:keys [topicAdmin request]}]
  (let [client (client topicAdmin)]
    (.deleteTopic client (DeleteTopicRequest/from-edn request))))

#!----------------------------------------------------------------------------------------------------------------------
#! TopicUpdate

(def ^:private TopicUpdate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.TopicAdmin/TopicUpdate]]]
      [:request [:catn [:request :gcp.pubsub.v1/UpdateTopicRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.TopicAdmin/client] [:request :gcp.pubsub.v1/UpdateTopicRequest]]]
      [:topic-mask [:catn [:topic :gcp.pubsub.v1/Topic]
                    [:updateMask [:or (g/instance-schema com.google.protobuf.FieldMask)
                                  [:sequential {:min 1} :non-empty-string]]]]]]
   3 [:catn
      [:client :gcp.pubsub.TopicAdmin/client]
      [:topic :gcp.pubsub.v1/Topic]
      [:updateMask [:or (g/instance-schema com.google.protobuf.FieldMask)
                    [:sequential {:min 1} :non-empty-string]]]]})

(dwim/defdwim ->TopicUpdate
              {:facade    gcp.pubsub/update-topic
               :cmd       :gcp.pubsub.TopicAdmin/TopicUpdate
               :returns   {:schema :gcp.pubsub.v1/Topic}
               :arities   TopicUpdate-arities
               :normalize (fn [{:keys [cmd client request topic updateMask]}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/TopicUpdate))
                                (cond-> {:op :gcp.pubsub.TopicAdmin/TopicUpdate}
                                  (some? client) (assoc :topicAdmin client)
                                  request (assoc :request request)
                                  topic (assoc :topic topic)
                                  updateMask (assoc :updateMask updateMask))))})

(defn- ->field-mask ^FieldMask [mask]
  (if (instance? FieldMask mask)
    mask
    (.build (doto (FieldMask/newBuilder) (.addAllPaths mask)))))

(defmethod g/-execute! :gcp.pubsub.TopicAdmin/TopicUpdate [{:keys [topicAdmin request topic updateMask]}]
  (let [client (client topicAdmin)]
    (Topic/to-edn
      (if updateMask
        (.updateTopic client (Topic/from-edn topic) (->field-mask updateMask))
        (.updateTopic client (UpdateTopicRequest/from-edn (or request {:topic topic})))))))

#!----------------------------------------------------------------------------------------------------------------------
#! TopicPublish

(def ^:private TopicPublish-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.TopicAdmin/TopicPublish]]]
      [:request [:catn [:request :gcp.pubsub.TopicAdmin/PublishRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.TopicAdmin/client] [:request :gcp.pubsub.TopicAdmin/PublishRequest]]]
      [:topicName-messages [:catn [:topicName :gcp.pubsub.v1/TopicName] [:messages [:sequential :gcp.pubsub.v1/PubsubMessage]]]]
      [:topicRef-messages [:catn [:topicRef :gcp.pubsub.TopicAdmin/topic-ref] [:messages [:sequential :gcp.pubsub.v1/PubsubMessage]]]]]
   3 [:altn
      [:client-topicName-messages [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicName :gcp.pubsub.v1/TopicName] [:messages [:sequential :gcp.pubsub.v1/PubsubMessage]]]]
      [:client-topicRef-messages [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicRef :gcp.pubsub.TopicAdmin/topic-ref] [:messages [:sequential :gcp.pubsub.v1/PubsubMessage]]]]
      [:project-topic-messages [:catn [:project :gcp.pubsub.TopicAdmin/project-id] [:topic :non-empty-string] [:messages [:sequential :gcp.pubsub.v1/PubsubMessage]]]]]
   4 [:catn
      [:client :gcp.pubsub.TopicAdmin/client]
      [:project :gcp.pubsub.TopicAdmin/project-id]
      [:topic :non-empty-string]
      [:messages [:sequential :gcp.pubsub.v1/PubsubMessage]]]})

(dwim/defdwim ->TopicPublish
              {:facade    gcp.pubsub/publish
               :cmd       :gcp.pubsub.TopicAdmin/TopicPublish
               :returns   {:schema :gcp.pubsub.v1/PublishResponse}
               :arities   TopicPublish-arities
               :normalize (fn [{:keys [cmd client request messages] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/TopicPublish))
                                (let [resolved-req (or request {:topic    (resolve-topic-ref m)
                                                                :messages (vec messages)})]
                                  (cond-> {:op      :gcp.pubsub.TopicAdmin/TopicPublish
                                           :request resolved-req}
                                    (some? client) (assoc :topicAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.TopicAdmin/TopicPublish [{:keys [topicAdmin request]}]
  (let [client (client topicAdmin)]
    (PublishResponse/to-edn (.publish client (PublishRequest/from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! TopicListSnapshots

(def ^:private TopicListSnapshots-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.TopicAdmin/TopicListSnapshots]]]
      [:request [:catn [:request :gcp.pubsub.TopicAdmin/ListTopicSnapshotsRequest]]]
      [:topicName [:catn [:topicName :gcp.pubsub.v1/TopicName]]]
      [:topicRef [:catn [:topicRef :gcp.pubsub.TopicAdmin/topic-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.TopicAdmin/client] [:request :gcp.pubsub.TopicAdmin/ListTopicSnapshotsRequest]]]
      [:client-topicName [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicName :gcp.pubsub.v1/TopicName]]]
      [:client-topicRef [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicRef :gcp.pubsub.TopicAdmin/topic-ref]]]
      [:project-topic [:catn [:project :gcp.pubsub.TopicAdmin/project-id] [:topic :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.TopicAdmin/client]
      [:project :gcp.pubsub.TopicAdmin/project-id]
      [:topic :non-empty-string]]})

(dwim/defdwim ->TopicListSnapshots
              {:facade    gcp.pubsub/list-topic-snapshots
               :cmd       :gcp.pubsub.TopicAdmin/TopicListSnapshots
               :returns   {:collection :lazy-seq, :schema :string, :nullable? true}
               :arities   TopicListSnapshots-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/TopicListSnapshots))
                                (let [resolved-req (or request {:topic (resolve-topic-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.TopicAdmin/TopicListSnapshots
                                           :request resolved-req}
                                    (some? client) (assoc :topicAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.TopicAdmin/TopicListSnapshots [{:keys [topicAdmin request]}]
  (let [client (client topicAdmin)
        response (.listTopicSnapshots client (ListTopicSnapshotsRequest/from-edn request))]
    (seq (.iterateAll response))))

#!----------------------------------------------------------------------------------------------------------------------
#! SubscriptionDetach

(defn- conform-subscription-resource-string [subscription]
  (if (g/valid? :gcp.pubsub.TopicAdmin/subscription-path subscription)
    subscription
    (let [[project subscription-id] (string/split subscription #"\.")]
      (if subscription-id
        (str "projects/" project "/subscriptions/" subscription-id)
        (throw (ex-info "Invalid subscription string. Must be 'projects/{project}/subscriptions/{subscription}' or '{project}.{subscription}'" {:subscription subscription}))))))

(defn- resolve-subscription-ref
  [{:keys [subscriptionRef subscriptionName project subscription]}]
  (cond
    subscriptionName (str (SubscriptionName/from-edn subscriptionName))
    subscriptionRef  (conform-subscription-resource-string subscriptionRef)
    :else            (str "projects/" project "/subscriptions/" subscription)))

(def ^:private SubscriptionDetach-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.TopicAdmin/SubscriptionDetach]]]
      [:request [:catn [:request :gcp.pubsub.TopicAdmin/DetachSubscriptionRequest]]]
      [:subscriptionName [:catn [:subscriptionName :gcp.pubsub.v1/SubscriptionName]]]
      [:subscriptionRef [:catn [:subscriptionRef :gcp.pubsub.TopicAdmin/subscription-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.TopicAdmin/client] [:request :gcp.pubsub.TopicAdmin/DetachSubscriptionRequest]]]
      [:client-subscriptionName [:catn [:client :gcp.pubsub.TopicAdmin/client] [:subscriptionName :gcp.pubsub.v1/SubscriptionName]]]
      [:client-subscriptionRef [:catn [:client :gcp.pubsub.TopicAdmin/client] [:subscriptionRef :gcp.pubsub.TopicAdmin/subscription-ref]]]
      [:project-subscription [:catn [:project :gcp.pubsub.TopicAdmin/project-id] [:subscription :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.TopicAdmin/client]
      [:project :gcp.pubsub.TopicAdmin/project-id]
      [:subscription :non-empty-string]]})

(dwim/defdwim ->SubscriptionDetach
              {:facade    gcp.pubsub/detach-subscription
               :cmd       :gcp.pubsub.TopicAdmin/SubscriptionDetach
               :returns   {:schema :gcp.pubsub.v1/DetachSubscriptionResponse}
               :arities   SubscriptionDetach-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/SubscriptionDetach))
                                (let [resolved-req (or request {:subscription (resolve-subscription-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.TopicAdmin/SubscriptionDetach
                                           :request resolved-req}
                                    (some? client) (assoc :topicAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.TopicAdmin/SubscriptionDetach [{:keys [topicAdmin request]}]
  (let [client (client topicAdmin)]
    (DetachSubscriptionResponse/to-edn (.detachSubscription client (DetachSubscriptionRequest/from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! TopicGetIamPolicy

(def ^:private TopicGetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.TopicAdmin/TopicGetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:topicName [:catn [:topicName :gcp.pubsub.v1/TopicName]]]
      [:topicRef [:catn [:topicRef :gcp.pubsub.TopicAdmin/topic-ref]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.TopicAdmin/client] [:request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest]]]
      [:client-topicName [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicName :gcp.pubsub.v1/TopicName]]]
      [:client-topicRef [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicRef :gcp.pubsub.TopicAdmin/topic-ref]]]
      [:project-topic [:catn [:project :gcp.pubsub.TopicAdmin/project-id] [:topic :non-empty-string]]]]
   3 [:catn
      [:client :gcp.pubsub.TopicAdmin/client]
      [:project :gcp.pubsub.TopicAdmin/project-id]
      [:topic :non-empty-string]]})

(dwim/defdwim ->TopicGetIamPolicy
              {:facade    gcp.pubsub/get-topic-iam-policy
               :cmd       :gcp.pubsub.TopicAdmin/TopicGetIamPolicy
               :returns   {:schema :gcp.foreign.com.google.iam.v1/Policy}
               :arities   TopicGetIamPolicy-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/TopicGetIamPolicy))
                                (let [resolved-req (or request {:resource (resolve-topic-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.TopicAdmin/TopicGetIamPolicy
                                           :request resolved-req}
                                    (some? client) (assoc :topicAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.TopicAdmin/TopicGetIamPolicy [{:keys [topicAdmin request]}]
  (let [client (client topicAdmin)]
    (iam/Policy-to-edn (.getIamPolicy client (iam/GetIamPolicyRequest-from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! TopicSetIamPolicy

(def ^:private TopicSetIamPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.TopicAdmin/TopicSetIamPolicy]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.TopicAdmin/client] [:request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest]]]
      [:topicName-policy [:catn [:topicName :gcp.pubsub.v1/TopicName] [:policy :gcp.foreign.com.google.iam.v1/Policy]]]
      [:topicRef-policy [:catn [:topicRef :gcp.pubsub.TopicAdmin/topic-ref] [:policy :gcp.foreign.com.google.iam.v1/Policy]]]]
   3 [:altn
      [:client-topicName-policy [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicName :gcp.pubsub.v1/TopicName] [:policy :gcp.foreign.com.google.iam.v1/Policy]]]
      [:client-topicRef-policy [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicRef :gcp.pubsub.TopicAdmin/topic-ref] [:policy :gcp.foreign.com.google.iam.v1/Policy]]]
      [:project-topic-policy [:catn [:project :gcp.pubsub.TopicAdmin/project-id] [:topic :non-empty-string] [:policy :gcp.foreign.com.google.iam.v1/Policy]]]]
   4 [:catn
      [:client :gcp.pubsub.TopicAdmin/client]
      [:project :gcp.pubsub.TopicAdmin/project-id]
      [:topic :non-empty-string]
      [:policy :gcp.foreign.com.google.iam.v1/Policy]]})

(dwim/defdwim ->TopicSetIamPolicy
              {:facade    gcp.pubsub/set-topic-iam-policy
               :cmd       :gcp.pubsub.TopicAdmin/TopicSetIamPolicy
               :returns   {:schema :gcp.foreign.com.google.iam.v1/Policy}
               :arities   TopicSetIamPolicy-arities
               :normalize (fn [{:keys [cmd client request policy] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/TopicSetIamPolicy))
                                (let [resolved-req (or request {:resource (resolve-topic-ref m)
                                                                :policy   policy})]
                                  (cond-> {:op      :gcp.pubsub.TopicAdmin/TopicSetIamPolicy
                                           :request resolved-req}
                                    (some? client) (assoc :topicAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.TopicAdmin/TopicSetIamPolicy [{:keys [topicAdmin request]}]
  (let [client (client topicAdmin)]
    (iam/Policy-to-edn (.setIamPolicy client (iam/SetIamPolicyRequest-from-edn request)))))

#!----------------------------------------------------------------------------------------------------------------------
#! TopicTestIamPermissions

(def ^:private TopicTestIamPermissions-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.pubsub.TopicAdmin/TopicTestIamPermissions]]]
      [:request [:catn [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.pubsub.TopicAdmin/client] [:request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest]]]
      [:topicName-perms [:catn [:topicName :gcp.pubsub.v1/TopicName] [:permissions [:sequential :string]]]]
      [:topicRef-perms [:catn [:topicRef :gcp.pubsub.TopicAdmin/topic-ref] [:permissions [:sequential :string]]]]]
   3 [:altn
      [:client-topicName-perms [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicName :gcp.pubsub.v1/TopicName] [:permissions [:sequential :string]]]]
      [:client-topicRef-perms [:catn [:client :gcp.pubsub.TopicAdmin/client] [:topicRef :gcp.pubsub.TopicAdmin/topic-ref] [:permissions [:sequential :string]]]]
      [:project-topic-perms [:catn [:project :gcp.pubsub.TopicAdmin/project-id] [:topic :non-empty-string] [:permissions [:sequential :string]]]]]
   4 [:catn
      [:client :gcp.pubsub.TopicAdmin/client]
      [:project :gcp.pubsub.TopicAdmin/project-id]
      [:topic :non-empty-string]
      [:permissions [:sequential :string]]]})

(dwim/defdwim ->TopicTestIamPermissions
              {:facade    gcp.pubsub/test-topic-iam-permissions
               :cmd       :gcp.pubsub.TopicAdmin/TopicTestIamPermissions
               :returns   {:schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse}
               :arities   TopicTestIamPermissions-arities
               :normalize (fn [{:keys [cmd client request permissions] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/TopicTestIamPermissions))
                                (let [resolved-req (or request {:resource    (resolve-topic-ref m)
                                                                :permissions (vec permissions)})]
                                  (cond-> {:op      :gcp.pubsub.TopicAdmin/TopicTestIamPermissions
                                           :request resolved-req}
                                    (some? client) (assoc :topicAdmin client)))))})

(defmethod g/-execute! :gcp.pubsub.TopicAdmin/TopicTestIamPermissions [{:keys [topicAdmin request]}]
  (let [client (client topicAdmin)]
    (iam/TestIamPermissionsResponse-to-edn
      (.testIamPermissions client (iam/TestIamPermissionsRequest-from-edn request)))))
