;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.CleanupPolicy
  {:doc
     "Artifact policy configuration for repository cleanup policies.\n\nProtobuf type `google.devtools.artifactregistry.v1.CleanupPolicy`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.CleanupPolicy"
   :gcp.dev/certification
     {:base-seed 1798842796921
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842796921 :standard 1798842796922 :stress 1798842796923}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:16.961639056Z"}}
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
      "Action type for a cleanup policy.\n\nProtobuf enum `google.devtools.artifactregistry.v1.CleanupPolicy.Action`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.artifact-registry.v1/CleanupPolicy.Action}
   "ACTION_UNSPECIFIED" "DELETE" "KEEP"])

(def ConditionTypeCase-schema
  [:enum
   {:closed true,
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
      "Artifact policy configuration for repository cleanup policies.\n\nProtobuf type `google.devtools.artifactregistry.v1.CleanupPolicy`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.artifact-registry.v1/CleanupPolicy}
   [:map {:closed true}
    [:action
     {:optional true,
      :doc
        "Policy action.\n\n`.google.devtools.artifactregistry.v1.CleanupPolicy.Action action = 3;`"}
     [:enum {:closed true} "ACTION_UNSPECIFIED" "DELETE" "KEEP"]]
    [:condition
     {:optional true,
      :doc
        "Policy condition for matching versions.\n\n`.google.devtools.artifactregistry.v1.CleanupPolicyCondition condition = 2;`"}
     :gcp.artifact-registry.v1/CleanupPolicyCondition]
    [:id
     {:optional true,
      :doc "The user-provided ID of the cleanup policy.\n\n`string id = 1;`"}
     [:string {:min 1, :gen/max 1}]]
    [:mostRecentVersions
     {:optional true,
      :doc
        "Policy condition for retaining a minimum number of versions. May only be\nspecified with a Keep action.\n\n`.google.devtools.artifactregistry.v1.CleanupPolicyMostRecentVersions most_recent_versions = 4;`"}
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