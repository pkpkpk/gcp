;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BuildTriggerName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloudbuild.v1.BuildTriggerName"
   :gcp.dev/certification
     {:base-seed 1798854193046
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854193046 :standard 1798854193047 :stress 1798854193048}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:13.057251216Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 BuildTriggerName BuildTriggerName$Builder
            BuildTriggerName$ProjectLocationTriggerBuilder]))

(declare from-edn to-edn)

(defn ^BuildTriggerName from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BuildTriggerName arg :from-edn)
  (let [builder (BuildTriggerName/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :trigger)) (.setTrigger builder (get arg :trigger)))
    (.build builder)))

(defn to-edn
  [^BuildTriggerName arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg), :trigger (.getTrigger arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg)))
                (some->> (.getLocation arg)
                         (not= ""))
                  (assoc :location (.getLocation arg)))]
      (global/strict! :gcp.cloudbuild.v1/BuildTriggerName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.cloudbuild.v1/BuildTriggerName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:location {:optional true, :read-only? true} [:string {:min 1, :gen/max 1}]]
   [:project [:string {:min 1, :gen/max 1}]]
   [:trigger [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.BuildTriggerName"
                          {:gcp.cloudbuild.v1/BuildTriggerName schema})