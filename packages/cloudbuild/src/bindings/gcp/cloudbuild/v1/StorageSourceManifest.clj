;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.StorageSourceManifest
  {:doc
     "Location of the source manifest in Cloud Storage.\nThis feature is in Preview; see description\n[here](https://github.com/GoogleCloudPlatform/cloud-builders/tree/master/gcs-fetcher).\n\nProtobuf type `google.devtools.cloudbuild.v1.StorageSourceManifest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.StorageSourceManifest"
   :gcp.dev/certification
     {:base-seed 1798854185708
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854185708 :standard 1798854185709 :stress 1798854185710}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:05.711812610Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 StorageSourceManifest
            StorageSourceManifest$Builder]))

(declare from-edn to-edn)

(defn ^StorageSourceManifest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/StorageSourceManifest arg :from-edn)
  (let [builder (StorageSourceManifest/newBuilder)]
    (when (some? (get arg :bucket)) (.setBucket builder (get arg :bucket)))
    (when (some? (get arg :generation))
      (.setGeneration builder (long (get arg :generation))))
    (when (some? (get arg :object)) (.setObject builder (get arg :object)))
    (.build builder)))

(defn to-edn
  [^StorageSourceManifest arg]
  (when arg
    (let [res (cond-> {:bucket (.getBucket arg), :object (.getObject arg)}
                (.getGeneration arg) (assoc :generation (.getGeneration arg)))]
      (global/strict! :gcp.cloudbuild.v1/StorageSourceManifest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Location of the source manifest in Cloud Storage.\nThis feature is in Preview; see description\n[here](https://github.com/GoogleCloudPlatform/cloud-builders/tree/master/gcs-fetcher).\n\nProtobuf type `google.devtools.cloudbuild.v1.StorageSourceManifest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/StorageSourceManifest}
   [:bucket
    {:doc
       "Required. Cloud Storage bucket containing the source manifest (see [Bucket\nName\nRequirements](https://cloud.google.com/storage/docs/bucket-naming#requirements)).\n\n`string bucket = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:generation
    {:optional true,
     :doc
       "Cloud Storage generation for the object. If the generation is\nomitted, the latest generation will be used.\n\n`int64 generation = 3;`"}
    :i64]
   [:object
    {:doc
       "Required. Cloud Storage object containing the source manifest.\n\nThis object must be a JSON file.\n\n`string object = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.StorageSourceManifest"
                          {:gcp.cloudbuild.v1/StorageSourceManifest schema})