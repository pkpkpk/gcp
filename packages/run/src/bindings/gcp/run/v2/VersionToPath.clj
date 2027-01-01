;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.VersionToPath
  {:doc
     "<pre>\nVersionToPath maps a specific version of a secret to a relative file to mount\nto, relative to VolumeMount's mount_path.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.VersionToPath}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.VersionToPath"
   :gcp.dev/certification
     {:base-seed 1798637207426
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637207426 :standard 1798637207427 :stress 1798637207428}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:47.429792607Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 VersionToPath VersionToPath$Builder]))

(declare from-edn to-edn)

(defn ^VersionToPath from-edn
  [arg]
  (global/strict! :gcp.run.v2/VersionToPath arg :from-edn)
  (let [builder (VersionToPath/newBuilder)]
    (when (some? (get arg :mode)) (.setMode builder (int (get arg :mode))))
    (when (some? (get arg :path)) (.setPath builder (get arg :path)))
    (when (some? (get arg :version)) (.setVersion builder (get arg :version)))
    (.build builder)))

(defn to-edn
  [^VersionToPath arg]
  (when arg
    (let [res (cond-> {:path (.getPath arg)}
                (.getMode arg) (assoc :mode (.getMode arg))
                (some->> (.getVersion arg)
                         (not= ""))
                  (assoc :version (.getVersion arg)))]
      (global/strict! :gcp.run.v2/VersionToPath res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nVersionToPath maps a specific version of a secret to a relative file to mount\nto, relative to VolumeMount's mount_path.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.VersionToPath}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/VersionToPath}
   [:mode
    {:optional true,
     :getter-doc
       "<pre>\nInteger octal mode bits to use on this file, must be a value between\n01 and 0777 (octal). If 0 or not set, the Volume's default mode will be\nused.\n\nNotes\n\n* Internally, a umask of 0222 will be applied to any non-zero value.\n* This is an integer representation of the mode bits. So, the octal\ninteger value should look exactly as the chmod numeric notation with a\nleading zero. Some examples: for chmod 640 (u=rw,g=r), set to 0640 (octal)\nor 416 (base-10). For chmod 755 (u=rwx,g=rx,o=rx), set to 0755 (octal) or\n493 (base-10).\n* This might be in conflict with other options that affect the\nfile mode, like fsGroup, and the result can be other mode bits set.\n</pre>\n\n<code>int32 mode = 3;</code>\n\n@return The mode.",
     :setter-doc
       "<pre>\nInteger octal mode bits to use on this file, must be a value between\n01 and 0777 (octal). If 0 or not set, the Volume's default mode will be\nused.\n\nNotes\n\n* Internally, a umask of 0222 will be applied to any non-zero value.\n* This is an integer representation of the mode bits. So, the octal\ninteger value should look exactly as the chmod numeric notation with a\nleading zero. Some examples: for chmod 640 (u=rw,g=r), set to 0640 (octal)\nor 416 (base-10). For chmod 755 (u=rwx,g=rx,o=rx), set to 0755 (octal) or\n493 (base-10).\n* This might be in conflict with other options that affect the\nfile mode, like fsGroup, and the result can be other mode bits set.\n</pre>\n\n<code>int32 mode = 3;</code>\n\n@param value The mode to set.\n@return This builder for chaining."}
    :i32]
   [:path
    {:getter-doc
       "<pre>\nRequired. The relative path of the secret in the container.\n</pre>\n\n<code>string path = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The path.",
     :setter-doc
       "<pre>\nRequired. The relative path of the secret in the container.\n</pre>\n\n<code>string path = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The path to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:version
    {:optional true,
     :getter-doc
       "<pre>\nThe Cloud Secret Manager secret version.\nCan be 'latest' for the latest value, or an integer or a secret alias for a\nspecific version.\n</pre>\n\n<code>string version = 2;</code>\n\n@return The version.",
     :setter-doc
       "<pre>\nThe Cloud Secret Manager secret version.\nCan be 'latest' for the latest value, or an integer or a secret alias for a\nspecific version.\n</pre>\n\n<code>string version = 2;</code>\n\n@param value The version to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.VersionToPath"
                          {:gcp.run.v2/VersionToPath schema})