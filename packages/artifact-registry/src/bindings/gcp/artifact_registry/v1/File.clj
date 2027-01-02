;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.File
  {:doc
     "Files store content that is potentially associated with Packages or Versions.\n\nProtobuf type `google.devtools.artifactregistry.v1.File`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.File"
   :gcp.dev/certification
     {:base-seed 1798842798560
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842798560 :standard 1798842798561 :stress 1798842798562}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:18.596796344Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.artifact-registry.v1.Hash :as Hash]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 File File$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^File from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/File arg :from-edn)
  (let [builder (File/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :fetchTime))
      (.setFetchTime builder
                     (protobuf/Timestamp-from-edn (get arg :fetchTime))))
    (when (seq (get arg :hashes))
      (.addAllHashes builder (mapv Hash/from-edn (get arg :hashes))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :owner)) (.setOwner builder (get arg :owner)))
    (when (some? (get arg :sizeBytes))
      (.setSizeBytes builder (long (get arg :sizeBytes))))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^File arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAnnotationsMap arg)) (assoc :annotations
                                                 (global/keywordize-keys
                                                   (.getAnnotationsMap arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (.hasFetchTime arg) (assoc :fetchTime
                                      (protobuf/Timestamp-to-edn (.getFetchTime
                                                                   arg)))
                (seq (.getHashesList arg))
                  (assoc :hashes (mapv Hash/to-edn (.getHashesList arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getOwner arg)
                         (not= ""))
                  (assoc :owner (.getOwner arg))
                (.getSizeBytes arg) (assoc :sizeBytes (.getSizeBytes arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg))))]
      (global/strict! :gcp.artifact-registry.v1/File res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Files store content that is potentially associated with Packages or Versions.\n\nProtobuf type `google.devtools.artifactregistry.v1.File`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/File}
   [:annotations
    {:optional true,
     :doc
       "Optional. Client specified annotations.\n\n`map<string, string> annotations = 9 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time when the File was created.\n\n`.google.protobuf.Timestamp create_time = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:fetchTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time when the last attempt to refresh the file's data was\nmade. Only set when the repository is remote.\n\n`.google.protobuf.Timestamp fetch_time = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:hashes
    {:optional true,
     :doc
       "The hashes of the file content.\n\n`repeated .google.devtools.artifactregistry.v1.Hash hashes = 4;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Hash]]
   [:name
    {:optional true,
     :doc
       "The name of the file, for example:\n`projects/p1/locations/us-central1/repositories/repo1/files/a%2Fb%2Fc.txt`.\nIf the file ID part contains slashes, they are escaped.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:owner
    {:optional true,
     :doc
       "The name of the Package or Version that owns this file, if any.\n\n`string owner = 7;`"}
    [:string {:min 1, :gen/max 1}]]
   [:sizeBytes
    {:optional true,
     :doc "The size of the File in bytes.\n\n`int64 size_bytes = 3;`"} :i64]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time when the File was last updated.\n\n`.google.protobuf.Timestamp update_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.artifact-registry.v1.File"
                          {:gcp.artifact-registry.v1/File schema})