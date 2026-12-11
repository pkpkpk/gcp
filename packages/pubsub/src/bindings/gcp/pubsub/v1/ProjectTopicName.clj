;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ProjectTopicName
  {:doc "AUTO-GENERATED DOCUMENTATION AND CLASS"
   :file-git-sha "2edb58e5a788812b354ea3521465a00a4bfea4ae"
   :fqcn "com.google.pubsub.v1.ProjectTopicName"
   :gcp.dev/certification
     {:base-seed 1797003980031
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003980031 :standard 1797003980032 :stress 1797003980033}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:46:21.017820879Z"}}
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