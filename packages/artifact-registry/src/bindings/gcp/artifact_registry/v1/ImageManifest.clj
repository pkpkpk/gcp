;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ImageManifest
  {:doc
     "Details of a single image manifest within a multi-arch image.\n\nProtobuf type `google.devtools.artifactregistry.v1.ImageManifest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ImageManifest"
   :gcp.dev/certification
     {:base-seed 1798842797925
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842797925 :standard 1798842797926 :stress 1798842797927}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:17.937282683Z"}}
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
      "Details of a single image manifest within a multi-arch image.\n\nProtobuf type `google.devtools.artifactregistry.v1.ImageManifest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ImageManifest}
   [:architecture
    {:optional true,
     :doc
       "Optional. The CPU architecture of the image.\nValues are provided by the Docker client and are not validated by Artifact\nRegistry. Example values include \"amd64\", \"arm64\", \"ppc64le\", \"s390x\",\n\"riscv64\", \"mips64le\", etc.\n\n`string architecture = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:digest
    {:optional true,
     :doc
       "Optional. The manifest digest, in the format \"sha256:<sha256_hex_digest>\".\n\n`string digest = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:mediaType
    {:optional true,
     :doc
       "Optional. The media type of the manifest, e.g.,\n\"application/vnd.docker.distribution.manifest.v2+json\"\n\n`string media_type = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:os
    {:optional true,
     :doc
       "Optional. The operating system of the image.\nValues are provided by the Docker client and are not validated by Artifact\nRegistry. Example values include \"linux\", \"windows\", \"darwin\", \"aix\", etc.\n\n`string os = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:osFeatures
    {:optional true,
     :doc
       "Optional. The required OS features for the image, for example on Windows\n`win32k`.\n\n`repeated string os_features = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:osVersion
    {:optional true,
     :doc
       "Optional. The OS version of the image, for example on Windows\n`10.0.14393.1066`.\n\n`string os_version = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:variant
    {:optional true,
     :doc
       "Optional. The variant of the CPU in the image, for example `v7` to specify\nARMv7 when architecture is `arm`.\n\n`string variant = 7 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ImageManifest"
                          {:gcp.artifact-registry.v1/ImageManifest schema})