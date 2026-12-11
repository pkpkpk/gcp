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

(defn- cleanup! [project topic-id sub-id snap-id schema-id]
  (when (pubsub/get-snapshot project snap-id)
    (pubsub/delete-snapshot project snap-id))
  (when (pubsub/get-subscription project sub-id)
    (pubsub/delete-subscription project sub-id))
  (when (pubsub/get-topic project topic-id)
    (pubsub/delete-topic project topic-id))
  (when (pubsub/get-schema project schema-id)
    (pubsub/delete-schema project schema-id)))

(deftest crud-test
  (let [project     (resolve-project)
        suffix      (str (random-uuid))
        topic-id    (str "gcp-pubsub-crud-topic-" suffix)
        sub-id      (str "gcp-pubsub-crud-sub-" suffix)
        snap-id     (str "gcp-pubsub-crud-snap-" suffix)
        schema-id   (str "gcp-pubsub-crud-schema-" suffix)
        topic-path  (str "projects/" project "/topics/" topic-id)
        sub-path    (str "projects/" project "/subscriptions/" sub-id)
        snap-path   (str "projects/" project "/snapshots/" snap-id)
        schema-path (str "projects/" project "/schemas/" schema-id)]
    (try
      (testing "topic create/get/list/update/publish/iam/snapshots"
        (is (nil? (pubsub/get-topic project topic-id)))
        (is (g/valid? :gcp.pubsub.v1/Topic (pubsub/create-topic project topic-id)))
        (is (= topic-path (:name (pubsub/get-topic project topic-id))))
        (is (contains? (into #{} (map :name) (pubsub/list-topics project)) topic-path))
        (let [updated (pubsub/update-topic {:name topic-path :labels {:env "crud-test"}} ["labels"])]
          (is (g/valid? :gcp.pubsub.v1/Topic updated))
          (is (= {:env "crud-test"} (:labels updated))))
        (let [pub-res (pubsub/publish project topic-id [{:data (.getBytes "hello" "UTF-8")
                                                         :attributes {:source "crud-test"}}])]
          (is (g/valid? :gcp.pubsub.v1/PublishResponse pub-res))
          (is (= 1 (count (:messageIds pub-res)))))
        (is (nil? (pubsub/list-topic-snapshots project topic-id)))
        (is (map? (pubsub/get-topic-iam-policy project topic-id)))
        (is (vector? (:permissions (pubsub/test-topic-iam-permissions project topic-id ["pubsub.topics.get"])))))

      (testing "subscription create/get/list/update/pull/ack/iam/snapshots/seek/detach"
        (is (nil? (pubsub/get-subscription project sub-id)))
        (is (g/valid? :gcp.pubsub.v1/Subscription
                      (pubsub/create-subscription project sub-id topic-id)))
        (is (= sub-path (:name (pubsub/get-subscription project sub-id))))
        (is (contains? (into #{} (map :name) (pubsub/list-subscriptions project)) sub-path))
        (is (contains? (set (pubsub/list-topic-subscriptions project topic-id)) sub-path))
        (let [updated-sub (pubsub/update-subscription {:name sub-path :topic topic-path :ackDeadlineSeconds 20}
                                                      ["ack_deadline_seconds"])]
          (is (g/valid? :gcp.pubsub.v1/Subscription updated-sub))
          (is (= 20 (:ackDeadlineSeconds updated-sub))))
        (is (map? (pubsub/get-subscription-iam-policy project sub-id)))
        (is (vector? (:permissions (pubsub/test-subscription-iam-permissions project sub-id ["pubsub.subscriptions.get"]))))
        (let [pub-res  (pubsub/publish project topic-id [{:data (.getBytes "pull-me" "UTF-8")}])
              _        (is (= 1 (count (:messageIds pub-res))))
              pull-res (pubsub/pull project sub-id true 10)
              ack-ids  (mapv :ackId (:receivedMessages pull-res))]
          (is (g/valid? :gcp.pubsub.v1/PullResponse pull-res))
          (when (seq ack-ids)
            (pubsub/modify-ack-deadline project sub-id ack-ids 30)
            (pubsub/acknowledge project sub-id ack-ids)))
        (let [snap (pubsub/create-snapshot project snap-id sub-id)]
          (is (g/valid? :gcp.pubsub.v1/Snapshot snap))
          (is (= snap-path (:name (pubsub/get-snapshot project snap-id))))
          (is (contains? (into #{} (map :name) (pubsub/list-snapshots project)) snap-path))
          (let [updated-snap (pubsub/update-snapshot {:name snap-path :labels {:env "crud-test"}} ["labels"])]
            (is (g/valid? :gcp.pubsub.v1/Snapshot updated-snap))
            (is (= {:env "crud-test"} (:labels updated-snap))))
          (is (g/valid? :gcp.pubsub.v1/SeekResponse (pubsub/seek (str project "." sub-id) (str project "." snap-id))))
          (pubsub/delete-snapshot project snap-id)
          (is (nil? (pubsub/get-snapshot project snap-id))))
        (is (g/valid? :gcp.pubsub.v1/DetachSubscriptionResponse
                      (pubsub/detach-subscription project sub-id))))

      (testing "subscription and topic delete"
        (pubsub/delete-subscription project sub-id)
        (is (nil? (pubsub/get-subscription project sub-id)))
        (pubsub/delete-topic project topic-id)
        (is (nil? (pubsub/get-topic project topic-id))))

      (testing "schema create/get/list/validate/revisions/iam/delete"
        (let [avro-def "{\"type\":\"record\",\"name\":\"Msg\",\"fields\":[{\"name\":\"id\",\"type\":\"string\"}]}"
              avro-v2  "{\"type\":\"record\",\"name\":\"Msg\",\"fields\":[{\"name\":\"id\",\"type\":\"string\"},{\"name\":\"note\",\"type\":[\"null\",\"string\"],\"default\":null}]}"
              s-def    {:name schema-path :type "AVRO" :definition avro-def}
              s-v2     {:name schema-path :type "AVRO" :definition avro-v2}]
          (is (nil? (pubsub/get-schema project schema-id)))
          (is (g/valid? :gcp.pubsub.v1/ValidateSchemaResponse
                        (pubsub/validate-schema project s-def)))
          (is (g/valid? :gcp.pubsub.v1/ValidateMessageResponse
                        (pubsub/validate-message {:parent   (str "projects/" project)
                                                  :message  (.getBytes "{\"id\":\"1\"}" "UTF-8")
                                                  :encoding "JSON"
                                                  :schema   s-def})))
          (let [created (pubsub/create-schema project s-def schema-id)
                rev1    (:revisionId created)]
            (is (g/valid? :gcp.pubsub.v1/Schema created))
            (is (= schema-path (:name (pubsub/get-schema project schema-id))))
            (is (contains? (into #{} (map :name) (pubsub/list-schemas project)) schema-path))
            (let [committed (pubsub/commit-schema project schema-id s-v2)
                  rev2      (:revisionId committed)]
              (is (g/valid? :gcp.pubsub.v1/Schema committed))
              (is (= 2 (count (pubsub/list-schema-revisions project schema-id))))
              (is (g/valid? :gcp.pubsub.v1/Schema (pubsub/rollback-schema project schema-id rev1)))
              (is (g/valid? :gcp.pubsub.v1/Schema (pubsub/delete-schema-revision project schema-id rev2))))
            (is (map? (pubsub/get-schema-iam-policy project schema-id)))
            (is (vector? (:permissions (pubsub/test-schema-iam-permissions project schema-id ["pubsub.schemas.get"]))))
            (pubsub/delete-schema project schema-id)
            (is (nil? (pubsub/get-schema project schema-id))))))
      (finally
        (cleanup! project topic-id sub-id snap-id schema-id)))))
