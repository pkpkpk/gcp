(ns gcp.pubsub.tests.dwim-tests
  (:require
   [clojure.string :as string]
   [clojure.test :refer :all]
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.pubsub]
   [gcp.pubsub.Publisher :as Publisher]
   [gcp.pubsub.SchemaService :as SchemaService]
   [gcp.pubsub.SchemaServiceSettings :as SchemaServiceSettings]
   [gcp.pubsub.SubscriptionAdmin :as SubscriptionAdmin]
   [gcp.pubsub.SubscriptionAdminSettings :as SubscriptionAdminSettings]
   [gcp.pubsub.TopicAdmin :as TopicAdmin]
   [gcp.pubsub.TopicAdminSettings :as TopicAdminSettings]
   [gcp.pubsub.aux.subscriber :as subscriber]
   [gcp.pubsub.v1.HedgingSettings :as HedgingSettings])
  (:import
   (clojure.lang ExceptionInfo)
   (com.google.cloud.pubsub.v1 HedgingSettings SchemaServiceSettings SubscriptionAdminSettings TopicAdminSettings)
   (java.time Duration)))

(def ^:private expected-topic-ops
  #{:gcp.pubsub.TopicAdmin/TopicList
    :gcp.pubsub.TopicAdmin/TopicGet
    :gcp.pubsub.TopicAdmin/TopicListSubscriptions
    :gcp.pubsub.TopicAdmin/TopicListSnapshots
    :gcp.pubsub.TopicAdmin/TopicCreate
    :gcp.pubsub.TopicAdmin/TopicUpdate
    :gcp.pubsub.TopicAdmin/TopicDelete
    :gcp.pubsub.TopicAdmin/TopicPublish
    :gcp.pubsub.TopicAdmin/SubscriptionDetach
    :gcp.pubsub.TopicAdmin/TopicGetIamPolicy
    :gcp.pubsub.TopicAdmin/TopicSetIamPolicy
    :gcp.pubsub.TopicAdmin/TopicTestIamPermissions})

(def ^:private expected-subscription-ops
  #{:gcp.pubsub.SubscriptionAdmin/SubscriptionList
    :gcp.pubsub.SubscriptionAdmin/SubscriptionGet
    :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate
    :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate
    :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete
    :gcp.pubsub.SubscriptionAdmin/SubscriptionPull
    :gcp.pubsub.SubscriptionAdmin/SubscriptionAcknowledge
    :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyAckDeadline
    :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyPushConfig
    :gcp.pubsub.SubscriptionAdmin/SnapshotList
    :gcp.pubsub.SubscriptionAdmin/SnapshotGet
    :gcp.pubsub.SubscriptionAdmin/SnapshotCreate
    :gcp.pubsub.SubscriptionAdmin/SnapshotUpdate
    :gcp.pubsub.SubscriptionAdmin/SnapshotDelete
    :gcp.pubsub.SubscriptionAdmin/SubscriptionSeek
    :gcp.pubsub.SubscriptionAdmin/SubscriptionGetIamPolicy
    :gcp.pubsub.SubscriptionAdmin/SubscriptionSetIamPolicy
    :gcp.pubsub.SubscriptionAdmin/SubscriptionTestIamPermissions})

(def ^:private expected-schema-ops
  #{:gcp.pubsub.SchemaService/SchemaList
    :gcp.pubsub.SchemaService/SchemaGet
    :gcp.pubsub.SchemaService/SchemaCreate
    :gcp.pubsub.SchemaService/SchemaDelete
    :gcp.pubsub.SchemaService/SchemaListRevisions
    :gcp.pubsub.SchemaService/SchemaCommit
    :gcp.pubsub.SchemaService/SchemaRollback
    :gcp.pubsub.SchemaService/SchemaDeleteRevision
    :gcp.pubsub.SchemaService/SchemaValidate
    :gcp.pubsub.SchemaService/MessageValidate
    :gcp.pubsub.SchemaService/SchemaGetIamPolicy
    :gcp.pubsub.SchemaService/SchemaSetIamPolicy
    :gcp.pubsub.SchemaService/SchemaTestIamPermissions})

(deftest discover-commands-test
  (testing "TopicAdmin, SubscriptionAdmin, and SchemaService expose all expected dwim commands and facades"
    (let [topic-cmds  (dwim/discover-commands 'gcp.pubsub.TopicAdmin)
          sub-cmds    (dwim/discover-commands 'gcp.pubsub.SubscriptionAdmin)
          schema-cmds (dwim/discover-commands 'gcp.pubsub.SchemaService)]
      (is (= expected-topic-ops (set (keys topic-cmds))))
      (is (= expected-subscription-ops (set (keys sub-cmds))))
      (is (= expected-schema-ops (set (keys schema-cmds))))
      (doseq [[_ cmd] (merge topic-cmds sub-cmds schema-cmds)]
        (is (var? (resolve (:facade cmd)))
            (str "Expected facade var to resolve: " (:facade cmd)))
        (is (var? (resolve (:impl cmd)))
            (str "Expected impl var to resolve: " (:impl cmd)))))))

(deftest settings-custom-namespaces-test
  (testing "SubscriptionAdminSettings, TopicAdminSettings, and SchemaServiceSettings register schemas and build settings"
    (is (some? (g/get-schema :gcp.pubsub/SubscriptionAdminSettings)))
    (is (some? (g/get-schema :gcp.pubsub/TopicAdminSettings)))
    (is (some? (g/get-schema :gcp.pubsub/SchemaServiceSettings)))
    (is (g/valid? :gcp.pubsub/SubscriptionAdminSettings nil))
    (is (g/valid? :gcp.pubsub/SubscriptionAdminSettings {}))
    (is (g/valid? :gcp.pubsub/TopicAdminSettings nil))
    (is (g/valid? :gcp.pubsub/TopicAdminSettings {}))
    (is (g/valid? :gcp.pubsub/SchemaServiceSettings nil))
    (is (g/valid? :gcp.pubsub/SchemaServiceSettings {}))
    (let [s-settings (SubscriptionAdminSettings/from-edn {})
          t-settings (TopicAdminSettings/from-edn {})
          sc-settings (SchemaServiceSettings/from-edn {})]
      (is (instance? SubscriptionAdminSettings s-settings))
      (is (instance? TopicAdminSettings t-settings))
      (is (instance? SchemaServiceSettings sc-settings))
      (is (g/valid? :gcp.pubsub/SubscriptionAdminSettings s-settings))
      (is (g/valid? :gcp.pubsub/TopicAdminSettings t-settings))
      (is (g/valid? :gcp.pubsub/SchemaServiceSettings sc-settings))
      (is (identical? s-settings (SubscriptionAdminSettings/from-edn s-settings)))
      (is (identical? t-settings (TopicAdminSettings/from-edn t-settings)))
      (is (identical? sc-settings (SchemaServiceSettings/from-edn sc-settings))))))

(deftest topic-admin-dwim-test
  (let [settings {}]
    (testing "->TopicList"
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicList :request {:project "projects/my-proj"}}
             (TopicAdmin/->TopicList ["my-proj"])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicList :request {:project "projects/my-proj"}}
             (TopicAdmin/->TopicList ["projects/my-proj"])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicList :request {:project "projects/my-proj"}}
             (TopicAdmin/->TopicList [{:project "my-proj"}])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicList :request {:project "projects/my-proj" :pageSize 10}}
             (TopicAdmin/->TopicList [{:project "my-proj" :pageSize 10}])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicList :topicAdmin settings :request {:project "projects/my-proj"}}
             (TopicAdmin/->TopicList [settings "my-proj"])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicList :request {:project "projects/my-proj"}}
             (TopicAdmin/->TopicList [{:op :gcp.pubsub.TopicAdmin/TopicList :request {:project "projects/my-proj"}}]))))

    (testing "->TopicGet"
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicGet :request {:topic "projects/p/topics/t"}}
             (TopicAdmin/->TopicGet ["projects/p/topics/t"])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicGet :request {:topic "projects/p/topics/t"}}
             (TopicAdmin/->TopicGet ["p.t"])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicGet :request {:topic "projects/p/topics/t"}}
             (TopicAdmin/->TopicGet [{:project "p" :topic "t"}])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicGet :request {:topic "projects/p/topics/t"}}
             (TopicAdmin/->TopicGet ["p" "t"])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicGet :topicAdmin settings :request {:topic "projects/p/topics/t"}}
             (TopicAdmin/->TopicGet [settings "p" "t"])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicGet :request {:topic "projects/p/topics/t"}}
             (TopicAdmin/->TopicGet [{:topic "projects/p/topics/t"}]))))

    (testing "->TopicListSubscriptions"
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicListSubscriptions :request {:topic "projects/p/topics/t"}}
             (TopicAdmin/->TopicListSubscriptions ["p.t"])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicListSubscriptions :request {:topic "projects/p/topics/t"}}
             (TopicAdmin/->TopicListSubscriptions [{:project "p" :topic "t"}])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicListSubscriptions :request {:topic "projects/p/topics/t" :pageSize 25}}
             (TopicAdmin/->TopicListSubscriptions [{:topic "projects/p/topics/t" :pageSize 25}])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicListSubscriptions :topicAdmin settings :request {:topic "projects/p/topics/t"}}
             (TopicAdmin/->TopicListSubscriptions [settings "p" "t"]))))

    (testing "->TopicCreate"
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicCreate :request {:name "projects/p/topics/t"}}
             (TopicAdmin/->TopicCreate ["projects/p/topics/t"])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicCreate :request {:name "projects/p/topics/t"}}
             (TopicAdmin/->TopicCreate [{:project "p" :topic "t"}])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicCreate :request {:name "projects/p/topics/t"}}
             (TopicAdmin/->TopicCreate ["p" "t"])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicCreate :topicAdmin settings :request {:name "projects/p/topics/t"}}
             (TopicAdmin/->TopicCreate [settings {:name "projects/p/topics/t"}]))))

    (testing "->TopicDelete"
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicDelete :request {:topic "projects/p/topics/t"}}
             (TopicAdmin/->TopicDelete ["p.t"])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicDelete :request {:topic "projects/p/topics/t"}}
             (TopicAdmin/->TopicDelete [{:project "p" :topic "t"}])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicDelete :request {:topic "projects/p/topics/t"}}
             (TopicAdmin/->TopicDelete [{:topic "projects/p/topics/t"}])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicDelete :topicAdmin settings :request {:topic "projects/p/topics/t"}}
             (TopicAdmin/->TopicDelete [settings "p" "t"]))))

    (testing "->TopicUpdate"
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicUpdate :topic {:name "projects/p/topics/t"}}
             (TopicAdmin/->TopicUpdate [{:topic {:name "projects/p/topics/t"}}])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicUpdate
              :topic {:name "projects/p/topics/t" :labels {:env "dev"}}
              :updateMask ["labels"]}
             (TopicAdmin/->TopicUpdate [{:name "projects/p/topics/t" :labels {:env "dev"}} ["labels"]])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicUpdate
              :topicAdmin settings
              :topic {:name "projects/p/topics/t" :labels {:env "dev"}}
              :updateMask ["labels"]}
             (TopicAdmin/->TopicUpdate [settings {:name "projects/p/topics/t" :labels {:env "dev"}} ["labels"]]))))

    (testing "->TopicPublish"
      (let [msgs [{:attributes {:k "v"}}]]
        (is (= {:op :gcp.pubsub.TopicAdmin/TopicPublish
                :request {:topic "projects/p/topics/t" :messages msgs}}
               (TopicAdmin/->TopicPublish ["p.t" msgs])))
        (is (= {:op :gcp.pubsub.TopicAdmin/TopicPublish
                :request {:topic "projects/p/topics/t" :messages msgs}}
               (TopicAdmin/->TopicPublish [{:project "p" :topic "t"} msgs])))
        (is (= {:op :gcp.pubsub.TopicAdmin/TopicPublish
                :topicAdmin settings
                :request {:topic "projects/p/topics/t" :messages msgs}}
               (TopicAdmin/->TopicPublish [settings "p" "t" msgs])))))

    (testing "->TopicListSnapshots"
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicListSnapshots :request {:topic "projects/p/topics/t"}}
             (TopicAdmin/->TopicListSnapshots ["p.t"])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicListSnapshots
              :topicAdmin settings
              :request {:topic "projects/p/topics/t"}}
             (TopicAdmin/->TopicListSnapshots [settings "p" "t"]))))

    (testing "->SubscriptionDetach"
      (is (= {:op :gcp.pubsub.TopicAdmin/SubscriptionDetach :request {:subscription "projects/p/subscriptions/s"}}
             (TopicAdmin/->SubscriptionDetach ["p.s"])))
      (is (= {:op :gcp.pubsub.TopicAdmin/SubscriptionDetach
              :topicAdmin settings
              :request {:subscription "projects/p/subscriptions/s"}}
             (TopicAdmin/->SubscriptionDetach [settings "p" "s"]))))

    (testing "->TopicGetIamPolicy / ->TopicSetIamPolicy / ->TopicTestIamPermissions"
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicGetIamPolicy :request {:resource "projects/p/topics/t"}}
             (TopicAdmin/->TopicGetIamPolicy ["p.t"])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicGetIamPolicy
              :topicAdmin settings
              :request {:resource "projects/p/topics/t"}}
             (TopicAdmin/->TopicGetIamPolicy [settings "p" "t"])))
      (let [policy {:version 1 :etag (.getBytes "etag" "UTF-8")}]
        (is (= {:op :gcp.pubsub.TopicAdmin/TopicSetIamPolicy
                :request {:resource "projects/p/topics/t" :policy policy}}
               (TopicAdmin/->TopicSetIamPolicy ["p.t" policy])))
        (is (= {:op :gcp.pubsub.TopicAdmin/TopicSetIamPolicy
                :topicAdmin settings
                :request {:resource "projects/p/topics/t" :policy policy}}
               (TopicAdmin/->TopicSetIamPolicy [settings "p" "t" policy]))))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicTestIamPermissions
              :request {:resource "projects/p/topics/t" :permissions ["pubsub.topics.get"]}}
             (TopicAdmin/->TopicTestIamPermissions ["p.t" ["pubsub.topics.get"]])))
      (is (= {:op :gcp.pubsub.TopicAdmin/TopicTestIamPermissions
              :topicAdmin settings
              :request {:resource "projects/p/topics/t" :permissions ["pubsub.topics.get"]}}
             (TopicAdmin/->TopicTestIamPermissions [settings "p" "t" ["pubsub.topics.get"]]))))))

(deftest subscription-admin-dwim-test
  (let [settings {}]
    (testing "->SubscriptionList"
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionList :request {:project "projects/my-proj"}}
             (SubscriptionAdmin/->SubscriptionList ["my-proj"])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionList :request {:project "projects/my-proj" :pageSize 15}}
             (SubscriptionAdmin/->SubscriptionList [{:project "my-proj" :pageSize 15}])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionList :subscriptionAdmin settings :request {:project "projects/my-proj"}}
             (SubscriptionAdmin/->SubscriptionList [settings "projects/my-proj"]))))

    (testing "->SubscriptionGet"
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionGet :request {:subscription "projects/p/subscriptions/s"}}
             (SubscriptionAdmin/->SubscriptionGet ["projects/p/subscriptions/s"])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionGet :request {:subscription "projects/p/subscriptions/s"}}
             (SubscriptionAdmin/->SubscriptionGet ["p.s"])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionGet :request {:subscription "projects/p/subscriptions/s"}}
             (SubscriptionAdmin/->SubscriptionGet [{:project "p" :subscription "s"}])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionGet :request {:subscription "projects/p/subscriptions/s"}}
             (SubscriptionAdmin/->SubscriptionGet [{:subscription "projects/p/subscriptions/s"}])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionGet :subscriptionAdmin settings :request {:subscription "projects/p/subscriptions/s"}}
             (SubscriptionAdmin/->SubscriptionGet [settings "p" "s"]))))

    (testing "->SubscriptionCreate"
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate
              :request {:name "projects/p/subscriptions/s" :topic "projects/p/topics/t"}}
             (SubscriptionAdmin/->SubscriptionCreate ["p.s" "p.t"])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate
              :request {:name "projects/p/subscriptions/s" :topic "projects/p/topics/t"}}
             (SubscriptionAdmin/->SubscriptionCreate ["p" "s" "t"])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate
              :subscriptionAdmin settings
              :request {:name "projects/p/subscriptions/s" :topic "projects/p/topics/t"}}
             (SubscriptionAdmin/->SubscriptionCreate [settings "p" "s" "t"])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate
              :request {:name "projects/p/subscriptions/s"
                        :topic "projects/p/topics/t"
                        :pushConfig {:pushEndpoint "https://example.com/hook"}
                        :ackDeadlineSeconds 30}}
             (SubscriptionAdmin/->SubscriptionCreate ["p" "s" "t" {:pushEndpoint "https://example.com/hook"} 30])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate
              :subscriptionAdmin settings
              :request {:name "projects/p/subscriptions/s"
                        :topic "projects/p/topics/t"
                        :pushConfig {:pushEndpoint "https://example.com/hook"}
                        :ackDeadlineSeconds 30}}
             (SubscriptionAdmin/->SubscriptionCreate [settings "p" "s" "t" {:pushEndpoint "https://example.com/hook"} 30]))))

    (testing "->SubscriptionDelete"
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete :request {:subscription "projects/p/subscriptions/s"}}
             (SubscriptionAdmin/->SubscriptionDelete ["p.s"])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete :request {:subscription "projects/p/subscriptions/s"}}
             (SubscriptionAdmin/->SubscriptionDelete [{:project "p" :subscription "s"}])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete :request {:subscription "projects/p/subscriptions/s"}}
             (SubscriptionAdmin/->SubscriptionDelete [{:subscription "projects/p/subscriptions/s"}])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete :subscriptionAdmin settings :request {:subscription "projects/p/subscriptions/s"}}
             (SubscriptionAdmin/->SubscriptionDelete [settings "p" "s"]))))

    (testing "->SubscriptionUpdate"
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate
              :subscription {:name "projects/p/subscriptions/s" :topic "projects/p/topics/t"}}
             (SubscriptionAdmin/->SubscriptionUpdate [{:subscription {:name "projects/p/subscriptions/s" :topic "projects/p/topics/t"}}])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate
              :subscription {:name "projects/p/subscriptions/s" :topic "projects/p/topics/t" :ackDeadlineSeconds 20}
              :updateMask ["ack_deadline_seconds"]}
             (SubscriptionAdmin/->SubscriptionUpdate [{:name "projects/p/subscriptions/s" :topic "projects/p/topics/t" :ackDeadlineSeconds 20} ["ack_deadline_seconds"]])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionUpdate
              :subscriptionAdmin settings
              :subscription {:name "projects/p/subscriptions/s" :topic "projects/p/topics/t" :ackDeadlineSeconds 20}
              :updateMask ["ack_deadline_seconds"]}
             (SubscriptionAdmin/->SubscriptionUpdate [settings {:name "projects/p/subscriptions/s" :topic "projects/p/topics/t" :ackDeadlineSeconds 20} ["ack_deadline_seconds"]]))))

    (testing "->SubscriptionPull / ->SubscriptionAcknowledge / ->SubscriptionModifyAckDeadline / ->SubscriptionModifyPushConfig"
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionPull
              :request {:subscription "projects/p/subscriptions/s" :maxMessages 10}}
             (SubscriptionAdmin/->SubscriptionPull ["p.s" 10])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionPull
              :subscriptionAdmin settings
              :request {:subscription "projects/p/subscriptions/s" :maxMessages 5}
              :returnImmediately true}
             (SubscriptionAdmin/->SubscriptionPull [settings "p" "s" true 5])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionAcknowledge
              :request {:subscription "projects/p/subscriptions/s" :ackIds ["a1"]}}
             (SubscriptionAdmin/->SubscriptionAcknowledge ["p.s" ["a1"]])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyAckDeadline
              :request {:subscription "projects/p/subscriptions/s" :ackIds ["a1"] :ackDeadlineSeconds 30}}
             (SubscriptionAdmin/->SubscriptionModifyAckDeadline ["p.s" ["a1"] 30])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionModifyPushConfig
              :request {:subscription "projects/p/subscriptions/s" :pushConfig {:pushEndpoint "https://example.com/hook"}}}
             (SubscriptionAdmin/->SubscriptionModifyPushConfig ["p.s" {:pushEndpoint "https://example.com/hook"}]))))

    (testing "->Snapshot* / ->SubscriptionSeek"
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SnapshotList :request {:project "projects/p"}}
             (SubscriptionAdmin/->SnapshotList ["p"])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SnapshotGet :request {:snapshot "projects/p/snapshots/snap"}}
             (SubscriptionAdmin/->SnapshotGet ["p.snap"])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SnapshotCreate
              :request {:name "projects/p/snapshots/snap" :subscription "projects/p/subscriptions/s"}}
             (SubscriptionAdmin/->SnapshotCreate ["p" "snap" "s"])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SnapshotUpdate
              :snapshot {:name "projects/p/snapshots/snap" :labels {:env "dev"}}
              :updateMask ["labels"]}
             (SubscriptionAdmin/->SnapshotUpdate [{:name "projects/p/snapshots/snap" :labels {:env "dev"}} ["labels"]])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SnapshotDelete :request {:snapshot "projects/p/snapshots/snap"}}
             (SubscriptionAdmin/->SnapshotDelete ["p.snap"])))
      (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionSeek
              :request {:subscription "projects/p/subscriptions/s" :snapshot "projects/p/snapshots/snap"}}
             (SubscriptionAdmin/->SubscriptionSeek ["p.s" "p.snap"]))))

    (testing "->SubscriptionGetIamPolicy / ->SubscriptionSetIamPolicy / ->SubscriptionTestIamPermissions"
      (let [policy {:version 1 :etag (.getBytes "etag" "UTF-8")}]
        (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionGetIamPolicy
                :request {:resource "projects/p/subscriptions/s"}}
               (SubscriptionAdmin/->SubscriptionGetIamPolicy ["p.s"])))
        (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionSetIamPolicy
                :request {:resource "projects/p/subscriptions/s" :policy policy}}
               (SubscriptionAdmin/->SubscriptionSetIamPolicy ["p.s" policy])))
        (is (= {:op :gcp.pubsub.SubscriptionAdmin/SubscriptionTestIamPermissions
                :request {:resource "projects/p/subscriptions/s" :permissions ["pubsub.subscriptions.get"]}}
               (SubscriptionAdmin/->SubscriptionTestIamPermissions ["p.s" ["pubsub.subscriptions.get"]]))))))

(deftest schema-service-dwim-test
  (let [settings {}
        schema-def {:name "projects/p/schemas/sc" :type "AVRO" :definition "{}"}]
    (testing "->SchemaList / ->SchemaGet / ->SchemaCreate / ->SchemaDelete"
      (is (= {:op :gcp.pubsub.SchemaService/SchemaList :request {:parent "projects/p"}}
             (SchemaService/->SchemaList ["p"])))
      (is (= {:op :gcp.pubsub.SchemaService/SchemaList :schemaService settings :request {:parent "projects/p"}}
             (SchemaService/->SchemaList [settings "projects/p"])))
      (is (= {:op :gcp.pubsub.SchemaService/SchemaGet :request {:name "projects/p/schemas/sc"}}
             (SchemaService/->SchemaGet ["p.sc"])))
      (is (= {:op :gcp.pubsub.SchemaService/SchemaGet :schemaService settings :request {:name "projects/p/schemas/sc"}}
             (SchemaService/->SchemaGet [settings "p" "sc"])))
      (is (= {:op :gcp.pubsub.SchemaService/SchemaCreate
              :request {:parent "projects/p" :schema schema-def :schemaId "sc"}}
             (SchemaService/->SchemaCreate ["p" schema-def "sc"])))
      (is (= {:op :gcp.pubsub.SchemaService/SchemaDelete :request {:name "projects/p/schemas/sc"}}
             (SchemaService/->SchemaDelete ["p.sc"]))))

    (testing "->SchemaListRevisions / ->SchemaCommit / ->SchemaRollback / ->SchemaDeleteRevision"
      (is (= {:op :gcp.pubsub.SchemaService/SchemaListRevisions :request {:name "projects/p/schemas/sc"}}
             (SchemaService/->SchemaListRevisions ["p.sc"])))
      (is (= {:op :gcp.pubsub.SchemaService/SchemaCommit
              :request {:name "projects/p/schemas/sc" :schema schema-def}}
             (SchemaService/->SchemaCommit ["p.sc" schema-def])))
      (is (= {:op :gcp.pubsub.SchemaService/SchemaRollback
              :request {:name "projects/p/schemas/sc" :revisionId "rev1"}}
             (SchemaService/->SchemaRollback ["p.sc" "rev1"])))
      (is (= {:op :gcp.pubsub.SchemaService/SchemaDeleteRevision
              :request {:name "projects/p/schemas/sc@rev1"}}
             (SchemaService/->SchemaDeleteRevision ["p.sc" "rev1"]))))

    (testing "->SchemaValidate / ->MessageValidate"
      (is (= {:op :gcp.pubsub.SchemaService/SchemaValidate
              :request {:parent "projects/p" :schema schema-def}}
             (SchemaService/->SchemaValidate ["p" schema-def])))
      (let [msg-bytes (.getBytes "{}" "UTF-8")]
        (is (= {:op :gcp.pubsub.SchemaService/MessageValidate
                :request {:parent "projects/p"
                          :message msg-bytes
                          :encoding "JSON"
                          :schema schema-def}}
               (SchemaService/->MessageValidate [{:parent "projects/p"
                                                  :message msg-bytes
                                                  :encoding "JSON"
                                                  :schema schema-def}])))))

    (testing "->SchemaGetIamPolicy / ->SchemaSetIamPolicy / ->SchemaTestIamPermissions"
      (let [policy {:version 1 :etag (.getBytes "etag" "UTF-8")}]
        (is (= {:op :gcp.pubsub.SchemaService/SchemaGetIamPolicy :request {:resource "projects/p/schemas/sc"}}
               (SchemaService/->SchemaGetIamPolicy ["p.sc"])))
        (is (= {:op :gcp.pubsub.SchemaService/SchemaSetIamPolicy
                :request {:resource "projects/p/schemas/sc" :policy policy}}
               (SchemaService/->SchemaSetIamPolicy ["p.sc" policy])))
        (is (= {:op :gcp.pubsub.SchemaService/SchemaTestIamPermissions
                :request {:resource "projects/p/schemas/sc" :permissions ["pubsub.schemas.get"]}}
               (SchemaService/->SchemaTestIamPermissions ["p.sc" ["pubsub.schemas.get"]]))))))))

(deftest dwim-diagnostics-test
  (testing "Invalid arguments render structured dwim error messages"
    (is (thrown-with-msg?
          ExceptionInfo
          #"Invalid arguments to gcp\.pubsub/get-topic"
          (TopicAdmin/->TopicGet [123])))
    (is (thrown-with-msg?
          ExceptionInfo
          #"Invalid arguments to gcp\.pubsub/create-subscription"
          (SubscriptionAdmin/->SubscriptionCreate [123])))))

(deftest hedging-settings-and-publisher-schema-test
  (testing "HedgingSettings validates extracted bounds and round-trips"
    (let [valid {:hedgeDelay (Duration/ofMillis 500)
                 :maxTokens 50
                 :refillRatio (float 0.1)}]
      (is (g/valid? :gcp.pubsub.v1/HedgingSettings valid))
      (let [hs (HedgingSettings/from-edn valid)
            rt (HedgingSettings/to-edn hs)]
        (is (instance? HedgingSettings hs))
        (is (= (Duration/ofMillis 500) (:hedgeDelay rt)))
        (is (= 50 (:maxTokens rt)))))
    (is (not (g/valid? :gcp.pubsub.v1/HedgingSettings {:hedgeDelay (Duration/ofMillis 50)})))
    (is (not (g/valid? :gcp.pubsub.v1/HedgingSettings {:maxTokens 0})))
    (is (not (g/valid? :gcp.pubsub.v1/HedgingSettings {:maxTokens 251})))
    (is (not (g/valid? :gcp.pubsub.v1/HedgingSettings {:refillRatio 0.5}))))

  (testing "Publisher and subscriber schemas are registered"
    (is (g/valid? :gcp.pubsub/Publisher
                  {:topicName {:project "p" :topic "t"}
                   :hedgingSettings {:hedgeDelay (Duration/ofSeconds 1)
                                     :maxTokens 100
                                     :refillRatio 0.1}
                   :enableCompression true
                   :compressionBytesThreshold 1024}))
    (is (g/valid? :gcp.pubsub.aux.subscriber/options
                  {:subscription "projects/p/subscriptions/s"
                   :channel-buffer 16}))))
