;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.IntelligenceConfigName
  {:doc nil,
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8",
   :fqcn "com.google.storage.control.v2.IntelligenceConfigName"}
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
  {:post [(global/strict! :gcp.storage.control.v2/IntelligenceConfigName
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:folder (.getFolder arg),
             :location (.getLocation arg),
             :org (.getOrg arg),
             :project (.getProject arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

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
   [:org {:getter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil} [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.IntelligenceConfigName"
                          {:gcp.storage.control.v2/IntelligenceConfigName
                             schema})