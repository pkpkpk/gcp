(ns gcp.pubsub.TopicAdmin
  (:require
   [clojure.string :as string]
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.global.util :as gu]
   [gcp.pubsub.TopicAdminSettings :as TopicAdminSettings]
   [gcp.pubsub.v1.DeleteTopicRequest :as DeleteTopicRequest]
   [gcp.pubsub.v1.GetTopicRequest :as GetTopicRequest]
   [gcp.pubsub.v1.ListTopicSubscriptionsRequest :as ListTopicSubscriptionsRequest]
   [gcp.pubsub.v1.ListTopicsRequest :as ListTopicsRequest]
   [gcp.pubsub.v1.ProjectName :as ProjectName]
   [gcp.pubsub.v1.Subscription :as Subscription]
   [gcp.pubsub.v1.Topic :as Topic]
   [gcp.pubsub.v1.TopicName :as TopicName]
   [malli.core :as m])
  (:import
   (com.google.api.gax.rpc NotFoundException)
   (com.google.cloud.pubsub.v1 TopicAdminClient)))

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
    [:request [:ref :gcp.pubsub.TopicAdmin/DeleteTopicRequest]]]})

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

(defmulti execute! :op)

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

(defmethod execute! :gcp.pubsub.TopicAdmin/TopicList [{:keys [topicAdmin request]}]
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
               :arities   TopicGet-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/TopicGet))
                                (let [resolved-req (or request {:topic (resolve-topic-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.TopicAdmin/TopicGet
                                           :request resolved-req}
                                    (some? client) (assoc :topicAdmin client)))))})

(defmethod execute! :gcp.pubsub.TopicAdmin/TopicGet [{:keys [topicAdmin request]}]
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
               :arities   TopicListSubscriptions-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/TopicListSubscriptions))
                                (let [resolved-req (or request {:topic (resolve-topic-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.TopicAdmin/TopicListSubscriptions
                                           :request resolved-req}
                                    (some? client) (assoc :topicAdmin client)))))})

(defmethod execute! :gcp.pubsub.TopicAdmin/TopicListSubscriptions [{:keys [topicAdmin request]}]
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
               :arities   TopicCreate-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/TopicCreate))
                                (let [resolved-req (or request {:name (resolve-topic-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.TopicAdmin/TopicCreate
                                           :request resolved-req}
                                    (some? client) (assoc :topicAdmin client)))))})

(defmethod execute! :gcp.pubsub.TopicAdmin/TopicCreate [{:keys [topicAdmin request]}]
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
               :arities   TopicDelete-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.TopicAdmin/TopicDelete))
                                (let [resolved-req (or request {:topic (resolve-topic-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.TopicAdmin/TopicDelete
                                           :request resolved-req}
                                    (some? client) (assoc :topicAdmin client)))))})

(defmethod execute! :gcp.pubsub.TopicAdmin/TopicDelete [{:keys [topicAdmin request]}]
  (let [client (client topicAdmin)]
    (.deleteTopic client (DeleteTopicRequest/from-edn request))))
