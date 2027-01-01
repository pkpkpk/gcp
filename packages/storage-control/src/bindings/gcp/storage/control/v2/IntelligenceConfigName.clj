;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.IntelligenceConfigName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.storage.control.v2.IntelligenceConfigName"
   :gcp.dev/certification
     {:base-seed 1798637270077
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637270077 :standard 1798637270078 :stress 1798637270079}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:50.084181174Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 IntelligenceConfigName
            IntelligenceConfigName$Builder
            IntelligenceConfigName$OrgLocationBuilder
            IntelligenceConfigName$ProjectLocationBuilder]))

(declare from-edn to-edn)

(defn ^IntelligenceConfigName from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/IntelligenceConfigName arg :from-edn)
  (let [builder (IntelligenceConfigName/newBuilder)]
    (when (some? (get arg :folder)) (.setFolder builder (get arg :folder)))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (.build builder)))

(defn to-edn
  [^IntelligenceConfigName arg]
  (when arg
    (let [res (cond-> {:folder (.getFolder arg), :location (.getLocation arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg)))
                (some->> (.getOrg arg)
                         (not= ""))
                  (assoc :org (.getOrg arg))
                (some->> (.getProject arg)
                         (not= ""))
                  (assoc :project (.getProject arg)))]
      (global/strict! :gcp.storage.control.v2/IntelligenceConfigName
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.storage.control.v2/IntelligenceConfigName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:folder {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:org {:optional true, :read-only? true} [:string {:min 1, :gen/max 1}]]
   [:project {:optional true, :read-only? true}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.IntelligenceConfigName"
                          {:gcp.storage.control.v2/IntelligenceConfigName
                             schema})