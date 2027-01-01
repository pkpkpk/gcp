;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.CmekConfigName
  {:doc nil
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.CmekConfigName"
   :gcp.dev/certification
     {:base-seed 1798637279961
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637279961 :standard 1798637279962 :stress 1798637279963}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:59.968910417Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 CmekConfigName CmekConfigName$Builder]))

(declare from-edn to-edn)

(defn ^CmekConfigName from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/CmekConfigName arg :from-edn)
  (let [builder (CmekConfigName/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^CmekConfigName arg]
  (when arg
    (let [res (cond-> {:location (.getLocation arg), :project (.getProject arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.tasks.v2/CmekConfigName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.tasks.v2/CmekConfigName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.CmekConfigName"
                          {:gcp.tasks.v2/CmekConfigName schema})