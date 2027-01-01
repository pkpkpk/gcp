;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.CleanupPolicyCondition
  {:doc
     "<pre>\nCleanupPolicyCondition is a set of conditions attached to a CleanupPolicy.\nIf multiple entries are set, all must be satisfied for the condition to be\nsatisfied.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.CleanupPolicyCondition}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.CleanupPolicyCondition"
   :gcp.dev/certification
     {:base-seed 1798637249015
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637249015 :standard 1798637249016 :stress 1798637249017}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:29.041187239Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 CleanupPolicyCondition
            CleanupPolicyCondition$Builder CleanupPolicyCondition$TagState]
           [com.google.protobuf Duration ProtocolStringList]))

(declare from-edn to-edn TagState-from-edn TagState-to-edn)

(def TagState-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nStatuses applying to versions.\n</pre>\n\nProtobuf enum {@code google.devtools.artifactregistry.v1.CleanupPolicyCondition.TagState}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/CleanupPolicyCondition.TagState}
   "TAG_STATE_UNSPECIFIED" "TAGGED" "UNTAGGED" "ANY"])

(defn ^CleanupPolicyCondition from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/CleanupPolicyCondition
                  arg
                  :from-edn)
  (let [builder (CleanupPolicyCondition/newBuilder)]
    (when (some? (get arg :newerThan))
      (.setNewerThan builder (protobuf/Duration-from-edn (get arg :newerThan))))
    (when (some? (get arg :olderThan))
      (.setOlderThan builder (protobuf/Duration-from-edn (get arg :olderThan))))
    (when (seq (get arg :packageNamePrefixes))
      (.addAllPackageNamePrefixes builder (seq (get arg :packageNamePrefixes))))
    (when (seq (get arg :tagPrefixes))
      (.addAllTagPrefixes builder (seq (get arg :tagPrefixes))))
    (when (some? (get arg :tagState))
      (.setTagState builder
                    (CleanupPolicyCondition$TagState/valueOf (get arg
                                                                  :tagState))))
    (when (seq (get arg :versionNamePrefixes))
      (.addAllVersionNamePrefixes builder (seq (get arg :versionNamePrefixes))))
    (.build builder)))

(defn to-edn
  [^CleanupPolicyCondition arg]
  (when arg
    (let [res (cond-> {}
                (.hasNewerThan arg) (assoc :newerThan
                                      (protobuf/Duration-to-edn (.getNewerThan
                                                                  arg)))
                (.hasOlderThan arg) (assoc :olderThan
                                      (protobuf/Duration-to-edn (.getOlderThan
                                                                  arg)))
                (seq (.getPackageNamePrefixesList arg))
                  (assoc :packageNamePrefixes
                    (protobuf/ProtocolStringList-to-edn
                      (.getPackageNamePrefixesList arg)))
                (seq (.getTagPrefixesList arg))
                  (assoc :tagPrefixes
                    (protobuf/ProtocolStringList-to-edn (.getTagPrefixesList
                                                          arg)))
                (.hasTagState arg) (assoc :tagState (.name (.getTagState arg)))
                (seq (.getVersionNamePrefixesList arg))
                  (assoc :versionNamePrefixes
                    (protobuf/ProtocolStringList-to-edn
                      (.getVersionNamePrefixesList arg))))]
      (global/strict! :gcp.artifact-registry.v1/CleanupPolicyCondition
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nCleanupPolicyCondition is a set of conditions attached to a CleanupPolicy.\nIf multiple entries are set, all must be satisfied for the condition to be\nsatisfied.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.CleanupPolicyCondition}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/CleanupPolicyCondition}
   [:newerThan
    {:optional true,
     :getter-doc
       "<pre>\nMatch versions newer than a duration.\n</pre>\n\n<code>optional .google.protobuf.Duration newer_than = 7;</code>\n\n@return The newerThan.",
     :setter-doc
       "<pre>\nMatch versions newer than a duration.\n</pre>\n\n<code>optional .google.protobuf.Duration newer_than = 7;</code>"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:olderThan
    {:optional true,
     :getter-doc
       "<pre>\nMatch versions older than a duration.\n</pre>\n\n<code>optional .google.protobuf.Duration older_than = 6;</code>\n\n@return The olderThan.",
     :setter-doc
       "<pre>\nMatch versions older than a duration.\n</pre>\n\n<code>optional .google.protobuf.Duration older_than = 6;</code>"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:packageNamePrefixes
    {:optional true,
     :getter-doc
       "<pre>\nMatch versions by package prefix. Applied on any prefix match.\n</pre>\n\n<code>repeated string package_name_prefixes = 5;</code>\n\n@return A list containing the packageNamePrefixes.",
     :setter-doc
       "<pre>\nMatch versions by package prefix. Applied on any prefix match.\n</pre>\n\n<code>repeated string package_name_prefixes = 5;</code>\n\n@param values The packageNamePrefixes to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:tagPrefixes
    {:optional true,
     :getter-doc
       "<pre>\nMatch versions by tag prefix. Applied on any prefix match.\n</pre>\n\n<code>repeated string tag_prefixes = 3;</code>\n\n@return A list containing the tagPrefixes.",
     :setter-doc
       "<pre>\nMatch versions by tag prefix. Applied on any prefix match.\n</pre>\n\n<code>repeated string tag_prefixes = 3;</code>\n\n@param values The tagPrefixes to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:tagState
    {:optional true,
     :getter-doc
       "<pre>\nMatch versions by tag status.\n</pre>\n\n<code>\noptional .google.devtools.artifactregistry.v1.CleanupPolicyCondition.TagState tag_state = 2;\n</code>\n\n@return The tagState.",
     :setter-doc
       "<pre>\nMatch versions by tag status.\n</pre>\n\n<code>\noptional .google.devtools.artifactregistry.v1.CleanupPolicyCondition.TagState tag_state = 2;\n</code>\n\n@param value The tagState to set.\n@return This builder for chaining."}
    [:enum {:closed true} "TAG_STATE_UNSPECIFIED" "TAGGED" "UNTAGGED" "ANY"]]
   [:versionNamePrefixes
    {:optional true,
     :getter-doc
       "<pre>\nMatch versions by version name prefix. Applied on any prefix match.\n</pre>\n\n<code>repeated string version_name_prefixes = 4;</code>\n\n@return A list containing the versionNamePrefixes.",
     :setter-doc
       "<pre>\nMatch versions by version name prefix. Applied on any prefix match.\n</pre>\n\n<code>repeated string version_name_prefixes = 4;</code>\n\n@param values The versionNamePrefixes to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry!
  "gcp.artifact-registry.v1.CleanupPolicyCondition"
  {:gcp.artifact-registry.v1/CleanupPolicyCondition schema,
   :gcp.artifact-registry.v1/CleanupPolicyCondition.TagState TagState-schema})