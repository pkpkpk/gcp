;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.GoModule
  {:doc
     "<pre>\nGoModule represents a Go module.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.GoModule}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.GoModule"
   :gcp.dev/certification
     {:base-seed 1798637248946
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637248946 :standard 1798637248947 :stress 1798637248948}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:28.951604124Z"}}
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
      "<pre>\nGoModule represents a Go module.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.GoModule}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/GoModule}
   [:createTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the Go module is created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The createTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe resource name of a Go module.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe resource name of a Go module.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the Go module is updated.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:version
    {:optional true,
     :getter-doc
       "<pre>\nThe version of the Go module. Must be a valid canonical version as defined\nin https://go.dev/ref/mod#glos-canonical-version.\n</pre>\n\n<code>string version = 2;</code>\n\n@return The version.",
     :setter-doc
       "<pre>\nThe version of the Go module. Must be a valid canonical version as defined\nin https://go.dev/ref/mod#glos-canonical-version.\n</pre>\n\n<code>string version = 2;</code>\n\n@param value The version to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.GoModule"
                          {:gcp.artifact-registry.v1/GoModule schema})