;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.Tag
  {:doc
     "<pre>\nTags point to a version and represent an alternative name that can be used\nto access the version.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.Tag}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.Tag"
   :gcp.dev/certification
     {:base-seed 1798404244023
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404244023 :standard 1798404244024 :stress 1798404244025}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:44:05.501618602Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 Tag Tag$Builder]))

(declare from-edn to-edn)

(defn ^Tag from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/Tag arg :from-edn)
  (let [builder (Tag/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :version)) (.setVersion builder (get arg :version)))
    (.build builder)))

(defn to-edn
  [^Tag arg]
  {:post [(global/strict! :gcp.artifact-registry.v1/Tag % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getName arg)
               (not= ""))
        (assoc :name (.getName arg))
      (some->> (.getVersion arg)
               (not= ""))
        (assoc :version (.getVersion arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nTags point to a version and represent an alternative name that can be used\nto access the version.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.Tag}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/Tag}
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the tag, for example:\n\"projects/p1/locations/us-central1/repositories/repo1/packages/pkg1/tags/tag1\".\nIf the package part contains slashes, the slashes are escaped.\nThe tag part can only have characters in [a-zA-Z0-9&#92;-._~:&#64;], anything else\nmust be URL encoded.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe name of the tag, for example:\n\"projects/p1/locations/us-central1/repositories/repo1/packages/pkg1/tags/tag1\".\nIf the package part contains slashes, the slashes are escaped.\nThe tag part can only have characters in [a-zA-Z0-9&#92;-._~:&#64;], anything else\nmust be URL encoded.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:version
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the version the tag refers to, for example:\n`projects/p1/locations/us-central1/repositories/repo1/packages/pkg1/versions/sha256:5243811`\nIf the package or version ID parts contain slashes, the slashes are\nescaped.\n</pre>\n\n<code>string version = 2;</code>\n\n@return The version.",
     :setter-doc
       "<pre>\nThe name of the version the tag refers to, for example:\n`projects/p1/locations/us-central1/repositories/repo1/packages/pkg1/versions/sha256:5243811`\nIf the package or version ID parts contain slashes, the slashes are\nescaped.\n</pre>\n\n<code>string version = 2;</code>\n\n@param value The version to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.Tag"
                          {:gcp.artifact-registry.v1/Tag schema})