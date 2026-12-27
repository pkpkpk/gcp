;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.transfermanager.BucketNameMismatchException
  {:doc nil
   :file-git-sha "4e9ecb0e2b929248d0ccb6c77719754f0c622ebb"
   :fqcn "com.google.cloud.storage.transfermanager.BucketNameMismatchException"
   :gcp.dev/certification
     {:base-seed 0
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :reason :read-only
      :skipped true
      :timestamp "2026-12-27T22:29:17.786143098Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.storage.transfermanager
            BucketNameMismatchException]))

(declare from-edn to-edn)

(defn ^BucketNameMismatchException from-edn
  [arg]
  (throw
    (Exception.
      "Class com.google.cloud.storage.transfermanager.BucketNameMismatchException is read-only")))

(defn to-edn
  [^BucketNameMismatchException arg]
  {:post [(global/strict!
            :gcp.storage.transfermanager/BucketNameMismatchException
            %
            :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :read-only,
    :gcp/key :gcp.storage.transfermanager/BucketNameMismatchException}])

(global/include-registry!
  "gcp.storage.transfermanager.BucketNameMismatchException"
  {:gcp.storage.transfermanager/BucketNameMismatchException schema})