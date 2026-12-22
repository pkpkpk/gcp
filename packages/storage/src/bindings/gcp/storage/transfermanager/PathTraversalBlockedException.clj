;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.transfermanager.PathTraversalBlockedException
  {:doc
     "Exception thrown when a download is blocked because the object name would result in a path\ntraversal outside the target directory."
   :file-git-sha "18edcc267590ada60d53e6cc922e71d29c8543fd"
   :fqcn "com.google.cloud.storage.transfermanager.PathTraversalBlockedException"
   :gcp.dev/certification
     {:base-seed 0
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :reason :read-only
      :skipped true
      :timestamp "2026-12-22T13:05:50.544187372Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.storage.transfermanager
            PathTraversalBlockedException]))

(declare from-edn to-edn)

(defn ^PathTraversalBlockedException from-edn
  [arg]
  (throw
    (Exception.
      "Class com.google.cloud.storage.transfermanager.PathTraversalBlockedException is read-only")))

(defn to-edn
  [^PathTraversalBlockedException arg]
  {:post [(global/strict!
            :gcp.storage.transfermanager/PathTraversalBlockedException
            %
            :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "Exception thrown when a download is blocked because the object name would result in a path\ntraversal outside the target directory.",
    :gcp/category :read-only,
    :gcp/key :gcp.storage.transfermanager/PathTraversalBlockedException}])

(global/include-registry!
  "gcp.storage.transfermanager.PathTraversalBlockedException"
  {:gcp.storage.transfermanager/PathTraversalBlockedException schema})