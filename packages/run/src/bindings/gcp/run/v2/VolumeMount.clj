;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.VolumeMount
  {:doc
     "<pre>\nVolumeMount describes a mounting of a Volume within a container.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.VolumeMount}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.VolumeMount"
   :gcp.dev/certification
     {:base-seed 1798637206863
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637206863 :standard 1798637206864 :stress 1798637206865}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:46.867803359Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 VolumeMount VolumeMount$Builder]))

(declare from-edn to-edn)

(defn ^VolumeMount from-edn
  [arg]
  (global/strict! :gcp.run.v2/VolumeMount arg :from-edn)
  (let [builder (VolumeMount/newBuilder)]
    (when (some? (get arg :mountPath))
      (.setMountPath builder (get arg :mountPath)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :subPath)) (.setSubPath builder (get arg :subPath)))
    (.build builder)))

(defn to-edn
  [^VolumeMount arg]
  (when arg
    (let [res (cond-> {:mountPath (.getMountPath arg), :name (.getName arg)}
                (some->> (.getSubPath arg)
                         (not= ""))
                  (assoc :subPath (.getSubPath arg)))]
      (global/strict! :gcp.run.v2/VolumeMount res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nVolumeMount describes a mounting of a Volume within a container.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.VolumeMount}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/VolumeMount}
   [:mountPath
    {:getter-doc
       "<pre>\nRequired. Path within the container at which the volume should be mounted.\nMust not contain ':'. For Cloud SQL volumes, it can be left empty, or must\notherwise be `/cloudsql`. All instances defined in the Volume will be\navailable as `/cloudsql/[instance]`. For more information on Cloud SQL\nvolumes, visit https://cloud.google.com/sql/docs/mysql/connect-run\n</pre>\n\n<code>string mount_path = 3 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The mountPath.",
     :setter-doc
       "<pre>\nRequired. Path within the container at which the volume should be mounted.\nMust not contain ':'. For Cloud SQL volumes, it can be left empty, or must\notherwise be `/cloudsql`. All instances defined in the Volume will be\navailable as `/cloudsql/[instance]`. For more information on Cloud SQL\nvolumes, visit https://cloud.google.com/sql/docs/mysql/connect-run\n</pre>\n\n<code>string mount_path = 3 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The mountPath to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:getter-doc
       "<pre>\nRequired. This must match the Name of a Volume.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. This must match the Name of a Volume.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:subPath
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Path within the volume from which the container's volume should\nbe mounted. Defaults to \"\" (volume's root).\n\nThis field is currently rejected in Secret volume mounts.\n</pre>\n\n<code>string sub_path = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The subPath.",
     :setter-doc
       "<pre>\nOptional. Path within the volume from which the container's volume should\nbe mounted. Defaults to \"\" (volume's root).\n\nThis field is currently rejected in Secret volume mounts.\n</pre>\n\n<code>string sub_path = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The subPath to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.VolumeMount"
                          {:gcp.run.v2/VolumeMount schema})