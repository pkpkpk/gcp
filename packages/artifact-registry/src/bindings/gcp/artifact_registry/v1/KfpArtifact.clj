;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.KfpArtifact
  {:doc
     "<pre>\nA detailed representation of a KFP artifact.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.KfpArtifact}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.KfpArtifact"
   :gcp.dev/certification
     {:base-seed 1798637251526
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637251526 :standard 1798637251527 :stress 1798637251528}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:31.530090149Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 KfpArtifact
            KfpArtifact$Builder]))

(declare from-edn to-edn)

(defn ^KfpArtifact from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/KfpArtifact arg :from-edn)
  (let [builder (KfpArtifact/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :version)) (.setVersion builder (get arg :version)))
    (.build builder)))

(defn to-edn
  [^KfpArtifact arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getVersion arg)
                         (not= ""))
                  (assoc :version (.getVersion arg)))]
      (global/strict! :gcp.artifact-registry.v1/KfpArtifact res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA detailed representation of a KFP artifact.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.KfpArtifact}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/KfpArtifact}
   [:name
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Resource name of the KFP artifact. Since users don't directly\ninteract with this resource, the name will be derived from the associated\nversion. For example, when version = \".../versions/sha256:abcdef...\", the\nname will be \".../kfpArtifacts/sha256:abcdef...\".\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The name."}
    [:string {:min 1, :gen/max 1}]]
   [:version
    {:optional true,
     :getter-doc
       "<pre>\nThe version associated with the KFP artifact. Must follow the Semantic\nVersioning standard.\n</pre>\n\n<code>string version = 2;</code>\n\n@return The version.",
     :setter-doc
       "<pre>\nThe version associated with the KFP artifact. Must follow the Semantic\nVersioning standard.\n</pre>\n\n<code>string version = 2;</code>\n\n@param value The version to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.KfpArtifact"
                          {:gcp.artifact-registry.v1/KfpArtifact schema})