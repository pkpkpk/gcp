;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.IntelligenceFindingRevisionName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.storage.control.v2.IntelligenceFindingRevisionName"
   :gcp.dev/certification
     {:base-seed 1798637271427
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637271427 :standard 1798637271428 :stress 1798637271429}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:51.436638086Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 IntelligenceFindingRevisionName
            IntelligenceFindingRevisionName$Builder]))

(declare from-edn to-edn)

(defn ^IntelligenceFindingRevisionName from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/IntelligenceFindingRevisionName
                  arg
                  :from-edn)
  (let [builder (IntelligenceFindingRevisionName/newBuilder)]
    (when (some? (get arg :intelligenceFinding))
      (.setIntelligenceFinding builder (get arg :intelligenceFinding)))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :revision))
      (.setRevision builder (get arg :revision)))
    (.build builder)))

(defn to-edn
  [^IntelligenceFindingRevisionName arg]
  (when arg
    (let [res (cond-> {:intelligenceFinding (.getIntelligenceFinding arg),
                       :location (.getLocation arg),
                       :project (.getProject arg),
                       :revision (.getRevision arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.storage.control.v2/IntelligenceFindingRevisionName
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.storage.control.v2/IntelligenceFindingRevisionName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:intelligenceFinding {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:revision {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.storage.control.v2.IntelligenceFindingRevisionName"
  {:gcp.storage.control.v2/IntelligenceFindingRevisionName schema})