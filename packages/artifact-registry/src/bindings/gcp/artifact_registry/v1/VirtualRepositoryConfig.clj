;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.VirtualRepositoryConfig
  {:doc
     "<pre>\nVirtual repository configuration.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.VirtualRepositoryConfig}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.VirtualRepositoryConfig"
   :gcp.dev/certification
     {:base-seed 1798637249531
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637249531 :standard 1798637249532 :stress 1798637249533}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:29.535426447Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.artifact-registry.v1.UpstreamPolicy :as UpstreamPolicy]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 VirtualRepositoryConfig
            VirtualRepositoryConfig$Builder]))

(declare from-edn to-edn)

(defn ^VirtualRepositoryConfig from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/VirtualRepositoryConfig
                  arg
                  :from-edn)
  (let [builder (VirtualRepositoryConfig/newBuilder)]
    (when (seq (get arg :upstreamPolicies))
      (.addAllUpstreamPolicies builder
                               (mapv UpstreamPolicy/from-edn
                                 (get arg :upstreamPolicies))))
    (.build builder)))

(defn to-edn
  [^VirtualRepositoryConfig arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getUpstreamPoliciesList arg))
                  (assoc :upstreamPolicies
                    (mapv UpstreamPolicy/to-edn
                      (.getUpstreamPoliciesList arg))))]
      (global/strict! :gcp.artifact-registry.v1/VirtualRepositoryConfig
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nVirtual repository configuration.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.VirtualRepositoryConfig}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/VirtualRepositoryConfig}
   [:upstreamPolicies
    {:optional true,
     :getter-doc
       "<pre>\nPolicies that configure the upstream artifacts distributed by the Virtual\nRepository. Upstream policies cannot be set on a standard repository.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.UpstreamPolicy upstream_policies = 1;\n</code>",
     :setter-doc
       "<pre>\nPolicies that configure the upstream artifacts distributed by the Virtual\nRepository. Upstream policies cannot be set on a standard repository.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.UpstreamPolicy upstream_policies = 1;\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.artifact-registry.v1/UpstreamPolicy]]])

(global/include-registry! "gcp.artifact-registry.v1.VirtualRepositoryConfig"
                          {:gcp.artifact-registry.v1/VirtualRepositoryConfig
                             schema})