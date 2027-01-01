;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.CleanupPolicyMostRecentVersions
  {:doc
     "<pre>\nCleanupPolicyMostRecentVersions is an alternate condition of a CleanupPolicy\nfor retaining a minimum number of versions.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.CleanupPolicyMostRecentVersions}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.CleanupPolicyMostRecentVersions"
   :gcp.dev/certification
     {:base-seed 1798637249067
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637249067 :standard 1798637249068 :stress 1798637249069}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:29.075837319Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1
            CleanupPolicyMostRecentVersions
            CleanupPolicyMostRecentVersions$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^CleanupPolicyMostRecentVersions from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/CleanupPolicyMostRecentVersions
                  arg
                  :from-edn)
  (let [builder (CleanupPolicyMostRecentVersions/newBuilder)]
    (when (some? (get arg :keepCount))
      (.setKeepCount builder (int (get arg :keepCount))))
    (when (seq (get arg :packageNamePrefixes))
      (.addAllPackageNamePrefixes builder (seq (get arg :packageNamePrefixes))))
    (.build builder)))

(defn to-edn
  [^CleanupPolicyMostRecentVersions arg]
  (when arg
    (let [res (cond-> {}
                (.hasKeepCount arg) (assoc :keepCount (.getKeepCount arg))
                (seq (.getPackageNamePrefixesList arg))
                  (assoc :packageNamePrefixes
                    (protobuf/ProtocolStringList-to-edn
                      (.getPackageNamePrefixesList arg))))]
      (global/strict! :gcp.artifact-registry.v1/CleanupPolicyMostRecentVersions
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nCleanupPolicyMostRecentVersions is an alternate condition of a CleanupPolicy\nfor retaining a minimum number of versions.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.CleanupPolicyMostRecentVersions}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/CleanupPolicyMostRecentVersions}
   [:keepCount
    {:optional true,
     :getter-doc
       "<pre>\nMinimum number of versions to keep.\n</pre>\n\n<code>optional int32 keep_count = 2;</code>\n\n@return The keepCount.",
     :setter-doc
       "<pre>\nMinimum number of versions to keep.\n</pre>\n\n<code>optional int32 keep_count = 2;</code>\n\n@param value The keepCount to set.\n@return This builder for chaining."}
    :i32]
   [:packageNamePrefixes
    {:optional true,
     :getter-doc
       "<pre>\nList of package name prefixes that will apply this rule.\n</pre>\n\n<code>repeated string package_name_prefixes = 1;</code>\n\n@return A list containing the packageNamePrefixes.",
     :setter-doc
       "<pre>\nList of package name prefixes that will apply this rule.\n</pre>\n\n<code>repeated string package_name_prefixes = 1;</code>\n\n@param values The packageNamePrefixes to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry!
  "gcp.artifact-registry.v1.CleanupPolicyMostRecentVersions"
  {:gcp.artifact-registry.v1/CleanupPolicyMostRecentVersions schema})