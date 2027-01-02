;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.Tag
  {:doc
     "Tags point to a version and represent an alternative name that can be used\nto access the version.\n\nProtobuf type `google.devtools.artifactregistry.v1.Tag`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.Tag"
   :gcp.dev/certification
     {:base-seed 1798842799761
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842799761 :standard 1798842799762 :stress 1798842799763}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:19.765243890Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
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
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getVersion arg)
                         (not= ""))
                  (assoc :version (.getVersion arg)))]
      (global/strict! :gcp.artifact-registry.v1/Tag res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Tags point to a version and represent an alternative name that can be used\nto access the version.\n\nProtobuf type `google.devtools.artifactregistry.v1.Tag`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/Tag}
   [:name
    {:optional true,
     :doc
       "The name of the tag, for example:\n\"projects/p1/locations/us-central1/repositories/repo1/packages/pkg1/tags/tag1\".\nIf the package part contains slashes, the slashes are escaped.\nThe tag part can only have characters in [a-zA-Z0-9&#92;-._~:&#64;], anything else\nmust be URL encoded.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:version
    {:optional true,
     :doc
       "The name of the version the tag refers to, for example:\n`projects/p1/locations/us-central1/repositories/repo1/packages/pkg1/versions/sha256:5243811`\nIf the package or version ID parts contain slashes, the slashes are\nescaped.\n\n`string version = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.Tag"
                          {:gcp.artifact-registry.v1/Tag schema})