;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.Volume
  {:doc
     "<pre>\nVolume represents a named volume in a container.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Volume}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.Volume"
   :gcp.dev/certification
     {:base-seed 1798408340266
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408340266 :standard 1798408340267 :stress 1798408340268}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:52:22.971812959Z"}}
  (:require [gcp.global :as global]
            [gcp.run.v2.CloudSqlInstance :as CloudSqlInstance]
            [gcp.run.v2.EmptyDirVolumeSource :as EmptyDirVolumeSource]
            [gcp.run.v2.GCSVolumeSource :as GCSVolumeSource]
            [gcp.run.v2.NFSVolumeSource :as NFSVolumeSource]
            [gcp.run.v2.SecretVolumeSource :as SecretVolumeSource])
  (:import [com.google.cloud.run.v2 Volume Volume$Builder
            Volume$VolumeTypeCase]))

(declare from-edn to-edn VolumeTypeCase-from-edn VolumeTypeCase-to-edn)

(def VolumeTypeCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/Volume.VolumeTypeCase} "SECRET" "CLOUD_SQL_INSTANCE"
   "EMPTY_DIR" "NFS" "GCS" "VOLUMETYPE_NOT_SET"])

(defn ^Volume from-edn
  [arg]
  (global/strict! :gcp.run.v2/Volume arg :from-edn)
  (let [builder (Volume/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (cond (contains? arg :cloudSqlInstance) (.setCloudSqlInstance
                                              builder
                                              (CloudSqlInstance/from-edn
                                                (get arg :cloudSqlInstance)))
          (contains? arg :emptyDir) (.setEmptyDir builder
                                                  (EmptyDirVolumeSource/from-edn
                                                    (get arg :emptyDir)))
          (contains? arg :gcs)
            (.setGcs builder (GCSVolumeSource/from-edn (get arg :gcs)))
          (contains? arg :nfs)
            (.setNfs builder (NFSVolumeSource/from-edn (get arg :nfs)))
          (contains? arg :secret) (.setSecret builder
                                              (SecretVolumeSource/from-edn
                                                (get arg :secret))))
    (.build builder)))

(defn to-edn
  [^Volume arg]
  {:post [(global/strict! :gcp.run.v2/Volume % :to-edn)]}
  (when arg
    (let [res (cond-> {:name (.getName arg)})
          res (case (.name (.getVolumeTypeCase arg))
                "CLOUD_SQL_INSTANCE" (assoc res
                                       :cloudSqlInstance
                                         (CloudSqlInstance/to-edn
                                           (.getCloudSqlInstance arg)))
                "EMPTY_DIR" (assoc res
                              :emptyDir (EmptyDirVolumeSource/to-edn
                                          (.getEmptyDir arg)))
                "GCS" (assoc res :gcs (GCSVolumeSource/to-edn (.getGcs arg)))
                "NFS" (assoc res :nfs (NFSVolumeSource/to-edn (.getNfs arg)))
                "SECRET" (assoc res
                           :secret (SecretVolumeSource/to-edn (.getSecret arg)))
                res)]
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nVolume represents a named volume in a container.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.Volume}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.run.v2/Volume}
   [:map {:closed true}
    [:cloudSqlInstance
     {:optional true,
      :getter-doc
        "<pre>\nFor Cloud SQL volumes, contains the specific instances that should be\nmounted. Visit https://cloud.google.com/sql/docs/mysql/connect-run for\nmore information on how to connect Cloud SQL and Cloud Run.\n</pre>\n\n<code>.google.cloud.run.v2.CloudSqlInstance cloud_sql_instance = 3;</code>\n\n@return The cloudSqlInstance.",
      :setter-doc
        "<pre>\nFor Cloud SQL volumes, contains the specific instances that should be\nmounted. Visit https://cloud.google.com/sql/docs/mysql/connect-run for\nmore information on how to connect Cloud SQL and Cloud Run.\n</pre>\n\n<code>.google.cloud.run.v2.CloudSqlInstance cloud_sql_instance = 3;</code>"}
     :gcp.run.v2/CloudSqlInstance]
    [:emptyDir
     {:optional true,
      :getter-doc
        "<pre>\nEphemeral storage used as a shared volume.\n</pre>\n\n<code>.google.cloud.run.v2.EmptyDirVolumeSource empty_dir = 4;</code>\n\n@return The emptyDir.",
      :setter-doc
        "<pre>\nEphemeral storage used as a shared volume.\n</pre>\n\n<code>.google.cloud.run.v2.EmptyDirVolumeSource empty_dir = 4;</code>"}
     :gcp.run.v2/EmptyDirVolumeSource]
    [:gcs
     {:optional true,
      :getter-doc
        "<pre>\nPersistent storage backed by a Google Cloud Storage bucket.\n</pre>\n\n<code>.google.cloud.run.v2.GCSVolumeSource gcs = 6;</code>\n\n@return The gcs.",
      :setter-doc
        "<pre>\nPersistent storage backed by a Google Cloud Storage bucket.\n</pre>\n\n<code>.google.cloud.run.v2.GCSVolumeSource gcs = 6;</code>"}
     :gcp.run.v2/GCSVolumeSource]
    [:name
     {:getter-doc
        "<pre>\nRequired. Volume's name.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The name.",
      :setter-doc
        "<pre>\nRequired. Volume's name.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:nfs
     {:optional true,
      :getter-doc
        "<pre>\nFor NFS Voumes, contains the path to the nfs Volume\n</pre>\n\n<code>.google.cloud.run.v2.NFSVolumeSource nfs = 5;</code>\n\n@return The nfs.",
      :setter-doc
        "<pre>\nFor NFS Voumes, contains the path to the nfs Volume\n</pre>\n\n<code>.google.cloud.run.v2.NFSVolumeSource nfs = 5;</code>"}
     :gcp.run.v2/NFSVolumeSource]
    [:secret
     {:optional true,
      :getter-doc
        "<pre>\nSecret represents a secret that should populate this volume.\n</pre>\n\n<code>.google.cloud.run.v2.SecretVolumeSource secret = 2;</code>\n\n@return The secret.",
      :setter-doc
        "<pre>\nSecret represents a secret that should populate this volume.\n</pre>\n\n<code>.google.cloud.run.v2.SecretVolumeSource secret = 2;</code>"}
     :gcp.run.v2/SecretVolumeSource]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:nfs :gcs :secret :cloudSqlInstance :emptyDir}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:nfs :gcs :secret :cloudSqlInstance :emptyDir}))
                 1)))]])

(global/include-registry! "gcp.run.v2.Volume"
                          {:gcp.run.v2/Volume schema,
                           :gcp.run.v2/Volume.VolumeTypeCase
                             VolumeTypeCase-schema})