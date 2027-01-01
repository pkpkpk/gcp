;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.UsageExportLocation
  {:doc
     "<pre>\nThe location in Cloud Storage and naming method of the daily usage\nreport. Contains bucket_name and report_name prefix.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.UsageExportLocation}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.UsageExportLocation"
   :gcp.dev/certification
     {:base-seed 1798810104676
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810104676 :standard 1798810104677 :stress 1798810104678}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:24.679227739Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 UsageExportLocation
            UsageExportLocation$Builder]))

(declare from-edn to-edn)

(defn ^UsageExportLocation from-edn
  [arg]
  (global/strict! :gcp.compute.v1/UsageExportLocation arg :from-edn)
  (let [builder (UsageExportLocation/newBuilder)]
    (when (some? (get arg :bucketName))
      (.setBucketName builder (get arg :bucketName)))
    (when (some? (get arg :reportNamePrefix))
      (.setReportNamePrefix builder (get arg :reportNamePrefix)))
    (.build builder)))

(defn to-edn
  [^UsageExportLocation arg]
  (when arg
    (let [res (cond-> {}
                (.hasBucketName arg) (assoc :bucketName (.getBucketName arg))
                (.hasReportNamePrefix arg) (assoc :reportNamePrefix
                                             (.getReportNamePrefix arg)))]
      (global/strict! :gcp.compute.v1/UsageExportLocation res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe location in Cloud Storage and naming method of the daily usage\nreport. Contains bucket_name and report_name prefix.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.UsageExportLocation}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/UsageExportLocation}
   [:bucketName
    {:optional true,
     :getter-doc
       "<pre>\nThe name of an existing bucket in Cloud Storage where the usage report\nobject is stored. The Google Service Account is granted write access to\nthis bucket. This can either be the bucket name by itself, such asexample-bucket, or the bucket name with gs://\nor https://storage.googleapis.com/ in front of it, such\nas gs://example-bucket.\n</pre>\n\n<code>optional string bucket_name = 283610048;</code>\n\n@return The bucketName.",
     :setter-doc
       "<pre>\nThe name of an existing bucket in Cloud Storage where the usage report\nobject is stored. The Google Service Account is granted write access to\nthis bucket. This can either be the bucket name by itself, such asexample-bucket, or the bucket name with gs://\nor https://storage.googleapis.com/ in front of it, such\nas gs://example-bucket.\n</pre>\n\n<code>optional string bucket_name = 283610048;</code>\n\n@param value The bucketName to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:reportNamePrefix
    {:optional true,
     :getter-doc
       "<pre>\nAn optional prefix for the name of the usage report object stored inbucketName. If not supplied, defaults tousage_gce. The report is stored as a CSV file namedreport_name_prefix_gce_YYYYMMDD.csv whereYYYYMMDD is the day of the usage according to Pacific Time.\nIf you supply a prefix, it should conform to Cloud Storageobject naming\nconventions.\n</pre>\n\n<code>optional string report_name_prefix = 320198715;</code>\n\n@return The reportNamePrefix.",
     :setter-doc
       "<pre>\nAn optional prefix for the name of the usage report object stored inbucketName. If not supplied, defaults tousage_gce. The report is stored as a CSV file namedreport_name_prefix_gce_YYYYMMDD.csv whereYYYYMMDD is the day of the usage according to Pacific Time.\nIf you supply a prefix, it should conform to Cloud Storageobject naming\nconventions.\n</pre>\n\n<code>optional string report_name_prefix = 320198715;</code>\n\n@param value The reportNamePrefix to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.UsageExportLocation"
                          {:gcp.compute.v1/UsageExportLocation schema})