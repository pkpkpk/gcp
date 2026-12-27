;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.TaskName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloud.tasks.v2.TaskName"
   :gcp.dev/certification
     {:base-seed 1798409740116
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798409740116 :standard 1798409740117 :stress 1798409740118}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:15:43.305544878Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 TaskName TaskName$Builder]))

(declare from-edn to-edn)

(defn ^TaskName from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/TaskName arg :from-edn)
  (let [builder (TaskName/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :queue)) (.setQueue builder (get arg :queue)))
    (when (some? (get arg :task)) (.setTask builder (get arg :task)))
    (.build builder)))

(defn to-edn
  [^TaskName arg]
  {:post [(global/strict! :gcp.tasks.v2/TaskName % :to-edn)]}
  (when arg
    (cond-> {:location (.getLocation arg),
             :project (.getProject arg),
             :queue (.getQueue arg),
             :task (.getTask arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.tasks.v2/TaskName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:queue {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:task {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.TaskName"
                          {:gcp.tasks.v2/TaskName schema})