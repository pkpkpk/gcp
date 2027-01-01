;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.SecretVolumeSource
  {:doc
     "<pre>\nThe secret's value will be presented as the content of a file whose\nname is defined in the item path. If no items are defined, the name of\nthe file is the secret.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SecretVolumeSource}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.SecretVolumeSource"
   :gcp.dev/certification
     {:base-seed 1798637207453
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637207453 :standard 1798637207454 :stress 1798637207455}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:47.458713383Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv seq some? when])
  (:require [gcp.global :as global]
            [gcp.run.v2.VersionToPath :as VersionToPath])
  (:import [com.google.cloud.run.v2 SecretVolumeSource
            SecretVolumeSource$Builder]))

(declare from-edn to-edn)

(defn ^SecretVolumeSource from-edn
  [arg]
  (global/strict! :gcp.run.v2/SecretVolumeSource arg :from-edn)
  (let [builder (SecretVolumeSource/newBuilder)]
    (when (some? (get arg :defaultMode))
      (.setDefaultMode builder (int (get arg :defaultMode))))
    (when (seq (get arg :items))
      (.addAllItems builder (mapv VersionToPath/from-edn (get arg :items))))
    (when (some? (get arg :secret)) (.setSecret builder (get arg :secret)))
    (.build builder)))

(defn to-edn
  [^SecretVolumeSource arg]
  (when arg
    (let [res (cond-> {:secret (.getSecret arg)}
                (.getDefaultMode arg) (assoc :defaultMode (.getDefaultMode arg))
                (seq (.getItemsList arg)) (assoc :items
                                            (mapv VersionToPath/to-edn
                                              (.getItemsList arg))))]
      (global/strict! :gcp.run.v2/SecretVolumeSource res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe secret's value will be presented as the content of a file whose\nname is defined in the item path. If no items are defined, the name of\nthe file is the secret.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SecretVolumeSource}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/SecretVolumeSource}
   [:defaultMode
    {:optional true,
     :getter-doc
       "<pre>\nInteger representation of mode bits to use on created files by default.\nMust be a value between 0000 and 0777 (octal), defaulting to 0444.\nDirectories within the path are not affected by  this setting.\n\nNotes\n\n* Internally, a umask of 0222 will be applied to any non-zero value.\n* This is an integer representation of the mode bits. So, the octal\ninteger value should look exactly as the chmod numeric notation with a\nleading zero. Some examples: for chmod 640 (u=rw,g=r), set to 0640 (octal)\nor 416 (base-10). For chmod 755 (u=rwx,g=rx,o=rx), set to 0755 (octal) or\n493 (base-10).\n* This might be in conflict with other options that affect the\nfile mode, like fsGroup, and the result can be other mode bits set.\n\nThis might be in conflict with other options that affect the\nfile mode, like fsGroup, and as a result, other mode bits could be set.\n</pre>\n\n<code>int32 default_mode = 3;</code>\n\n@return The defaultMode.",
     :setter-doc
       "<pre>\nInteger representation of mode bits to use on created files by default.\nMust be a value between 0000 and 0777 (octal), defaulting to 0444.\nDirectories within the path are not affected by  this setting.\n\nNotes\n\n* Internally, a umask of 0222 will be applied to any non-zero value.\n* This is an integer representation of the mode bits. So, the octal\ninteger value should look exactly as the chmod numeric notation with a\nleading zero. Some examples: for chmod 640 (u=rw,g=r), set to 0640 (octal)\nor 416 (base-10). For chmod 755 (u=rwx,g=rx,o=rx), set to 0755 (octal) or\n493 (base-10).\n* This might be in conflict with other options that affect the\nfile mode, like fsGroup, and the result can be other mode bits set.\n\nThis might be in conflict with other options that affect the\nfile mode, like fsGroup, and as a result, other mode bits could be set.\n</pre>\n\n<code>int32 default_mode = 3;</code>\n\n@param value The defaultMode to set.\n@return This builder for chaining."}
    :i32]
   [:items
    {:optional true,
     :getter-doc
       "<pre>\nIf unspecified, the volume will expose a file whose name is the\nsecret, relative to VolumeMount.mount_path + VolumeMount.sub_path.\nIf specified, the key will be used as the version to fetch from Cloud\nSecret Manager and the path will be the name of the file exposed in the\nvolume. When items are defined, they must specify a path and a version.\n</pre>\n\n<code>repeated .google.cloud.run.v2.VersionToPath items = 2;</code>",
     :setter-doc
       "<pre>\nIf unspecified, the volume will expose a file whose name is the\nsecret, relative to VolumeMount.mount_path + VolumeMount.sub_path.\nIf specified, the key will be used as the version to fetch from Cloud\nSecret Manager and the path will be the name of the file exposed in the\nvolume. When items are defined, they must specify a path and a version.\n</pre>\n\n<code>repeated .google.cloud.run.v2.VersionToPath items = 2;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/VersionToPath]]
   [:secret
    {:getter-doc
       "<pre>\nRequired. The name of the secret in Cloud Secret Manager.\nFormat: {secret} if the secret is in the same project.\nprojects/{project}/secrets/{secret} if the secret is\nin a different project.\n</pre>\n\n<code>string secret = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The secret.",
     :setter-doc
       "<pre>\nRequired. The name of the secret in Cloud Secret Manager.\nFormat: {secret} if the secret is in the same project.\nprojects/{project}/secrets/{secret} if the secret is\nin a different project.\n</pre>\n\n<code>string secret = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The secret to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.SecretVolumeSource"
                          {:gcp.run.v2/SecretVolumeSource schema})