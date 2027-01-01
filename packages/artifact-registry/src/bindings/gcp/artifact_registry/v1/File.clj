;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.File
  {:doc
     "<pre>\nFiles store content that is potentially associated with Packages or Versions.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.File}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.File"
   :gcp.dev/certification
     {:base-seed 1798637250248
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637250248 :standard 1798637250249 :stress 1798637250250}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:30.279251576Z"}}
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
      "<pre>\nFiles store content that is potentially associated with Packages or Versions.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.File}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/File}
   [:annotations
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Client specified annotations.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 9 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. Client specified annotations.\n</pre>\n\n<code>map&lt;string, string&gt; annotations = 9 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the File was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:fetchTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the last attempt to refresh the file's data was\nmade. Only set when the repository is remote.\n</pre>\n\n<code>.google.protobuf.Timestamp fetch_time = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The fetchTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:hashes
    {:optional true,
     :getter-doc
       "<pre>\nThe hashes of the file content.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.Hash hashes = 4;</code>",
     :setter-doc
       "<pre>\nThe hashes of the file content.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.Hash hashes = 4;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Hash]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the file, for example:\n`projects/p1/locations/us-central1/repositories/repo1/files/a%2Fb%2Fc.txt`.\nIf the file ID part contains slashes, they are escaped.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe name of the file, for example:\n`projects/p1/locations/us-central1/repositories/repo1/files/a%2Fb%2Fc.txt`.\nIf the file ID part contains slashes, they are escaped.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:owner
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the Package or Version that owns this file, if any.\n</pre>\n\n<code>string owner = 7;</code>\n\n@return The owner.",
     :setter-doc
       "<pre>\nThe name of the Package or Version that owns this file, if any.\n</pre>\n\n<code>string owner = 7;</code>\n\n@param value The owner to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:sizeBytes
    {:optional true,
     :getter-doc
       "<pre>\nThe size of the File in bytes.\n</pre>\n\n<code>int64 size_bytes = 3;</code>\n\n@return The sizeBytes.",
     :setter-doc
       "<pre>\nThe size of the File in bytes.\n</pre>\n\n<code>int64 size_bytes = 3;</code>\n\n@param value The sizeBytes to set.\n@return This builder for chaining."}
    :i64]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the File was last updated.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.artifact-registry.v1.File"
                          {:gcp.artifact-registry.v1/File schema})