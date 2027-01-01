;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.StorageSource
  {:doc
     "<pre>\nLocation of the source in an archive file in Google Cloud Storage.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.StorageSource}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.StorageSource"
   :gcp.dev/certification
     {:base-seed 1798637212744
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637212744 :standard 1798637212745 :stress 1798637212746}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:52.748013011Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 StorageSource StorageSource$Builder]))

(declare from-edn to-edn)

(defn ^StorageSource from-edn
  [arg]
  (global/strict! :gcp.run.v2/StorageSource arg :from-edn)
  (let [builder (StorageSource/newBuilder)]
    (when (some? (get arg :bucket)) (.setBucket builder (get arg :bucket)))
    (when (some? (get arg :generation))
      (.setGeneration builder (long (get arg :generation))))
    (when (some? (get arg :object)) (.setObject builder (get arg :object)))
    (.build builder)))

(defn to-edn
  [^StorageSource arg]
  (when arg
    (let [res (cond-> {:bucket (.getBucket arg), :object (.getObject arg)}
                (.getGeneration arg) (assoc :generation (.getGeneration arg)))]
      (global/strict! :gcp.run.v2/StorageSource res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nLocation of the source in an archive file in Google Cloud Storage.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.StorageSource}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/StorageSource}
   [:bucket
    {:getter-doc
       "<pre>\nRequired. Google Cloud Storage bucket containing the source (see\n[Bucket Name\nRequirements](https://cloud.google.com/storage/docs/bucket-naming#requirements)).\n</pre>\n\n<code>string bucket = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The bucket.",
     :setter-doc
       "<pre>\nRequired. Google Cloud Storage bucket containing the source (see\n[Bucket Name\nRequirements](https://cloud.google.com/storage/docs/bucket-naming#requirements)).\n</pre>\n\n<code>string bucket = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The bucket to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:generation
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Google Cloud Storage generation for the object. If the generation\nis omitted, the latest generation will be used.\n</pre>\n\n<code>int64 generation = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The generation.",
     :setter-doc
       "<pre>\nOptional. Google Cloud Storage generation for the object. If the generation\nis omitted, the latest generation will be used.\n</pre>\n\n<code>int64 generation = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The generation to set.\n@return This builder for chaining."}
    :i64]
   [:object
    {:getter-doc
       "<pre>\nRequired. Google Cloud Storage object containing the source.\n\nThis object must be a gzipped archive file (`.tar.gz`) containing source to\nbuild.\n</pre>\n\n<code>string object = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The object.",
     :setter-doc
       "<pre>\nRequired. Google Cloud Storage object containing the source.\n\nThis object must be a gzipped archive file (`.tar.gz`) containing source to\nbuild.\n</pre>\n\n<code>string object = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The object to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.StorageSource"
                          {:gcp.run.v2/StorageSource schema})