;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.IntelligenceFindingName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.storage.control.v2.IntelligenceFindingName"
   :gcp.dev/certification
     {:base-seed 1798410811816
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798410811816 :standard 1798410811817 :stress 1798410811818}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:33:35.514180019Z"}}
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
  {:post [(global/strict! :gcp.storage.control.v2/IntelligenceFindingName
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:intelligenceFinding (.getIntelligenceFinding arg),
             :location (.getLocation arg),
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