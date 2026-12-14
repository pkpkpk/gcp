;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.multipartupload.model.MultipartUpload
  {:doc "Represents a multipart upload that is in progress.\n\n@since 2.61.0"
   :file-git-sha "b30df9103075fc9fef1b9d0247288d924541af1d"
   :fqcn "com.google.cloud.storage.multipartupload.model.MultipartUpload"
   :gcp.dev/certification
     {:base-seed 1797174530079
      :manifest "327e08ee-f348-581a-a49a-afb43d061c07"
      :passed-stages
        {:smoke 1797174530079 :standard 1797174530080 :stress 1797174530081}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T15:08:51.095108928Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.storage StorageClass]
           [com.google.cloud.storage.multipartupload.model MultipartUpload
            MultipartUpload$Builder]))

(declare from-edn to-edn)

(defn ^MultipartUpload from-edn
  [arg]
  (global/strict! :gcp.storage.multipartupload.model/MultipartUpload
                  arg
                  :from-edn)
  (let [builder (MultipartUpload/newBuilder)]
    (when (some? (get arg :initiated))
      (.initiated builder (get arg :initiated)))
    (when (some? (get arg :key)) (.key builder (get arg :key)))
    (when (some? (get arg :storageClass))
      (.storageClass builder (StorageClass/valueOf (get arg :storageClass))))
    (when (some? (get arg :uploadId)) (.uploadId builder (get arg :uploadId)))
    (.build builder)))

(defn to-edn
  [^MultipartUpload arg]
  {:post [(global/strict! :gcp.storage.multipartupload.model/MultipartUpload
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.initiated arg) (assoc :initiated (.initiated arg))
      (some->> (.key arg)
               (not= ""))
        (assoc :key (.key arg))
      (.storageClass arg) (assoc :storageClass (.name (.storageClass arg)))
      (some->> (.uploadId arg)
               (not= ""))
        (assoc :uploadId (.uploadId arg)))))

(def schema
  [:map
   {:closed true,
    :doc "Represents a multipart upload that is in progress.\n\n@since 2.61.0",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.storage.multipartupload.model/MultipartUpload}
   [:initiated
    {:optional true,
     :getter-doc
       "The date and time at which the multipart upload was initiated.\n\n@return The initiation date and time.\n@since 2.61.0",
     :setter-doc
       "Sets the date and time at which the multipart upload was initiated.\n\n@param initiated The initiation date and time.\n@return This builder.\n@since 2.61.0"}
    :OffsetDateTime]
   [:key
    {:optional true,
     :getter-doc
       "The object name for which the multipart upload was initiated.\n\n@return The object name.\n@since 2.61.0",
     :setter-doc
       "Sets the object name for which the multipart upload was initiated.\n\n@param key The object name.\n@return This builder.\n@since 2.61.0"}
    [:string {:min 1, :gen/max 1}]]
   [:storageClass
    {:optional true,
     :getter-doc
       "The storage class of the object.\n\n@return The storage class.\n@since 2.61.0",
     :setter-doc
       "Sets the storage class of the object.\n\n@param storageClass The storage class.\n@return This builder.\n@since 2.61.0"}
    [:enum {:closed true} "STANDARD" "NEARLINE" "COLDLINE" "ARCHIVE" "REGIONAL"
     "MULTI_REGIONAL" "DURABLE_REDUCED_AVAILABILITY"]]
   [:uploadId
    {:optional true,
     :getter-doc
       "The ID of the multipart upload.\n\n@return The upload ID.\n@since 2.61.0",
     :setter-doc
       "Sets the ID of the multipart upload.\n\n@param uploadId The upload ID.\n@return This builder.\n@since 2.61.0"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.multipartupload.model.MultipartUpload"
                          {:gcp.storage.multipartupload.model/MultipartUpload
                             schema})