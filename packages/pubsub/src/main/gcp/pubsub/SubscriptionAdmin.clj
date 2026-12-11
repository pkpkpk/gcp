(ns gcp.pubsub.SubscriptionAdmin
  (:require
   [clojure.string :as string]
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.global.util :as gu]
   [gcp.pubsub.SubscriptionAdminSettings :as SubscriptionAdminSettings]
   [gcp.pubsub.v1.DeleteSubscriptionRequest :as DeleteSubscriptionRequest]
   [gcp.pubsub.v1.GetSubscriptionRequest :as GetSubscriptionRequest]
   [gcp.pubsub.v1.ListSubscriptionsRequest :as ListSubscriptionsRequest]
   [gcp.pubsub.v1.ProjectName :as ProjectName]
   [gcp.pubsub.v1.PushConfig :as PushConfig]
   [gcp.pubsub.v1.Subscription :as Subscription]
   [gcp.pubsub.v1.SubscriptionName :as SubscriptionName]
   [gcp.pubsub.v1.TopicName :as TopicName]
   [gcp.pubsub.v1.UpdateSubscriptionRequest :as UpdateSubscriptionRequest]
   [malli.core :as m])
  (:import
   (com.google.api.gax.rpc NotFoundException)
   (com.google.cloud.pubsub.v1 SubscriptionAdminClient)))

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
    [:request [:ref :gcp.pubsub.SubscriptionAdmin/DeleteSubscriptionRequest]]]})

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

(defmulti execute! :op)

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

(defmethod execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionList [{:keys [subscriptionAdmin request]}]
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
               :arities   SubscriptionGet-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SubscriptionGet))
                                (let [resolved-req (or request {:subscription (resolve-subscription-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SubscriptionGet
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionGet [{:keys [subscriptionAdmin request]}]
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

(defmethod execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate [{:keys [subscriptionAdmin request]}]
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
               :arities   SubscriptionDelete-arities
               :normalize (fn [{:keys [cmd client request] :as m}]
                            (or (some-> cmd (assoc :op :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete))
                                (let [resolved-req (or request {:subscription (resolve-subscription-ref m)})]
                                  (cond-> {:op      :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete
                                           :request resolved-req}
                                    (some? client) (assoc :subscriptionAdmin client)))))})

(defmethod execute! :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete [{:keys [subscriptionAdmin request]}]
  (let [client (client subscriptionAdmin)]
    (.deleteSubscription client (DeleteSubscriptionRequest/from-edn request))))
