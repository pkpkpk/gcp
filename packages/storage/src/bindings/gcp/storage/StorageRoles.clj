;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.StorageRoles
  {:doc
     "IAM roles specific to Storage. An overview of the permissions available to Storage and the\ncapabilities they grant can be found in the <a\nhref=\"https://cloud.google.com/storage/docs/access-control/iam\">Google Cloud Storage IAM\ndocumentation.</a>"
   :file-git-sha "de7aa84951f2a0392d47cdf31b5cd69bb94a1d53"
   :fqcn "com.google.cloud.storage.StorageRoles"
   :gcp.dev/certification
     {:base-seed 0
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :reason :write-only
      :skipped true
      :timestamp "2026-12-30T13:25:20.455845153Z"}}
  (:refer-clojure :only [case declare defn first keys])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.storage StorageRoles]))

(declare from-edn to-edn)

(defn ^StorageRoles from-edn
  [arg]
  (global/strict! :gcp.storage/StorageRoles arg :from-edn)
  (case (first (keys arg))
    :objectViewer (StorageRoles/objectViewer)
    :legacyBucketReader (StorageRoles/legacyBucketReader)
    :objectAdmin (StorageRoles/objectAdmin)
    :objectCreator (StorageRoles/objectCreator)
    :legacyBucketWriter (StorageRoles/legacyBucketWriter)
    :admin (StorageRoles/admin)
    :legacyObjectOwner (StorageRoles/legacyObjectOwner)
    :legacyBucketOwner (StorageRoles/legacyBucketOwner)
    :legacyObjectReader (StorageRoles/legacyObjectReader)))

(def schema
  [:or
   {:closed true,
    :doc
      "IAM roles specific to Storage. An overview of the permissions available to Storage and the\ncapabilities they grant can be found in the <a\nhref=\"https://cloud.google.com/storage/docs/access-control/iam\">Google Cloud Storage IAM\ndocumentation.</a>",
    :gcp/category :factory,
    :gcp/key :gcp.storage/StorageRoles}
   [:map
    {:closed true,
     :doc
       "Grants the following permissions:\n\n<ul>\n  <li>storage.buckets.*\n  <li>storage.objects.*\n</ul>"}
    [:admin :nil]]
   [:map
    {:closed true,
     :doc
       "Grants the following permissions:\n\n<ul>\n  <li>storage.objects.list\n  <li>storage.objects.get\n</ul>"}
    [:objectViewer :nil]]
   [:map
    {:closed true,
     :doc
       "Grants the following permissions:\n\n<ul>\n  <li>storage.objects.create\n</ul>"}
    [:objectCreator :nil]]
   [:map
    {:closed true,
     :doc
       "Grants the following permissions:\n\n<ul>\n  <li>storage.objects.*\n</ul>"}
    [:objectAdmin :nil]]
   [:map
    {:closed true,
     :doc
       "Grants the following permissions:\n\n<ul>\n  <li>storage.buckets.get\n  <li>storage.buckets.update\n  <li>storage.buckets.setIamPolicy\n  <li>storage.buckets.getIamPolicy\n  <li>storage.objects.list\n  <li>storage.objects.create\n  <li>storage.objects.delete\n</ul>"}
    [:legacyBucketOwner :nil]]
   [:map
    {:closed true,
     :doc
       "Grants the following permissions:\n\n<ul>\n  <li>storage.buckets.get\n  <li>storage.objects.list\n  <li>storage.objects.create\n  <li>storage.objects.delete\n</ul>"}
    [:legacyBucketWriter :nil]]
   [:map
    {:closed true,
     :doc
       "Grants the following permissions:\n\n<ul>\n  <li>storage.buckets.get\n  <li>storage.objects.list\n</ul>"}
    [:legacyBucketReader :nil]]
   [:map
    {:closed true,
     :doc
       "Grants the following permissions:\n\n<ul>\n  <li>storage.objects.get\n  <li>storage.objects.update\n  <li>storage.objects.getIamPolicy\n  <li>storage.objects.setIamPolicy\n</ul>"}
    [:legacyObjectOwner :nil]]
   [:map
    {:closed true,
     :doc
       "Grants the following permissions:\n\n<ul>\n  <li>storage.objects.get\n</ul>"}
    [:legacyObjectReader :nil]]])

(global/include-registry! "gcp.storage.StorageRoles"
                          {:gcp.storage/StorageRoles schema})