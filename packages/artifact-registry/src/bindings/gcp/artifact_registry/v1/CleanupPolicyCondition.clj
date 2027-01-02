;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.CleanupPolicyCondition
  {:doc
     "CleanupPolicyCondition is a set of conditions attached to a CleanupPolicy.\nIf multiple entries are set, all must be satisfied for the condition to be\nsatisfied.\n\nProtobuf type `google.devtools.artifactregistry.v1.CleanupPolicyCondition`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.CleanupPolicyCondition"
   :gcp.dev/certification
     {:base-seed 1798842796756
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842796756 :standard 1798842796757 :stress 1798842796758}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:16.784458895Z"}}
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
      "Statuses applying to versions.\n\nProtobuf enum `google.devtools.artifactregistry.v1.CleanupPolicyCondition.TagState`",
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
      "CleanupPolicyCondition is a set of conditions attached to a CleanupPolicy.\nIf multiple entries are set, all must be satisfied for the condition to be\nsatisfied.\n\nProtobuf type `google.devtools.artifactregistry.v1.CleanupPolicyCondition`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/CleanupPolicyCondition}
   [:newerThan
    {:optional true,
     :doc
       "Match versions newer than a duration.\n\n`optional .google.protobuf.Duration newer_than = 7;`"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:olderThan
    {:optional true,
     :doc
       "Match versions older than a duration.\n\n`optional .google.protobuf.Duration older_than = 6;`"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:packageNamePrefixes
    {:optional true,
     :doc
       "Match versions by package prefix. Applied on any prefix match.\n\n`repeated string package_name_prefixes = 5;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:tagPrefixes
    {:optional true,
     :doc
       "Match versions by tag prefix. Applied on any prefix match.\n\n`repeated string tag_prefixes = 3;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:tagState
    {:optional true,
     :doc
       "Match versions by tag status.\n\n`optional .google.devtools.artifactregistry.v1.CleanupPolicyCondition.TagState tag_state = 2;`"}
    [:enum {:closed true} "TAG_STATE_UNSPECIFIED" "TAGGED" "UNTAGGED" "ANY"]]
   [:versionNamePrefixes
    {:optional true,
     :doc
       "Match versions by version name prefix. Applied on any prefix match.\n\n`repeated string version_name_prefixes = 4;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry!
  "gcp.artifact-registry.v1.CleanupPolicyCondition"
  {:gcp.artifact-registry.v1/CleanupPolicyCondition schema,
   :gcp.artifact-registry.v1/CleanupPolicyCondition.TagState TagState-schema})