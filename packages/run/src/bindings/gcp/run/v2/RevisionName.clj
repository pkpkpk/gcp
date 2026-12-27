;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.RevisionName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloud.run.v2.RevisionName"
   :gcp.dev/certification
     {:base-seed 1798408522076
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408522076 :standard 1798408522077 :stress 1798408522078}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:55:25.005255958Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 RevisionName RevisionName$Builder]))

(declare from-edn to-edn)

(defn ^RevisionName from-edn
  [arg]
  (global/strict! :gcp.run.v2/RevisionName arg :from-edn)
  (let [builder (RevisionName/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :revision))
      (.setRevision builder (get arg :revision)))
    (when (some? (get arg :service)) (.setService builder (get arg :service)))
    (.build builder)))

(defn to-edn
  [^RevisionName arg]
  {:post [(global/strict! :gcp.run.v2/RevisionName % :to-edn)]}
  (when arg
    (cond-> {:location (.getLocation arg),
             :project (.getProject arg),
             :revision (.getRevision arg),
             :service (.getService arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.run.v2/RevisionName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:revision {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:service {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.RevisionName"
                          {:gcp.run.v2/RevisionName schema})