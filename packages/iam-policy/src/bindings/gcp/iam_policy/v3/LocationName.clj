;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.LocationName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.iam.v3.LocationName"
   :gcp.dev/certification
     {:base-seed 1798145959551
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798145959551 :standard 1798145959552 :stress 1798145959553}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T20:59:20.630410045Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 LocationName LocationName$Builder]))

(declare from-edn to-edn)

(defn ^LocationName from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/LocationName arg :from-edn)
  (let [builder (LocationName/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^LocationName arg]
  {:post [(global/strict! :gcp.iam-policy.v3/LocationName % :to-edn)]}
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
    :gcp/key :gcp.iam-policy.v3/LocationName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.LocationName"
                          {:gcp.iam-policy.v3/LocationName schema})