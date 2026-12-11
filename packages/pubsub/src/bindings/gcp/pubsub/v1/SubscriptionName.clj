;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.SubscriptionName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.pubsub.v1.SubscriptionName"
   :gcp.dev/certification
     {:base-seed 1797003901969
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003901969 :standard 1797003901970 :stress 1797003901971}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:02.961550737Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 SubscriptionName SubscriptionName$Builder]))

(declare from-edn to-edn)

(defn ^SubscriptionName from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/SubscriptionName arg :from-edn)
  (let [builder (SubscriptionName/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :subscription))
      (.setSubscription builder (get arg :subscription)))
    (.build builder)))

(defn to-edn
  [^SubscriptionName arg]
  {:post [(global/strict! :gcp.pubsub.v1/SubscriptionName % :to-edn)]}
  (when arg
    (cond-> {:project (.getProject arg), :subscription (.getSubscription arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.pubsub.v1/SubscriptionName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:subscription {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.SubscriptionName"
                          {:gcp.pubsub.v1/SubscriptionName schema})