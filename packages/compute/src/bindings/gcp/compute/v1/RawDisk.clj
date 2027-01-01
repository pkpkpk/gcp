;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.RawDisk
  {:doc
     "<pre>\nThe parameters of the raw disk image.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.RawDisk}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.RawDisk"
   :gcp.dev/certification
     {:base-seed 1798810096523
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810096523 :standard 1798810096524 :stress 1798810096525}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:16.526908557Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 RawDisk RawDisk$Builder
            RawDisk$ContainerType]))

(declare from-edn to-edn ContainerType-from-edn ContainerType-to-edn)

(def ContainerType-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe format used to encode and transmit the block device, which should beTAR. This is just a container and transmission format and not\na runtime format. Provided by the client when the disk image is created.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.RawDisk.ContainerType}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/RawDisk.ContainerType} "UNDEFINED_CONTAINER_TYPE"
   "TAR"])

(defn ^RawDisk from-edn
  [arg]
  (global/strict! :gcp.compute.v1/RawDisk arg :from-edn)
  (let [builder (RawDisk/newBuilder)]
    (when (some? (get arg :containerType))
      (.setContainerType builder (get arg :containerType)))
    (when (some? (get arg :sha1Checksum))
      (.setSha1Checksum builder (get arg :sha1Checksum)))
    (when (some? (get arg :source)) (.setSource builder (get arg :source)))
    (.build builder)))

(defn to-edn
  [^RawDisk arg]
  (when arg
    (let [res (cond-> {}
                (.hasContainerType arg) (assoc :containerType
                                          (.getContainerType arg))
                (.hasSha1Checksum arg) (assoc :sha1Checksum
                                         (.getSha1Checksum arg))
                (.hasSource arg) (assoc :source (.getSource arg)))]
      (global/strict! :gcp.compute.v1/RawDisk res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe parameters of the raw disk image.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.RawDisk}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/RawDisk}
   [:containerType
    {:optional true,
     :getter-doc
       "<pre>\nThe format used to encode and transmit the block device, which should beTAR. This is just a container and transmission format and not\na runtime format. Provided by the client when the disk image is created.\nCheck the ContainerType enum for the list of possible values.\n</pre>\n\n<code>optional string container_type = 318809144;</code>\n\n@return The containerType.",
     :setter-doc
       "<pre>\nThe format used to encode and transmit the block device, which should beTAR. This is just a container and transmission format and not\na runtime format. Provided by the client when the disk image is created.\nCheck the ContainerType enum for the list of possible values.\n</pre>\n\n<code>optional string container_type = 318809144;</code>\n\n@param value The containerType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:sha1Checksum
    {:optional true,
     :getter-doc
       "<pre>\n[Deprecated] This field is deprecated.\nAn optional SHA1 checksum of the disk image before unpackaging provided\nby the client when the disk image is created.\n</pre>\n\n<code>optional string sha1_checksum = 314444349;</code>\n\n@return The sha1Checksum.",
     :setter-doc
       "<pre>\n[Deprecated] This field is deprecated.\nAn optional SHA1 checksum of the disk image before unpackaging provided\nby the client when the disk image is created.\n</pre>\n\n<code>optional string sha1_checksum = 314444349;</code>\n\n@param value The sha1Checksum to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:source
    {:optional true,
     :getter-doc
       "<pre>\nThe full Google Cloud Storage URL or Artifact Registry path where the raw\ndisk image archive is stored.\nThe following are valid formats:\n\n- https://storage.googleapis.com/bucket_name/image_archive_name\n- https://storage.googleapis.com/bucket_name/folder_name/image_archive_name\n- projects/project/locations/location/repositories/repo/packages/package/versions/version_id\n- projects/project/locations/location/repositories/repo/packages/package/versions/version_id&#64;dirsum_sha256:hex_value\n\n\n\nIn order to create an image, you must provide the full or partial URL of\none of the following:\n\n- The rawDisk.source URL\n- The sourceDisk URL\n- The sourceImage URL\n- The sourceSnapshot URL\n</pre>\n\n<code>optional string source = 177235995;</code>\n\n@return The source.",
     :setter-doc
       "<pre>\nThe full Google Cloud Storage URL or Artifact Registry path where the raw\ndisk image archive is stored.\nThe following are valid formats:\n\n- https://storage.googleapis.com/bucket_name/image_archive_name\n- https://storage.googleapis.com/bucket_name/folder_name/image_archive_name\n- projects/project/locations/location/repositories/repo/packages/package/versions/version_id\n- projects/project/locations/location/repositories/repo/packages/package/versions/version_id&#64;dirsum_sha256:hex_value\n\n\n\nIn order to create an image, you must provide the full or partial URL of\none of the following:\n\n- The rawDisk.source URL\n- The sourceDisk URL\n- The sourceImage URL\n- The sourceSnapshot URL\n</pre>\n\n<code>optional string source = 177235995;</code>\n\n@param value The source to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.RawDisk"
                          {:gcp.compute.v1/RawDisk schema,
                           :gcp.compute.v1/RawDisk.ContainerType
                             ContainerType-schema})