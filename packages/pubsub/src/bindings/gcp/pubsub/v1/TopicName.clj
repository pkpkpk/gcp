;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.TopicName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.pubsub.v1.TopicName"
   :gcp.dev/certification
     {:base-seed 1797003893776
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003893776 :standard 1797003893777 :stress 1797003893778}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:44:54.729044578Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 TopicName TopicName$Builder]))

(declare from-edn to-edn)

(defn ^TopicName from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/TopicName arg :from-edn)
  (let [builder (TopicName/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :topic)) (.setTopic builder (get arg :topic)))
    (.build builder)))

(defn to-edn
  [^TopicName arg]
  {:post [(global/strict! :gcp.pubsub.v1/TopicName % :to-edn)]}
  (when arg
    (cond-> {:project (.getProject arg), :topic (.getTopic arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.pubsub.v1/TopicName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:topic {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.TopicName"
                          {:gcp.pubsub.v1/TopicName schema})