;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.AptArtifact
  {:doc
     "A detailed representation of an Apt artifact. Information in the record\nis derived from the archive's control file.\nSee https://www.debian.org/doc/debian-policy/ch-controlfields.html\n\nProtobuf type `google.devtools.artifactregistry.v1.AptArtifact`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.AptArtifact"
   :gcp.dev/certification
     {:base-seed 1798842801189
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842801189 :standard 1798842801190 :stress 1798842801191}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:21.212001461Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 AptArtifact
            AptArtifact$Builder AptArtifact$PackageType]
           [com.google.protobuf ByteString]))

(declare from-edn to-edn PackageType-from-edn PackageType-to-edn)

(def PackageType-schema
  [:enum
   {:closed true,
    :doc
      "Package type is either binary or source.\n\nProtobuf enum `google.devtools.artifactregistry.v1.AptArtifact.PackageType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/AptArtifact.PackageType}
   "PACKAGE_TYPE_UNSPECIFIED" "BINARY" "SOURCE"])

(defn ^AptArtifact from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/AptArtifact arg :from-edn)
  (let [builder (AptArtifact/newBuilder)]
    (when (some? (get arg :architecture))
      (.setArchitecture builder (get arg :architecture)))
    (when (some? (get arg :component))
      (.setComponent builder (get arg :component)))
    (when (some? (get arg :controlFile))
      (.setControlFile builder
                       (protobuf/ByteString-from-edn (get arg :controlFile))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :packageName))
      (.setPackageName builder (get arg :packageName)))
    (when (some? (get arg :packageType))
      (.setPackageType builder
                       (AptArtifact$PackageType/valueOf (get arg
                                                             :packageType))))
    (.build builder)))

(defn to-edn
  [^AptArtifact arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getArchitecture arg)
                         (not= ""))
                  (assoc :architecture (.getArchitecture arg))
                (some->> (.getComponent arg)
                         (not= ""))
                  (assoc :component (.getComponent arg))
                (.getControlFile arg) (assoc :controlFile
                                        (protobuf/ByteString-to-edn
                                          (.getControlFile arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getPackageName arg)
                         (not= ""))
                  (assoc :packageName (.getPackageName arg))
                (.getPackageType arg) (assoc :packageType
                                        (.name (.getPackageType arg))))]
      (global/strict! :gcp.artifact-registry.v1/AptArtifact res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A detailed representation of an Apt artifact. Information in the record\nis derived from the archive's control file.\nSee https://www.debian.org/doc/debian-policy/ch-controlfields.html\n\nProtobuf type `google.devtools.artifactregistry.v1.AptArtifact`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/AptArtifact}
   [:architecture
    {:optional true,
     :read-only true,
     :doc
       "Output only. Operating system architecture of the artifact.\n\n`string architecture = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:component
    {:optional true,
     :read-only true,
     :doc
       "Output only. Repository component of the artifact.\n\n`string component = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:controlFile
    {:optional true,
     :read-only true,
     :doc
       "Output only. Contents of the artifact's control metadata file.\n\n`bytes control_file = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/ByteString]
   [:name
    {:optional true,
     :read-only true,
     :doc
       "Output only. The Artifact Registry resource name of the artifact.\n\n`string name = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:packageName
    {:optional true,
     :read-only true,
     :doc
       "Output only. The Apt package name of the artifact.\n\n`string package_name = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:packageType
    {:optional true,
     :read-only true,
     :doc
       "Output only. An artifact is a binary or source package.\n\n`.google.devtools.artifactregistry.v1.AptArtifact.PackageType package_type = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:enum {:closed true} "PACKAGE_TYPE_UNSPECIFIED" "BINARY" "SOURCE"]]])

(global/include-registry! "gcp.artifact-registry.v1.AptArtifact"
                          {:gcp.artifact-registry.v1/AptArtifact schema,
                           :gcp.artifact-registry.v1/AptArtifact.PackageType
                             PackageType-schema})