;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.IntelligenceFindingRevisionName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.storage.control.v2.IntelligenceFindingRevisionName"
   :gcp.dev/certification
     {:base-seed 1797179999472
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797179999472 :standard 1797179999473 :stress 1797179999474}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T16:40:00.674341606Z"}}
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
  {:post [(global/strict!
            :gcp.storage.control.v2/IntelligenceFindingRevisionName
            %
            :to-edn)]}
  (when arg
    (cond-> {:intelligenceFinding (.getIntelligenceFinding arg),
             :location (.getLocation arg),
             :project (.getProject arg),
             :revision (.getRevision arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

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