;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ProjectTopicName
  {:doc "AUTO-GENERATED DOCUMENTATION AND CLASS"
   :file-git-sha "2edb58e5a788812b354ea3521465a00a4bfea4ae"
   :fqcn "com.google.pubsub.v1.ProjectTopicName"
   :gcp.dev/certification
     {:base-seed 1798407989960
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798407989960 :standard 1798407989961 :stress 1798407989962}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:46:39.097759485Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 ProjectTopicName ProjectTopicName$Builder]))

(declare from-edn to-edn)

(defn ^ProjectTopicName from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ProjectTopicName arg :from-edn)
  (let [builder (ProjectTopicName/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :topic)) (.setTopic builder (get arg :topic)))
    (.build builder)))

(defn to-edn
  [^ProjectTopicName arg]
  {:post [(global/strict! :gcp.pubsub.v1/ProjectTopicName % :to-edn)]}
  (when arg
    (cond-> {:project (.getProject arg), :topic (.getTopic arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

(def schema
  [:map
   {:closed true,
    :doc "AUTO-GENERATED DOCUMENTATION AND CLASS",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.pubsub.v1/ProjectTopicName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:topic {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.ProjectTopicName"
                          {:gcp.pubsub.v1/ProjectTopicName schema})