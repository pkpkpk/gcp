;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.Package
  {:doc
     "Packages are named collections of versions.\n\nProtobuf type `google.devtools.artifactregistry.v1.Package`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.Package"
   :gcp.dev/certification
     {:base-seed 1798842801393
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842801393 :standard 1798842801394 :stress 1798842801395}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:21.403579780Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 Package$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^com.google.devtools.artifactregistry.v1.Package from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/Package arg :from-edn)
  (let [builder (com.google.devtools.artifactregistry.v1.Package/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :displayName))
      (.setDisplayName builder (get arg :displayName)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^com.google.devtools.artifactregistry.v1.Package arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAnnotationsMap arg)) (assoc :annotations
                                                 (global/keywordize-keys
                                                   (.getAnnotationsMap arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getDisplayName arg)
                         (not= ""))
                  (assoc :displayName (.getDisplayName arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg))))]
      (global/strict! :gcp.artifact-registry.v1/Package res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Packages are named collections of versions.\n\nProtobuf type `google.devtools.artifactregistry.v1.Package`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/Package}
   [:annotations
    {:optional true,
     :doc
       "Optional. Client specified annotations.\n\n`map<string, string> annotations = 7 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:createTime
    {:optional true,
     :doc
       "The time when the package was created.\n\n`.google.protobuf.Timestamp create_time = 5;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:displayName
    {:optional true,
     :doc "The display name of the package.\n\n`string display_name = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "The name of the package, for example:\n`projects/p1/locations/us-central1/repositories/repo1/packages/pkg1`.\nIf the package ID part contains slashes, the slashes are escaped.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :doc
       "The time when the package was last updated. This includes publishing a new\nversion of the package.\n\n`.google.protobuf.Timestamp update_time = 6;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.artifact-registry.v1.Package"
                          {:gcp.artifact-registry.v1/Package schema})