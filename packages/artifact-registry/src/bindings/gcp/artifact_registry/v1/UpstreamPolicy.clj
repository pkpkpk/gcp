;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.UpstreamPolicy
  {:doc
     "Artifact policy configuration for the repository contents.\n\nProtobuf type `google.devtools.artifactregistry.v1.UpstreamPolicy`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.UpstreamPolicy"
   :gcp.dev/certification
     {:base-seed 1798842797529
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842797529 :standard 1798842797530 :stress 1798842797531}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:17.533476471Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 UpstreamPolicy
            UpstreamPolicy$Builder]))

(declare from-edn to-edn)

(defn ^UpstreamPolicy from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/UpstreamPolicy arg :from-edn)
  (let [builder (UpstreamPolicy/newBuilder)]
    (when (some? (get arg :id)) (.setId builder (get arg :id)))
    (when (some? (get arg :priority))
      (.setPriority builder (int (get arg :priority))))
    (when (some? (get arg :repository))
      (.setRepository builder (get arg :repository)))
    (.build builder)))

(defn to-edn
  [^UpstreamPolicy arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getId arg)
                         (not= ""))
                  (assoc :id (.getId arg))
                (.getPriority arg) (assoc :priority (.getPriority arg))
                (some->> (.getRepository arg)
                         (not= ""))
                  (assoc :repository (.getRepository arg)))]
      (global/strict! :gcp.artifact-registry.v1/UpstreamPolicy res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Artifact policy configuration for the repository contents.\n\nProtobuf type `google.devtools.artifactregistry.v1.UpstreamPolicy`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/UpstreamPolicy}
   [:id
    {:optional true,
     :doc "The user-provided ID of the upstream policy.\n\n`string id = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:priority
    {:optional true,
     :doc
       "Entries with a greater priority value take precedence in the pull order.\n\n`int32 priority = 3;`"}
    :i32]
   [:repository
    {:optional true,
     :doc
       "A reference to the repository resource, for example:\n`projects/p1/locations/us-central1/repositories/repo1`.\n\n`string repository = 2 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.UpstreamPolicy"
                          {:gcp.artifact-registry.v1/UpstreamPolicy schema})