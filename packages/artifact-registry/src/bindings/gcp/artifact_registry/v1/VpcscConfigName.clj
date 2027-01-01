;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.VpcscConfigName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.devtools.artifactregistry.v1.VpcscConfigName"
   :gcp.dev/certification
     {:base-seed 1798637252458
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637252458 :standard 1798637252459 :stress 1798637252460}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:32.464866542Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 VpcscConfigName
            VpcscConfigName$Builder]))

(declare from-edn to-edn)

(defn ^VpcscConfigName from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/VpcscConfigName arg :from-edn)
  (let [builder (VpcscConfigName/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^VpcscConfigName arg]
  (when arg
    (let [res (cond-> {:location (.getLocation arg), :project (.getProject arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.artifact-registry.v1/VpcscConfigName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.artifact-registry.v1/VpcscConfigName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.VpcscConfigName"
                          {:gcp.artifact-registry.v1/VpcscConfigName schema})