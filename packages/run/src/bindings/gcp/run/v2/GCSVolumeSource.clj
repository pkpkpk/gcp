;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.GCSVolumeSource
  {:doc
     "<pre>\nRepresents a volume backed by a Cloud Storage bucket (mounted via Cloud\nStorage FUSE or as a block device disk).\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.GCSVolumeSource}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.GCSVolumeSource"
   :gcp.dev/certification
     {:base-seed 1798637207366
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637207366 :standard 1798637207367 :stress 1798637207368}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:47.376263090Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.run.v2 GCSVolumeSource GCSVolumeSource$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^GCSVolumeSource from-edn
  [arg]
  (global/strict! :gcp.run.v2/GCSVolumeSource arg :from-edn)
  (let [builder (GCSVolumeSource/newBuilder)]
    (when (some? (get arg :bucket)) (.setBucket builder (get arg :bucket)))
    (when (seq (get arg :mountOptions))
      (.addAllMountOptions builder (seq (get arg :mountOptions))))
    (when (some? (get arg :readOnly))
      (.setReadOnly builder (get arg :readOnly)))
    (.build builder)))

(defn to-edn
  [^GCSVolumeSource arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getBucket arg)
                         (not= ""))
                  (assoc :bucket (.getBucket arg))
                (seq (.getMountOptionsList arg))
                  (assoc :mountOptions
                    (protobuf/ProtocolStringList-to-edn (.getMountOptionsList
                                                          arg)))
                (.getReadOnly arg) (assoc :readOnly (.getReadOnly arg)))]
      (global/strict! :gcp.run.v2/GCSVolumeSource res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents a volume backed by a Cloud Storage bucket (mounted via Cloud\nStorage FUSE or as a block device disk).\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.GCSVolumeSource}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/GCSVolumeSource}
   [:bucket
    {:optional true,
     :getter-doc
       "<pre>\nCloud Storage Bucket name.\n</pre>\n\n<code>string bucket = 1;</code>\n\n@return The bucket.",
     :setter-doc
       "<pre>\nCloud Storage Bucket name.\n</pre>\n\n<code>string bucket = 1;</code>\n\n@param value The bucket to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:mountOptions
    {:optional true,
     :getter-doc
       "<pre>\nA list of additional flags to pass to the gcsfuse CLI.\nOptions should be specified without the leading \"--\".\n</pre>\n\n<code>repeated string mount_options = 3;</code>\n\n@return A list containing the mountOptions.",
     :setter-doc
       "<pre>\nA list of additional flags to pass to the gcsfuse CLI.\nOptions should be specified without the leading \"--\".\n</pre>\n\n<code>repeated string mount_options = 3;</code>\n\n@param values The mountOptions to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:readOnly
    {:optional true,
     :getter-doc
       "<pre>\nIf true, the volume will be mounted as read only for all mounts.\n</pre>\n\n<code>bool read_only = 2;</code>\n\n@return The readOnly.",
     :setter-doc
       "<pre>\nIf true, the volume will be mounted as read only for all mounts.\n</pre>\n\n<code>bool read_only = 2;</code>\n\n@param value The readOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.run.v2.GCSVolumeSource"
                          {:gcp.run.v2/GCSVolumeSource schema})