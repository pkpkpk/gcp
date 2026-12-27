;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.MavenArtifactName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.devtools.artifactregistry.v1.MavenArtifactName"
   :gcp.dev/certification
     {:base-seed 1798404262680
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404262680 :standard 1798404262681 :stress 1798404262682}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:44:24.109156751Z"}}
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
  {:post
     [(global/strict! :gcp.artifact-registry.v1/MavenArtifactName % :to-edn)]}
  (when arg
    (cond-> {:location (.getLocation arg),
             :mavenArtifact (.getMavenArtifact arg),
             :project (.getProject arg),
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
    :gcp/key :gcp.artifact-registry.v1/MavenArtifactName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:mavenArtifact {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:repository {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.MavenArtifactName"
                          {:gcp.artifact-registry.v1/MavenArtifactName schema})