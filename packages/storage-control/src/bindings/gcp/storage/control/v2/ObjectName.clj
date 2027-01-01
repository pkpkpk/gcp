;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ObjectName
  {:doc nil
   :file-git-sha "6bf696fa2b83da2d7e006876286632b9079920d7"
   :fqcn "com.google.storage.control.v2.ObjectName"
   :gcp.dev/certification
     {:base-seed 1798637269923
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637269923 :standard 1798637269924 :stress 1798637269925}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:49.928579004Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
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
  (when arg
    (let [res (cond-> {:bucket (.getBucket arg),
                       :object (.getObject arg),
                       :project (.getProject arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.storage.control.v2/ObjectName res :to-edn)
      res)))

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