;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.GoModule
  {:doc
     "GoModule represents a Go module.\n\nProtobuf type `google.devtools.artifactregistry.v1.GoModule`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.GoModule"
   :gcp.dev/certification
     {:base-seed 1798842796650
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842796650 :standard 1798842796651 :stress 1798842796652}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:16.656519248Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 GoModule GoModule$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^GoModule from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/GoModule arg :from-edn)
  (let [builder (GoModule/newBuilder)]
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (when (some? (get arg :version)) (.setVersion builder (get arg :version)))
    (.build builder)))

(defn to-edn
  [^GoModule arg]
  (when arg
    (let [res (cond-> {}
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg)))
                (some->> (.getVersion arg)
                         (not= ""))
                  (assoc :version (.getVersion arg)))]
      (global/strict! :gcp.artifact-registry.v1/GoModule res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "GoModule represents a Go module.\n\nProtobuf type `google.devtools.artifactregistry.v1.GoModule`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/GoModule}
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time when the Go module is created.\n\n`.google.protobuf.Timestamp create_time = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:name
    {:optional true,
     :doc "The resource name of a Go module.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time when the Go module is updated.\n\n`.google.protobuf.Timestamp update_time = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:version
    {:optional true,
     :doc
       "The version of the Go module. Must be a valid canonical version as defined\nin https://go.dev/ref/mod#glos-canonical-version.\n\n`string version = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.GoModule"
                          {:gcp.artifact-registry.v1/GoModule schema})