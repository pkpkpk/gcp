;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.transfermanager.BucketNameMismatchException
  {:doc nil
   :file-git-sha "4e9ecb0e2b929248d0ccb6c77719754f0c622ebb"
   :fqcn "com.google.cloud.storage.transfermanager.BucketNameMismatchException"
   :gcp.dev/certification
     {:base-seed 0
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :reason :read-only
      :skipped true
      :timestamp "2026-12-30T13:25:20.485766701Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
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
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.storage.transfermanager/BucketNameMismatchException
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :read-only,
    :gcp/key :gcp.storage.transfermanager/BucketNameMismatchException}])

(global/include-registry!
  "gcp.storage.transfermanager.BucketNameMismatchException"
  {:gcp.storage.transfermanager/BucketNameMismatchException schema})