;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.StorageRoles
  {:doc
     "IAM roles specific to Storage. An overview of the permissions available to Storage and the\ncapabilities they grant can be found in the Google Cloud Storage IAM documentation. (https://cloud.google.com/storage/docs/access-control/iam)"
   :file-git-sha "de7aa84951f2a0392d47cdf31b5cd69bb94a1d53"
   :fqcn "com.google.cloud.storage.StorageRoles"
   :gcp.dev/certification
     {:base-seed 0
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :reason :write-only
      :skipped true
      :timestamp "2027-01-01T22:34:58.828251905Z"}}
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
      "IAM roles specific to Storage. An overview of the permissions available to Storage and the\ncapabilities they grant can be found in the Google Cloud Storage IAM documentation. (https://cloud.google.com/storage/docs/access-control/iam)",
    :gcp/category :factory,
    :gcp/key :gcp.storage/StorageRoles}
   [:map
    {:closed true,
     :doc
       "Grants the following permissions:\n\n- storage.buckets.*\n\n- storage.objects.*"}
    [:admin :nil]]
   [:map
    {:closed true,
     :doc
       "Grants the following permissions:\n\n- storage.objects.list\n\n- storage.objects.get"}
    [:objectViewer :nil]]
   [:map
    {:closed true,
     :doc "Grants the following permissions:\n\n- storage.objects.create"}
    [:objectCreator :nil]]
   [:map
    {:closed true,
     :doc "Grants the following permissions:\n\n- storage.objects.*"}
    [:objectAdmin :nil]]
   [:map
    {:closed true,
     :doc
       "Grants the following permissions:\n\n- storage.buckets.get\n\n- storage.buckets.update\n\n- storage.buckets.setIamPolicy\n\n- storage.buckets.getIamPolicy\n\n- storage.objects.list\n\n- storage.objects.create\n\n- storage.objects.delete"}
    [:legacyBucketOwner :nil]]
   [:map
    {:closed true,
     :doc
       "Grants the following permissions:\n\n- storage.buckets.get\n\n- storage.objects.list\n\n- storage.objects.create\n\n- storage.objects.delete"}
    [:legacyBucketWriter :nil]]
   [:map
    {:closed true,
     :doc
       "Grants the following permissions:\n\n- storage.buckets.get\n\n- storage.objects.list"}
    [:legacyBucketReader :nil]]
   [:map
    {:closed true,
     :doc
       "Grants the following permissions:\n\n- storage.objects.get\n\n- storage.objects.update\n\n- storage.objects.getIamPolicy\n\n- storage.objects.setIamPolicy"}
    [:legacyObjectOwner :nil]]
   [:map
    {:closed true,
     :doc "Grants the following permissions:\n\n- storage.objects.get"}
    [:legacyObjectReader :nil]]])

(global/include-registry! "gcp.storage.StorageRoles"
                          {:gcp.storage/StorageRoles schema})