;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ProjectSubscriptionName
  {:doc "AUTO-GENERATED DOCUMENTATION AND CLASS"
   :file-git-sha "5f5f2e49fb01d916e8a9d45abfe67b4c9027d260"
   :fqcn "com.google.pubsub.v1.ProjectSubscriptionName"
   :gcp.dev/certification
     {:base-seed 1798637202996
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637202996 :standard 1798637202997 :stress 1798637202998}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:43.003438857Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 ProjectSubscriptionName
            ProjectSubscriptionName$Builder]))

(declare from-edn to-edn)

(defn ^ProjectSubscriptionName from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ProjectSubscriptionName arg :from-edn)
  (let [builder (ProjectSubscriptionName/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :subscription))
      (.setSubscription builder (get arg :subscription)))
    (.build builder)))

(defn to-edn
  [^ProjectSubscriptionName arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg),
                       :subscription (.getSubscription arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.pubsub.v1/ProjectSubscriptionName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "AUTO-GENERATED DOCUMENTATION AND CLASS",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.pubsub.v1/ProjectSubscriptionName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:subscription {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.ProjectSubscriptionName"
                          {:gcp.pubsub.v1/ProjectSubscriptionName schema})