;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.UploadSourceResponse
  {:doc
     "The response message for the UploadSource method.\n\nProtobuf type `google.cloud.run.v2.UploadSourceResponse`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.UploadSourceResponse"
   :gcp.dev/certification
     {:base-seed 1798842889771
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842889771 :standard 1798842889772 :stress 1798842889773}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:49.776824335Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global]
            [gcp.run.v2.SourceCode :as SourceCode])
  (:import [com.google.cloud.run.v2 UploadSourceResponse
            UploadSourceResponse$Builder]))

(declare from-edn to-edn)

(defn ^UploadSourceResponse from-edn
  [arg]
  (global/strict! :gcp.run.v2/UploadSourceResponse arg :from-edn)
  (let [builder (UploadSourceResponse/newBuilder)]
    (when (some? (get arg :cloudStorageSource))
      (.setCloudStorageSource builder
                              (SourceCode/CloudStorageSource-from-edn
                                (get arg :cloudStorageSource))))
    (.build builder)))

(defn to-edn
  [^UploadSourceResponse arg]
  (when arg
    (let [res (cond-> {}
                (.hasCloudStorageSource arg)
                  (assoc :cloudStorageSource
                    (SourceCode/CloudStorageSource-to-edn
                      (.getCloudStorageSource arg))))]
      (global/strict! :gcp.run.v2/UploadSourceResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The response message for the UploadSource method.\n\nProtobuf type `google.cloud.run.v2.UploadSourceResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/UploadSourceResponse}
   [:cloudStorageSource
    {:optional true,
     :doc
       "The Cloud Storage object path the source archive is uploaded to.\n\n`.google.cloud.run.v2.SourceCode.CloudStorageSource cloud_storage_source = 3;`"}
    :gcp.run.v2/SourceCode.CloudStorageSource]])

(global/include-registry! "gcp.run.v2.UploadSourceResponse"
                          {:gcp.run.v2/UploadSourceResponse schema})