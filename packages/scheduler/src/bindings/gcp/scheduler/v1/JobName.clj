;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.JobName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloud.scheduler.v1.JobName"
   :gcp.dev/certification
     {:base-seed 1798408852277
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798408852277 :standard 1798408852278 :stress 1798408852279}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:00:55.399944734Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.scheduler.v1 JobName JobName$Builder]))

(declare from-edn to-edn)

(defn ^JobName from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/JobName arg :from-edn)
  (let [builder (JobName/newBuilder)]
    (when (some? (get arg :job)) (.setJob builder (get arg :job)))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^JobName arg]
  {:post [(global/strict! :gcp.scheduler.v1/JobName % :to-edn)]}
  (when arg
    (cond-> {:job (.getJob arg),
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
    :gcp/key :gcp.scheduler.v1/JobName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:job {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.scheduler.v1.JobName"
                          {:gcp.scheduler.v1/JobName schema})