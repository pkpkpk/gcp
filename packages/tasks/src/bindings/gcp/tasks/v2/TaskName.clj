;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.TaskName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloud.tasks.v2.TaskName"
   :gcp.dev/certification
     {:base-seed 1798637272683
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637272683 :standard 1798637272684 :stress 1798637272685}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:52.690950590Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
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
  (when arg
    (let [res (cond-> {:location (.getLocation arg),
                       :project (.getProject arg),
                       :queue (.getQueue arg),
                       :task (.getTask arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.tasks.v2/TaskName res :to-edn)
      res)))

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