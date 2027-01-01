;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ImageManifest
  {:doc
     "<pre>\nDetails of a single image manifest within a multi-arch image.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImageManifest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ImageManifest"
   :gcp.dev/certification
     {:base-seed 1798637249786
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637249786 :standard 1798637249787 :stress 1798637249788}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:29.797687834Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ImageManifest
            ImageManifest$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^ImageManifest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ImageManifest arg :from-edn)
  (let [builder (ImageManifest/newBuilder)]
    (when (some? (get arg :architecture))
      (.setArchitecture builder (get arg :architecture)))
    (when (some? (get arg :digest)) (.setDigest builder (get arg :digest)))
    (when (some? (get arg :mediaType))
      (.setMediaType builder (get arg :mediaType)))
    (when (some? (get arg :os)) (.setOs builder (get arg :os)))
    (when (seq (get arg :osFeatures))
      (.addAllOsFeatures builder (seq (get arg :osFeatures))))
    (when (some? (get arg :osVersion))
      (.setOsVersion builder (get arg :osVersion)))
    (when (some? (get arg :variant)) (.setVariant builder (get arg :variant)))
    (.build builder)))

(defn to-edn
  [^ImageManifest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getArchitecture arg)
                         (not= ""))
                  (assoc :architecture (.getArchitecture arg))
                (some->> (.getDigest arg)
                         (not= ""))
                  (assoc :digest (.getDigest arg))
                (some->> (.getMediaType arg)
                         (not= ""))
                  (assoc :mediaType (.getMediaType arg))
                (some->> (.getOs arg)
                         (not= ""))
                  (assoc :os (.getOs arg))
                (seq (.getOsFeaturesList arg))
                  (assoc :osFeatures
                    (protobuf/ProtocolStringList-to-edn (.getOsFeaturesList
                                                          arg)))
                (some->> (.getOsVersion arg)
                         (not= ""))
                  (assoc :osVersion (.getOsVersion arg))
                (some->> (.getVariant arg)
                         (not= ""))
                  (assoc :variant (.getVariant arg)))]
      (global/strict! :gcp.artifact-registry.v1/ImageManifest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDetails of a single image manifest within a multi-arch image.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImageManifest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ImageManifest}
   [:architecture
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The CPU architecture of the image.\nValues are provided by the Docker client and are not validated by Artifact\nRegistry. Example values include \"amd64\", \"arm64\", \"ppc64le\", \"s390x\",\n\"riscv64\", \"mips64le\", etc.\n</pre>\n\n<code>string architecture = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The architecture.",
     :setter-doc
       "<pre>\nOptional. The CPU architecture of the image.\nValues are provided by the Docker client and are not validated by Artifact\nRegistry. Example values include \"amd64\", \"arm64\", \"ppc64le\", \"s390x\",\n\"riscv64\", \"mips64le\", etc.\n</pre>\n\n<code>string architecture = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The architecture to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:digest
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The manifest digest, in the format \"sha256:&lt;sha256_hex_digest&gt;\".\n</pre>\n\n<code>string digest = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The digest.",
     :setter-doc
       "<pre>\nOptional. The manifest digest, in the format \"sha256:&lt;sha256_hex_digest&gt;\".\n</pre>\n\n<code>string digest = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The digest to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:mediaType
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The media type of the manifest, e.g.,\n\"application/vnd.docker.distribution.manifest.v2+json\"\n</pre>\n\n<code>string media_type = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The mediaType.",
     :setter-doc
       "<pre>\nOptional. The media type of the manifest, e.g.,\n\"application/vnd.docker.distribution.manifest.v2+json\"\n</pre>\n\n<code>string media_type = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The mediaType to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:os
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The operating system of the image.\nValues are provided by the Docker client and are not validated by Artifact\nRegistry. Example values include \"linux\", \"windows\", \"darwin\", \"aix\", etc.\n</pre>\n\n<code>string os = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The os.",
     :setter-doc
       "<pre>\nOptional. The operating system of the image.\nValues are provided by the Docker client and are not validated by Artifact\nRegistry. Example values include \"linux\", \"windows\", \"darwin\", \"aix\", etc.\n</pre>\n\n<code>string os = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The os to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:osFeatures
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The required OS features for the image, for example on Windows\n`win32k`.\n</pre>\n\n<code>repeated string os_features = 6 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return A list containing the osFeatures.",
     :setter-doc
       "<pre>\nOptional. The required OS features for the image, for example on Windows\n`win32k`.\n</pre>\n\n<code>repeated string os_features = 6 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param values The osFeatures to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:osVersion
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The OS version of the image, for example on Windows\n`10.0.14393.1066`.\n</pre>\n\n<code>string os_version = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The osVersion.",
     :setter-doc
       "<pre>\nOptional. The OS version of the image, for example on Windows\n`10.0.14393.1066`.\n</pre>\n\n<code>string os_version = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The osVersion to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:variant
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The variant of the CPU in the image, for example `v7` to specify\nARMv7 when architecture is `arm`.\n</pre>\n\n<code>string variant = 7 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The variant.",
     :setter-doc
       "<pre>\nOptional. The variant of the CPU in the image, for example `v7` to specify\nARMv7 when architecture is `arm`.\n</pre>\n\n<code>string variant = 7 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The variant to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ImageManifest"
                          {:gcp.artifact-registry.v1/ImageManifest schema})