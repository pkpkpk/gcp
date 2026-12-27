;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.PythonPackageName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.devtools.artifactregistry.v1.PythonPackageName"
   :gcp.dev/certification
     {:base-seed 1798404364199
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404364199 :standard 1798404364200 :stress 1798404364201}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:46:05.829812585Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 PythonPackageName
            PythonPackageName$Builder]))

(declare from-edn to-edn)

(defn ^PythonPackageName from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/PythonPackageName arg :from-edn)
  (let [builder (PythonPackageName/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :pythonPackage))
      (.setPythonPackage builder (get arg :pythonPackage)))
    (when (some? (get arg :repository))
      (.setRepository builder (get arg :repository)))
    (.build builder)))

(defn to-edn
  [^PythonPackageName arg]
  {:post
     [(global/strict! :gcp.artifact-registry.v1/PythonPackageName % :to-edn)]}
  (when arg
    (cond-> {:location (.getLocation arg),
             :project (.getProject arg),
             :pythonPackage (.getPythonPackage arg),
             :repository (.getRepository arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.artifact-registry.v1/PythonPackageName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:pythonPackage {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]
   [:repository {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.PythonPackageName"
                          {:gcp.artifact-registry.v1/PythonPackageName schema})