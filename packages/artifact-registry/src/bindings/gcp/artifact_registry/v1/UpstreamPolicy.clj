;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.UpstreamPolicy
  {:doc
     "<pre>\nArtifact policy configuration for the repository contents.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpstreamPolicy}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.UpstreamPolicy"
   :gcp.dev/certification
     {:base-seed 1798637249503
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637249503 :standard 1798637249504 :stress 1798637249505}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:29.506557200Z"}}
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
      "<pre>\nArtifact policy configuration for the repository contents.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpstreamPolicy}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/UpstreamPolicy}
   [:id
    {:optional true,
     :getter-doc
       "<pre>\nThe user-provided ID of the upstream policy.\n</pre>\n\n<code>string id = 1;</code>\n\n@return The id.",
     :setter-doc
       "<pre>\nThe user-provided ID of the upstream policy.\n</pre>\n\n<code>string id = 1;</code>\n\n@param value The id to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:priority
    {:optional true,
     :getter-doc
       "<pre>\nEntries with a greater priority value take precedence in the pull order.\n</pre>\n\n<code>int32 priority = 3;</code>\n\n@return The priority.",
     :setter-doc
       "<pre>\nEntries with a greater priority value take precedence in the pull order.\n</pre>\n\n<code>int32 priority = 3;</code>\n\n@param value The priority to set.\n@return This builder for chaining."}
    :i32]
   [:repository
    {:optional true,
     :getter-doc
       "<pre>\nA reference to the repository resource, for example:\n`projects/p1/locations/us-central1/repositories/repo1`.\n</pre>\n\n<code>string repository = 2 [(.google.api.resource_reference) = { ... }</code>\n\n@return The repository.",
     :setter-doc
       "<pre>\nA reference to the repository resource, for example:\n`projects/p1/locations/us-central1/repositories/repo1`.\n</pre>\n\n<code>string repository = 2 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The repository to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.UpstreamPolicy"
                          {:gcp.artifact-registry.v1/UpstreamPolicy schema})