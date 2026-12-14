(ns gcp.storage.multipartupload.model.CreateMultipartUploadRequest
  {:fqcn "com.google.cloud.storage.multipartupload.model.CreateMultipartUploadRequest"}
  (:require [gcp.global :as g]
            [gcp.storage.multipartupload.model.ObjectLockMode :as ObjectLockMode])
  (:import (com.google.cloud.storage StorageClass Storage$PredefinedAcl)
           (com.google.cloud.storage.multipartupload.model CreateMultipartUploadRequest)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.multipartupload.model/CreateMultipartUploadRequest}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.CreateMultipartUploadRequest)
   [:map {:closed true}
     [:bucket {:optional true} :string]
     [:key {:optional true} :string]
     [:cacheControl {:optional true} :string]
     [:cannedAcl {:optional true} [:or (g/instance-schema com.google.cloud.storage.Storage$PredefinedAcl) :string :keyword]]
     [:contentDisposition {:optional true} :string]
     [:contentEncoding {:optional true} :string]
     [:contentLanguage {:optional true} :string]
     [:contentType {:optional true} :string]
     [:customTime {:optional true} (g/instance-schema java.time.OffsetDateTime)]
     [:kmsKeyName {:optional true} :string]
     [:metadata {:optional true} [:map-of :string :string]]
     [:objectLockMode {:optional true} :gcp.storage.multipartupload.model/ObjectLockMode]
     [:objectLockRetainUntilDate {:optional true} (g/instance-schema java.time.OffsetDateTime)]
     [:storageClass {:optional true} [:or (g/instance-schema com.google.cloud.storage.StorageClass) :string :keyword]]
     [:userProject {:optional true} :string]]])

(defn ^CreateMultipartUploadRequest from-edn [arg]
  (if (instance? CreateMultipartUploadRequest arg)
    arg
    (let [b (CreateMultipartUploadRequest/builder)]
      (when-some [v (:bucket arg)] (.bucket b v))
      (when-some [v (:key arg)] (.key b v))
      (when-some [v (:cacheControl arg)] (.cacheControl b v))
      (when-some [v (:cannedAcl arg)] (.cannedAcl b (#(if (instance? Storage$PredefinedAcl %) % (Storage$PredefinedAcl/valueOf (name %))) v)))
      (when-some [v (:contentDisposition arg)] (.contentDisposition b v))
      (when-some [v (:contentEncoding arg)] (.contentEncoding b v))
      (when-some [v (:contentLanguage arg)] (.contentLanguage b v))
      (when-some [v (:contentType arg)] (.contentType b v))
      (when-some [v (:customTime arg)] (.customTime b v))
      (when-some [v (:kmsKeyName arg)] (.kmsKeyName b v))
      (when-some [v (:metadata arg)] (.metadata b v))
      (when-some [v (:objectLockMode arg)] (.objectLockMode b (ObjectLockMode/from-edn v)))
      (when-some [v (:objectLockRetainUntilDate arg)] (.objectLockRetainUntilDate b v))
      (when-some [v (:storageClass arg)] (.storageClass b (#(if (instance? StorageClass %) % (StorageClass/valueOf (name %))) v)))
      (when-some [v (:userProject arg)] (.userProject b v))
      (.build b))))

(defn to-edn [^CreateMultipartUploadRequest arg]
  (when arg
    (cond-> {}
      (some? (.bucket arg)) (assoc :bucket (.bucket arg))
      (some? (.key arg)) (assoc :key (.key arg))
      (some? (.cacheControl arg)) (assoc :cacheControl (.cacheControl arg))
      (some? (.cannedAcl arg)) (assoc :cannedAcl (#(.name ^Storage$PredefinedAcl %) (.cannedAcl arg)))
      (some? (.contentDisposition arg)) (assoc :contentDisposition (.contentDisposition arg))
      (some? (.contentEncoding arg)) (assoc :contentEncoding (.contentEncoding arg))
      (some? (.contentLanguage arg)) (assoc :contentLanguage (.contentLanguage arg))
      (some? (.contentType arg)) (assoc :contentType (.contentType arg))
      (some? (.customTime arg)) (assoc :customTime (.customTime arg))
      (some? (.kmsKeyName arg)) (assoc :kmsKeyName (.kmsKeyName arg))
      (some? (.metadata arg)) (assoc :metadata (.metadata arg))
      (some? (.objectLockMode arg)) (assoc :objectLockMode (ObjectLockMode/to-edn (.objectLockMode arg)))
      (some? (.objectLockRetainUntilDate arg)) (assoc :objectLockRetainUntilDate (.objectLockRetainUntilDate arg))
      (some? (.storageClass arg)) (assoc :storageClass (#(.name ^StorageClass %) (.storageClass arg)))
      (some? (.userProject arg)) (assoc :userProject (.userProject arg)))))

(g/include-registry! "gcp.storage.multipartupload.model.CreateMultipartUploadRequest"
  {:gcp.storage.multipartupload.model/CreateMultipartUploadRequest schema})
