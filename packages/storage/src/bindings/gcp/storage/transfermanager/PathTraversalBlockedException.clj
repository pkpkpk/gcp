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
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :reason :read-only
      :skipped true
      :timestamp "2026-12-30T13:25:20.697567142Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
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
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.storage.transfermanager/PathTraversalBlockedException
                      res
                      :to-edn)
      res)))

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