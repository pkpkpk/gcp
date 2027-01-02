;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.UsageExportLocation
  {:doc
     "The location in Cloud Storage and naming method of the daily usage\nreport. Contains bucket_name and report_name prefix.\n\nProtobuf type `google.cloud.compute.v1.UsageExportLocation`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.UsageExportLocation"
   :gcp.dev/certification
     {:base-seed 1798842831437
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842831437 :standard 1798842831438 :stress 1798842831439}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:51.440745835Z"}}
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
      "The location in Cloud Storage and naming method of the daily usage\nreport. Contains bucket_name and report_name prefix.\n\nProtobuf type `google.cloud.compute.v1.UsageExportLocation`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/UsageExportLocation}
   [:bucketName
    {:optional true,
     :doc
       "The name of an existing bucket in Cloud Storage where the usage report\nobject is stored. The Google Service Account is granted write access to\nthis bucket. This can either be the bucket name by itself, such asexample-bucket, or the bucket name with gs://\nor https://storage.googleapis.com/ in front of it, such\nas gs://example-bucket.\n\n`optional string bucket_name = 283610048;`"}
    [:string {:gen/max 1}]]
   [:reportNamePrefix
    {:optional true,
     :doc
       "An optional prefix for the name of the usage report object stored inbucketName. If not supplied, defaults tousage_gce. The report is stored as a CSV file namedreport_name_prefix_gce_YYYYMMDD.csv whereYYYYMMDD is the day of the usage according to Pacific Time.\nIf you supply a prefix, it should conform to Cloud Storageobject naming\nconventions.\n\n`optional string report_name_prefix = 320198715;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.UsageExportLocation"
                          {:gcp.compute.v1/UsageExportLocation schema})