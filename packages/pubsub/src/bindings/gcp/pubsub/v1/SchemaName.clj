;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.SchemaName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.pubsub.v1.SchemaName"
   :gcp.dev/certification
     {:base-seed 1798637204220
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637204220 :standard 1798637204221 :stress 1798637204222}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:44.226486136Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 SchemaName SchemaName$Builder]))

(declare from-edn to-edn)

(defn ^SchemaName from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/SchemaName arg :from-edn)
  (let [builder (SchemaName/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :schema)) (.setSchema builder (get arg :schema)))
    (.build builder)))

(defn to-edn
  [^SchemaName arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg), :schema (.getSchema arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.pubsub.v1/SchemaName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.pubsub.v1/SchemaName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:schema {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.SchemaName"
                          {:gcp.pubsub.v1/SchemaName schema})