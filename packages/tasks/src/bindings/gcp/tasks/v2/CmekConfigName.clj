;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.CmekConfigName
  {:doc nil
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.CmekConfigName"
   :gcp.dev/certification
     {:base-seed 1798409901577
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798409901577 :standard 1798409901578 :stress 1798409901579}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:18:25.249051548Z"}}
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
  {:post [(global/strict! :gcp.tasks.v2/CmekConfigName % :to-edn)]}
  (when arg
    (cond-> {:location (.getLocation arg), :project (.getProject arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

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