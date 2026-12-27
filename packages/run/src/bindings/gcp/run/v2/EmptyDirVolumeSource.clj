;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.EmptyDirVolumeSource
  {:doc
     "<pre>\nRepresents in-memory (tmpfs) or disk-backed ephemeral storage.\nIt is ephemeral in the sense that when the sandbox is taken down, the data is\ndestroyed with it (it does not persist across sandbox runs).\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.EmptyDirVolumeSource}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.EmptyDirVolumeSource"
   :gcp.dev/certification
     {:base-seed 1798408324219
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408324219 :standard 1798408324220 :stress 1798408324221}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:52:06.878344400Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 EmptyDirVolumeSource
            EmptyDirVolumeSource$Builder EmptyDirVolumeSource$Medium]))

(declare from-edn to-edn Medium-from-edn Medium-to-edn)

(def Medium-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe different types of medium supported for EmptyDir.\n</pre>\n\nProtobuf enum {@code google.cloud.run.v2.EmptyDirVolumeSource.Medium}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/EmptyDirVolumeSource.Medium} "MEDIUM_UNSPECIFIED"
   "MEMORY" "DISK"])

(defn ^EmptyDirVolumeSource from-edn
  [arg]
  (global/strict! :gcp.run.v2/EmptyDirVolumeSource arg :from-edn)
  (let [builder (EmptyDirVolumeSource/newBuilder)]
    (when (some? (get arg :medium))
      (.setMedium builder
                  (EmptyDirVolumeSource$Medium/valueOf (get arg :medium))))
    (when (some? (get arg :sizeLimit))
      (.setSizeLimit builder (get arg :sizeLimit)))
    (.build builder)))

(defn to-edn
  [^EmptyDirVolumeSource arg]
  {:post [(global/strict! :gcp.run.v2/EmptyDirVolumeSource % :to-edn)]}
  (when arg
    (cond-> {}
      (.getMedium arg) (assoc :medium (.name (.getMedium arg)))
      (some->> (.getSizeLimit arg)
               (not= ""))
        (assoc :sizeLimit (.getSizeLimit arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents in-memory (tmpfs) or disk-backed ephemeral storage.\nIt is ephemeral in the sense that when the sandbox is taken down, the data is\ndestroyed with it (it does not persist across sandbox runs).\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.EmptyDirVolumeSource}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/EmptyDirVolumeSource}
   [:medium
    {:optional true,
     :getter-doc
       "<pre>\nThe medium on which the data is stored. Acceptable values are `MEMORY`,\n`DISK`, or unset (`MEDIUM_UNSPECIFIED`). When unset, the default is\ncurrently memory-backed but could change over time.\n</pre>\n\n<code>.google.cloud.run.v2.EmptyDirVolumeSource.Medium medium = 1;</code>\n\n@return The medium.",
     :setter-doc
       "<pre>\nThe medium on which the data is stored. Acceptable values are `MEMORY`,\n`DISK`, or unset (`MEDIUM_UNSPECIFIED`). When unset, the default is\ncurrently memory-backed but could change over time.\n</pre>\n\n<code>.google.cloud.run.v2.EmptyDirVolumeSource.Medium medium = 1;</code>\n\n@param value The medium to set.\n@return This builder for chaining."}
    [:enum {:closed true} "MEDIUM_UNSPECIFIED" "MEMORY" "DISK"]]
   [:sizeLimit
    {:optional true,
     :getter-doc
       "<pre>\nLimit on the storage usable by this EmptyDir volume.\nThe size limit is also applicable for memory medium.\nThe maximum usage on memory medium EmptyDir would be the minimum value\nbetween the SizeLimit specified here and the sum of memory limits of all\ncontainers. The default is nil which means that the limit is undefined.\nFor more information, see\n[Configure in-memory volume\nmounts](https://cloud.google.com/run/docs/configuring/in-memory-volumes#configure-volume)\nand the [Kubernetes `emptyDir` volume\ndocumentation](https://kubernetes.io/docs/concepts/storage/volumes/#emptydir).\n</pre>\n\n<code>string size_limit = 2;</code>\n\n@return The sizeLimit.",
     :setter-doc
       "<pre>\nLimit on the storage usable by this EmptyDir volume.\nThe size limit is also applicable for memory medium.\nThe maximum usage on memory medium EmptyDir would be the minimum value\nbetween the SizeLimit specified here and the sum of memory limits of all\ncontainers. The default is nil which means that the limit is undefined.\nFor more information, see\n[Configure in-memory volume\nmounts](https://cloud.google.com/run/docs/configuring/in-memory-volumes#configure-volume)\nand the [Kubernetes `emptyDir` volume\ndocumentation](https://kubernetes.io/docs/concepts/storage/volumes/#emptydir).\n</pre>\n\n<code>string size_limit = 2;</code>\n\n@param value The sizeLimit to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.EmptyDirVolumeSource"
                          {:gcp.run.v2/EmptyDirVolumeSource schema,
                           :gcp.run.v2/EmptyDirVolumeSource.Medium
                             Medium-schema})