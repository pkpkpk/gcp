;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.IntelligenceFindingName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.storage.control.v2.IntelligenceFindingName"
   :gcp.dev/certification
     {:base-seed 1798637270636
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637270636 :standard 1798637270637 :stress 1798637270638}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:50.643136171Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 IntelligenceFindingName
            IntelligenceFindingName$Builder]))

(declare from-edn to-edn)

(defn ^IntelligenceFindingName from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/IntelligenceFindingName arg :from-edn)
  (let [builder (IntelligenceFindingName/newBuilder)]
    (when (some? (get arg :intelligenceFinding))
      (.setIntelligenceFinding builder (get arg :intelligenceFinding)))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^IntelligenceFindingName arg]
  (when arg
    (let [res (cond-> {:intelligenceFinding (.getIntelligenceFinding arg),
                       :location (.getLocation arg),
                       :project (.getProject arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.storage.control.v2/IntelligenceFindingName
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.storage.control.v2/IntelligenceFindingName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:intelligenceFinding {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.IntelligenceFindingName"
                          {:gcp.storage.control.v2/IntelligenceFindingName
                             schema})