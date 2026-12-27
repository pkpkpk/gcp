;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ObjectName
  {:doc nil
   :file-git-sha "6bf696fa2b83da2d7e006876286632b9079920d7"
   :fqcn "com.google.storage.control.v2.ObjectName"
   :gcp.dev/certification
     {:base-seed 1798410725797
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798410725797 :standard 1798410725798 :stress 1798410725799}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:32:09.738415066Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 ObjectName ObjectName$Builder]))

(declare from-edn to-edn)

(defn ^ObjectName from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/ObjectName arg :from-edn)
  (let [builder (ObjectName/newBuilder)]
    (when (some? (get arg :bucket)) (.setBucket builder (get arg :bucket)))
    (when (some? (get arg :object)) (.setObject builder (get arg :object)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^ObjectName arg]
  {:post [(global/strict! :gcp.storage.control.v2/ObjectName % :to-edn)]}
  (when arg
    (cond-> {:bucket (.getBucket arg),
             :object (.getObject arg),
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
    :gcp/key :gcp.storage.control.v2/ObjectName}
   [:bucket {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:object {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ObjectName"
                          {:gcp.storage.control.v2/ObjectName schema})