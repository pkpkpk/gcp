;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.IntelligenceFindingRevisionName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.storage.control.v2.IntelligenceFindingRevisionName"
   :gcp.dev/certification
     {:base-seed 1798410894015
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798410894015 :standard 1798410894016 :stress 1798410894017}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:34:57.861708554Z"}}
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