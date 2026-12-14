;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.MultipartUploadSettings
  {:doc "Settings for configuring the {@link MultipartUploadClient}.",
   :file-git-sha "c8c17c395a8c7de600917ec8fc8d51f33cc71ebc",
   :fqcn "com.google.cloud.storage.MultipartUploadSettings"}
  (:require [gcp.global :as global]
            [gcp.storage.HttpStorageOptions :as HttpStorageOptions])
  (:import [com.google.cloud.storage MultipartUploadSettings]))

(declare from-edn to-edn)

(defn ^MultipartUploadSettings from-edn
  [arg]
  (global/strict! :gcp.storage/MultipartUploadSettings arg :from-edn)
  (if (gcp.global/valid? :gcp.storage/HttpStorageOptions arg)
    (MultipartUploadSettings/of (HttpStorageOptions/from-edn arg))
    (MultipartUploadSettings/of (HttpStorageOptions/from-edn (get arg
                                                                  :options)))))

(defn to-edn
  [^MultipartUploadSettings arg]
  {:post [(global/strict! :gcp.storage/MultipartUploadSettings % :to-edn)]}
  (when arg {:options (HttpStorageOptions/to-edn (.getOptions arg))}))

(def schema
  [:or
   {:closed true,
    :doc "Settings for configuring the {@link MultipartUploadClient}.",
    :gcp/category :static-factory,
    :gcp/key :gcp.storage/MultipartUploadSettings}
   :gcp.storage/HttpStorageOptions
   [:map {:closed true} [:options :gcp.storage/HttpStorageOptions]]])

(global/include-registry! "gcp.storage.MultipartUploadSettings"
                          {:gcp.storage/MultipartUploadSettings schema})