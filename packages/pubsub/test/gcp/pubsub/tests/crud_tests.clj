(ns gcp.pubsub.tests.crud-tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.global :as g]
   [gcp.pubsub :as pubsub])
  (:import
   (com.google.cloud ServiceOptions)))

(defn- resolve-project []
  (or (System/getenv "GOOGLE_CLOUD_PROJECT")
      (System/getenv "GCP_PROJECT")
      (System/getenv "GCLOUD_PROJECT")
      (ServiceOptions/getDefaultProjectId)))

(defn- cleanup! [project topic-id sub-id]
  (when (pubsub/get-subscription project sub-id)
    (pubsub/delete-subscription project sub-id))
  (when (pubsub/get-topic project topic-id)
    (pubsub/delete-topic project topic-id)))

(deftest crud-test
  (let [project    (resolve-project)
        suffix     (str (random-uuid))
        topic-id   (str "gcp-pubsub-crud-topic-" suffix)
        sub-id     (str "gcp-pubsub-crud-sub-" suffix)
        topic-path (str "projects/" project "/topics/" topic-id)
        sub-path   (str "projects/" project "/subscriptions/" sub-id)]
    (try
      (testing "topic create/get/list"
        (is (nil? (pubsub/get-topic project topic-id)))
        (is (g/valid? :gcp.pubsub.v1/Topic (pubsub/create-topic project topic-id)))
        (is (= topic-path (:name (pubsub/get-topic project topic-id))))
        (is (contains? (into #{} (map :name) (pubsub/list-topics project)) topic-path)))

      (testing "subscription create/get/list/list-topic-subscriptions"
        (is (nil? (pubsub/get-subscription project sub-id)))
        (is (g/valid? :gcp.pubsub.v1/Subscription
                      (pubsub/create-subscription project sub-id topic-id)))
        (is (= sub-path (:name (pubsub/get-subscription project sub-id))))
        (is (contains? (into #{} (map :name) (pubsub/list-subscriptions project)) sub-path))
        (is (contains? (set (pubsub/list-topic-subscriptions project topic-id)) sub-path)))

      (testing "subscription and topic delete"
        (pubsub/delete-subscription project sub-id)
        (is (nil? (pubsub/get-subscription project sub-id)))
        (pubsub/delete-topic project topic-id)
        (is (nil? (pubsub/get-topic project topic-id))))
      (finally
        (cleanup! project topic-id sub-id)))))
