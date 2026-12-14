;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.transfermanager.BucketNameMismatchException
  {:doc nil
   :file-git-sha "4e9ecb0e2b929248d0ccb6c77719754f0c622ebb"
   :fqcn "com.google.cloud.storage.transfermanager.BucketNameMismatchException"
   :gcp.dev/certification
     {:base-seed 0
      :manifest "327e08ee-f348-581a-a49a-afb43d061c07"
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :reason :read-only
      :skipped true
      :timestamp "2026-12-13T15:12:12.327100615Z"}}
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