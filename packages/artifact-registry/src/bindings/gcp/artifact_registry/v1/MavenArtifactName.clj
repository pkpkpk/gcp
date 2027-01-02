;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.MavenArtifactName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.devtools.artifactregistry.v1.MavenArtifactName"
   :gcp.dev/certification
     {:base-seed 1798842800286
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842800286 :standard 1798842800287 :stress 1798842800288}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:20.294684524Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 MavenArtifactName
            MavenArtifactName$Builder]))

(declare from-edn to-edn)

(defn ^MavenArtifactName from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/MavenArtifactName arg :from-edn)
  (let [builder (MavenArtifactName/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :mavenArtifact))
      (.setMavenArtifact builder (get arg :mavenArtifact)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :repository))
      (.setRepository builder (get arg :repository)))
    (.build builder)))

(defn to-edn
  [^MavenArtifactName arg]
  (when arg
    (let [res (cond-> {:location (.getLocation arg),
                       :mavenArtifact (.getMavenArtifact arg),
                       :project (.getProject arg),
                       :repository (.getRepository arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.artifact-registry.v1/MavenArtifactName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.artifact-registry.v1/MavenArtifactName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]] [:location [:string {:min 1, :gen/max 1}]]
   [:mavenArtifact [:string {:min 1, :gen/max 1}]]
   [:project [:string {:min 1, :gen/max 1}]]
   [:repository [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.MavenArtifactName"
                          {:gcp.artifact-registry.v1/MavenArtifactName schema})