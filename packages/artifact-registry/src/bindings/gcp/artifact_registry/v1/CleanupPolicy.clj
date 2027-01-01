;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.CleanupPolicy
  {:doc
     "<pre>\nArtifact policy configuration for repository cleanup policies.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.CleanupPolicy}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.CleanupPolicy"
   :gcp.dev/certification
     {:base-seed 1798637249120
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637249120 :standard 1798637249121 :stress 1798637249122}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:29.154346877Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   some->> some? when])
  (:require [gcp.artifact-registry.v1.CleanupPolicyCondition :as
             CleanupPolicyCondition]
            [gcp.artifact-registry.v1.CleanupPolicyMostRecentVersions :as
             CleanupPolicyMostRecentVersions]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 CleanupPolicy
            CleanupPolicy$Action CleanupPolicy$Builder
            CleanupPolicy$ConditionTypeCase]))

(declare from-edn
         to-edn
         Action-from-edn
         Action-to-edn
         ConditionTypeCase-from-edn
         ConditionTypeCase-to-edn)

(def Action-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nAction type for a cleanup policy.\n</pre>\n\nProtobuf enum {@code google.devtools.artifactregistry.v1.CleanupPolicy.Action}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/CleanupPolicy.Action}
   "ACTION_UNSPECIFIED" "DELETE" "KEEP"])

(def ConditionTypeCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/CleanupPolicy.ConditionTypeCase}
   "CONDITION" "MOST_RECENT_VERSIONS" "CONDITIONTYPE_NOT_SET"])

(defn ^CleanupPolicy from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/CleanupPolicy arg :from-edn)
  (let [builder (CleanupPolicy/newBuilder)]
    (when (some? (get arg :action))
      (.setAction builder (CleanupPolicy$Action/valueOf (get arg :action))))
    (when (some? (get arg :id)) (.setId builder (get arg :id)))
    (cond (contains? arg :condition) (.setCondition
                                       builder
                                       (CleanupPolicyCondition/from-edn
                                         (get arg :condition)))
          (contains? arg :mostRecentVersions)
            (.setMostRecentVersions builder
                                    (CleanupPolicyMostRecentVersions/from-edn
                                      (get arg :mostRecentVersions))))
    (.build builder)))

(defn to-edn
  [^CleanupPolicy arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (.getAction arg) (assoc :action
                                             (.name (.getAction arg)))
                          (some->> (.getId arg)
                                   (not= ""))
                            (assoc :id (.getId arg)))
                    res (case (.name (.getConditionTypeCase arg))
                          "CONDITION" (assoc res
                                        :condition
                                          (CleanupPolicyCondition/to-edn
                                            (.getCondition arg)))
                          "MOST_RECENT_VERSIONS"
                            (assoc res
                              :mostRecentVersions
                                (CleanupPolicyMostRecentVersions/to-edn
                                  (.getMostRecentVersions arg)))
                          res)]
                res)]
      (global/strict! :gcp.artifact-registry.v1/CleanupPolicy res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nArtifact policy configuration for repository cleanup policies.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.CleanupPolicy}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.artifact-registry.v1/CleanupPolicy}
   [:map {:closed true}
    [:action
     {:optional true,
      :getter-doc
        "<pre>\nPolicy action.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.CleanupPolicy.Action action = 3;</code>\n\n@return The action.",
      :setter-doc
        "<pre>\nPolicy action.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.CleanupPolicy.Action action = 3;</code>\n\n@param value The action to set.\n@return This builder for chaining."}
     [:enum {:closed true} "ACTION_UNSPECIFIED" "DELETE" "KEEP"]]
    [:condition
     {:optional true,
      :getter-doc
        "<pre>\nPolicy condition for matching versions.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.CleanupPolicyCondition condition = 2;</code>\n\n@return The condition.",
      :setter-doc
        "<pre>\nPolicy condition for matching versions.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.CleanupPolicyCondition condition = 2;</code>"}
     :gcp.artifact-registry.v1/CleanupPolicyCondition]
    [:id
     {:optional true,
      :getter-doc
        "<pre>\nThe user-provided ID of the cleanup policy.\n</pre>\n\n<code>string id = 1;</code>\n\n@return The id.",
      :setter-doc
        "<pre>\nThe user-provided ID of the cleanup policy.\n</pre>\n\n<code>string id = 1;</code>\n\n@param value The id to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:mostRecentVersions
     {:optional true,
      :getter-doc
        "<pre>\nPolicy condition for retaining a minimum number of versions. May only be\nspecified with a Keep action.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.CleanupPolicyMostRecentVersions most_recent_versions = 4;\n</code>\n\n@return The mostRecentVersions.",
      :setter-doc
        "<pre>\nPolicy condition for retaining a minimum number of versions. May only be\nspecified with a Keep action.\n</pre>\n\n<code>\n.google.devtools.artifactregistry.v1.CleanupPolicyMostRecentVersions most_recent_versions = 4;\n</code>"}
     :gcp.artifact-registry.v1/CleanupPolicyMostRecentVersions]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:mostRecentVersions :condition}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:mostRecentVersions :condition}))
                 1)))]])

(global/include-registry!
  "gcp.artifact-registry.v1.CleanupPolicy"
  {:gcp.artifact-registry.v1/CleanupPolicy schema,
   :gcp.artifact-registry.v1/CleanupPolicy.Action Action-schema,
   :gcp.artifact-registry.v1/CleanupPolicy.ConditionTypeCase
     ConditionTypeCase-schema})