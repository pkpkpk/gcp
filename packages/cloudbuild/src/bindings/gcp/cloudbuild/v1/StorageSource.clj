;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.StorageSource
  {:doc
     "Location of the source in an archive file in Cloud Storage.\n\nProtobuf type `google.devtools.cloudbuild.v1.StorageSource`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.StorageSource"
   :gcp.dev/certification
     {:base-seed 1798854185674
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854185674 :standard 1798854185675 :stress 1798854185676}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:05.679555463Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 StorageSource StorageSource$Builder
            StorageSource$SourceFetcher]))

(declare from-edn to-edn SourceFetcher-from-edn SourceFetcher-to-edn)

(def SourceFetcher-schema
  [:enum
   {:closed true,
    :doc
      "Specifies the tool to fetch the source file for the build.\n\nProtobuf enum `google.devtools.cloudbuild.v1.StorageSource.SourceFetcher`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/StorageSource.SourceFetcher}
   "SOURCE_FETCHER_UNSPECIFIED" "GSUTIL" "GCS_FETCHER"])

(defn ^StorageSource from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/StorageSource arg :from-edn)
  (let [builder (StorageSource/newBuilder)]
    (when (some? (get arg :bucket)) (.setBucket builder (get arg :bucket)))
    (when (some? (get arg :generation))
      (.setGeneration builder (long (get arg :generation))))
    (when (some? (get arg :object)) (.setObject builder (get arg :object)))
    (when (some? (get arg :sourceFetcher))
      (.setSourceFetcher builder
                         (StorageSource$SourceFetcher/valueOf
                           (get arg :sourceFetcher))))
    (.build builder)))

(defn to-edn
  [^StorageSource arg]
  (when arg
    (let [res (cond-> {:object (.getObject arg)}
                (some->> (.getBucket arg)
                         (not= ""))
                  (assoc :bucket (.getBucket arg))
                (.getGeneration arg) (assoc :generation (.getGeneration arg))
                (.getSourceFetcher arg) (assoc :sourceFetcher
                                          (.name (.getSourceFetcher arg))))]
      (global/strict! :gcp.cloudbuild.v1/StorageSource res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Location of the source in an archive file in Cloud Storage.\n\nProtobuf type `google.devtools.cloudbuild.v1.StorageSource`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/StorageSource}
   [:bucket
    {:optional true,
     :doc
       "Cloud Storage bucket containing the source (see\n[Bucket Name\nRequirements](https://cloud.google.com/storage/docs/bucket-naming#requirements)).\n\n`string bucket = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:generation
    {:optional true,
     :doc
       "Optional. Cloud Storage generation for the object. If the generation is\nomitted, the latest generation will be used.\n\n`int64 generation = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i64]
   [:object
    {:doc
       "Required. Cloud Storage object containing the source.\n\nThis object must be a zipped (`.zip`) or gzipped archive file (`.tar.gz`)\ncontaining source to build.\n\n`string object = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:sourceFetcher
    {:optional true,
     :doc
       "Optional. Option to specify the tool to fetch the source file for the\nbuild.\n\n`.google.devtools.cloudbuild.v1.StorageSource.SourceFetcher source_fetcher = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:enum {:closed true} "SOURCE_FETCHER_UNSPECIFIED" "GSUTIL"
     "GCS_FETCHER"]]])

(global/include-registry! "gcp.cloudbuild.v1.StorageSource"
                          {:gcp.cloudbuild.v1/StorageSource schema,
                           :gcp.cloudbuild.v1/StorageSource.SourceFetcher
                             SourceFetcher-schema})