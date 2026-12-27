;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.TaskName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloud.run.v2.TaskName"
   :gcp.dev/certification
     {:base-seed 1798408478967
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408478967 :standard 1798408478968 :stress 1798408478969}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:54:41.743891663Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 TaskName TaskName$Builder]))

(declare from-edn to-edn)

(defn ^TaskName from-edn
  [arg]
  (global/strict! :gcp.run.v2/TaskName arg :from-edn)
  (let [builder (TaskName/newBuilder)]
    (when (some? (get arg :execution))
      (.setExecution builder (get arg :execution)))
    (when (some? (get arg :job)) (.setJob builder (get arg :job)))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :task)) (.setTask builder (get arg :task)))
    (.build builder)))

(defn to-edn
  [^TaskName arg]
  {:post [(global/strict! :gcp.run.v2/TaskName % :to-edn)]}
  (when arg
    (cond-> {:execution (.getExecution arg),
             :job (.getJob arg),
             :location (.getLocation arg),
             :project (.getProject arg),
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
    :gcp/key :gcp.run.v2/TaskName}
   [:execution {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:job {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:task {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.TaskName" {:gcp.run.v2/TaskName schema})