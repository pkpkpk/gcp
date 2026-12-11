(ns gcp.pubsub.tests.dwim-tests
  (:require
   [clojure.string :as string]
   [clojure.test :refer :all]
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.pubsub]
   [gcp.pubsub.Publisher :as Publisher]
   [gcp.pubsub.SubscriptionAdmin :as SubscriptionAdmin]
   [gcp.pubsub.SubscriptionAdminSettings :as SubscriptionAdminSettings]
   [gcp.pubsub.TopicAdmin :as TopicAdmin]
   [gcp.pubsub.TopicAdminSettings :as TopicAdminSettings]
   [gcp.pubsub.aux.subscriber :as subscriber]
   [gcp.pubsub.v1.HedgingSettings :as HedgingSettings])
  (:import
   (clojure.lang ExceptionInfo)
   (com.google.cloud.pubsub.v1 HedgingSettings SubscriptionAdminSettings TopicAdminSettings)
   (java.time Duration)))

(def ^:private expected-topic-ops
  #{:gcp.pubsub.TopicAdmin/TopicList
    :gcp.pubsub.TopicAdmin/TopicGet
    :gcp.pubsub.TopicAdmin/TopicListSubscriptions
    :gcp.pubsub.TopicAdmin/TopicCreate
    :gcp.pubsub.TopicAdmin/TopicDelete})

(def ^:private expected-subscription-ops
  #{:gcp.pubsub.SubscriptionAdmin/SubscriptionList
    :gcp.pubsub.SubscriptionAdmin/SubscriptionGet
    :gcp.pubsub.SubscriptionAdmin/SubscriptionCreate
    :gcp.pubsub.SubscriptionAdmin/SubscriptionDelete})

(deftest discover-commands-test
  (testing "TopicAdmin and SubscriptionAdmin expose all expected dwim commands and facades"
    (let [topic-cmds (dwim/discover-commands 'gcp.pubsub.TopicAdmin)
          sub-cmds   (dwim/discover-commands 'gcp.pubsub.SubscriptionAdmin)]
      (is (= expected-topic-ops (set (keys topic-cmds))))
      (is (= expected-subscription-ops (set (keys sub-cmds))))
      (doseq [[_ cmd] (merge topic-cmds sub-cmds)]
        (is (var? (resolve (:facade cmd)))
            (str "Expected facade var to resolve: " (:facade cmd)))
        (is (var? (resolve (:impl cmd)))
            (str "Expected impl var to resolve: " (:impl cmd)))))))

(deftest settings-custom-namespaces-test
  (testing "SubscriptionAdminSettings and TopicAdminSettings register schemas and build settings"
    (is (some? (g/get-schema :gcp.pubsub/SubscriptionAdminSettings)))
    (is (some? (g/get-schema :gcp.pubsub/TopicAdminSettings)))
    (is (g/valid? :gcp.pubsub/SubscriptionAdminSettings nil))
    (is (g/valid? :gcp.pubsub/SubscriptionAdminSettings {}))
    (is (g/valid? :gcp.pubsub/TopicAdminSettings nil))
    (is (g/valid? :gcp.pubsub/TopicAdminSettings {}))
    (let [s-settings (SubscriptionAdminSettings/from-edn {})
          t-settings (TopicAdminSettings/from-edn {})]
      (is (instance? SubscriptionAdminSettings s-settings))
      (is (instance? TopicAdminSettings t-settings))
      (is (g/valid? :gcp.pubsub/SubscriptionAdminSettings s-settings))
      (is (g/valid? :gcp.pubsub/TopicAdminSettings t-settings))
      (is (identical? s-settings (SubscriptionAdminSettings/from-edn s-settings)))
      (is (identical? t-settings (TopicAdminSettings/from-edn t-settings))))))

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
             (TopicAdmin/->TopicDelete [settings "p" "t"]))))))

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
             (SubscriptionAdmin/->SubscriptionDelete [settings "p" "s"]))))))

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
