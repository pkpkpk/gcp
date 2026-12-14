;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.IntelligenceConfigName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.storage.control.v2.IntelligenceConfigName"
   :gcp.dev/certification
     {:base-seed 1797254404143
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797254404143 :standard 1797254404144 :stress 1797254404145}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-14T13:20:04.972468059Z"}}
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
    (cond-> {:folder (.getFolder arg), :location (.getLocation arg)}
      (seq (.getFieldValuesMap arg))
        (assoc :fieldValuesMap
          (into {} (map (fn [[k v]] [(keyword k) v])) (.getFieldValuesMap arg)))
      (some->> (.getOrg arg)
               (not= ""))
        (assoc :org (.getOrg arg))
      (some->> (.getProject arg)
               (not= ""))
        (assoc :project (.getProject arg)))))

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