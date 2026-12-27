;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.VirtualRepositoryConfig
  {:doc
     "<pre>\nVirtual repository configuration.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.VirtualRepositoryConfig}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.VirtualRepositoryConfig"
   :gcp.dev/certification
     {:base-seed 1798404175815
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404175815 :standard 1798404175816 :stress 1798404175817}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:42:57.234914694Z"}}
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
  {:post [(global/strict! :gcp.artifact-registry.v1/VirtualRepositoryConfig
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getUpstreamPoliciesList arg))
        (assoc :upstreamPolicies
          (mapv UpstreamPolicy/to-edn (.getUpstreamPoliciesList arg))))))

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