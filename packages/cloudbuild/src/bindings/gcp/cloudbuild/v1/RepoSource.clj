;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.RepoSource
  {:doc
     "Location of the source in a Google Cloud Source Repository.\n\nProtobuf type `google.devtools.cloudbuild.v1.RepoSource`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.RepoSource"
   :gcp.dev/certification
     {:base-seed 1798854185612
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854185612 :standard 1798854185613 :stress 1798854185614}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:05.641215481Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   seq simple-keyword? some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 RepoSource RepoSource$Builder
            RepoSource$RevisionCase]))

(declare from-edn to-edn RevisionCase-from-edn RevisionCase-to-edn)

(def RevisionCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/RepoSource.RevisionCase} "BRANCH_NAME"
   "TAG_NAME" "COMMIT_SHA" "REVISION_NOT_SET"])

(defn ^RepoSource from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/RepoSource arg :from-edn)
  (let [builder (RepoSource/newBuilder)]
    (when (some? (get arg :dir)) (.setDir builder (get arg :dir)))
    (when (some? (get arg :invertRegex))
      (.setInvertRegex builder (get arg :invertRegex)))
    (when (some? (get arg :projectId))
      (.setProjectId builder (get arg :projectId)))
    (when (some? (get arg :repoName))
      (.setRepoName builder (get arg :repoName)))
    (when (seq (get arg :substitutions))
      (.putAllSubstitutions builder
                            (global/stringify-keys (get arg :substitutions))))
    (cond (contains? arg :branchName) (.setBranchName builder
                                                      (get arg :branchName))
          (contains? arg :commitSha) (.setCommitSha builder
                                                    (get arg :commitSha))
          (contains? arg :tagName) (.setTagName builder (get arg :tagName)))
    (.build builder)))

(defn to-edn
  [^RepoSource arg]
  (when arg
    (let [res (let [res (cond-> {:repoName (.getRepoName arg)}
                          (some->> (.getDir arg)
                                   (not= ""))
                            (assoc :dir (.getDir arg))
                          (.getInvertRegex arg) (assoc :invertRegex
                                                  (.getInvertRegex arg))
                          (some->> (.getProjectId arg)
                                   (not= ""))
                            (assoc :projectId (.getProjectId arg))
                          (seq (.getSubstitutionsMap arg))
                            (assoc :substitutions
                              (global/keywordize-keys (.getSubstitutionsMap
                                                        arg))))
                    res (case (.name (.getRevisionCase arg))
                          "BRANCH_NAME" (assoc res
                                          :branchName (.getBranchName arg))
                          "COMMIT_SHA" (assoc res
                                         :commitSha (.getCommitSha arg))
                          "TAG_NAME" (assoc res :tagName (.getTagName arg))
                          res)]
                res)]
      (global/strict! :gcp.cloudbuild.v1/RepoSource res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "Location of the source in a Google Cloud Source Repository.\n\nProtobuf type `google.devtools.cloudbuild.v1.RepoSource`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v1/RepoSource}
   [:map {:closed true}
    [:branchName
     {:optional true,
      :doc
        "Regex matching branches to build.\n\nThe syntax of the regular expressions accepted is the syntax accepted by\nRE2 and described at https://github.com/google/re2/wiki/Syntax\n\n`string branch_name = 3;`"}
     [:string {:min 1, :gen/max 1}]]
    [:commitSha
     {:optional true,
      :doc "Explicit commit SHA to build.\n\n`string commit_sha = 5;`"}
     [:string {:min 1, :gen/max 1}]]
    [:dir
     {:optional true,
      :doc
        "Optional. Directory, relative to the source root, in which to run the\nbuild.\n\nThis must be a relative path. If a step's `dir` is specified and is an\nabsolute path, this value is ignored for that step's execution.\n\n`string dir = 7 [(.google.api.field_behavior) = OPTIONAL];`"}
     [:string {:min 1, :gen/max 1}]]
    [:invertRegex
     {:optional true,
      :doc
        "Optional. Only trigger a build if the revision regex does NOT match the\nrevision regex.\n\n`bool invert_regex = 8 [(.google.api.field_behavior) = OPTIONAL];`"}
     :boolean]
    [:projectId
     {:optional true,
      :doc
        "Optional. ID of the project that owns the Cloud Source Repository. If\nomitted, the project ID requesting the build is assumed.\n\n`string project_id = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
     [:string {:min 1, :gen/max 1}]]
    [:repoName
     {:doc
        "Required. Name of the Cloud Source Repository.\n\n`string repo_name = 2 [(.google.api.field_behavior) = REQUIRED];`"}
     [:string {:min 1, :gen/max 1}]]
    [:substitutions
     {:optional true,
      :doc
        "Optional. Substitutions to use in a triggered build.\nShould only be used with RunBuildTrigger\n\n`map<string, string> substitutions = 9 [(.google.api.field_behavior) = OPTIONAL];`"}
     [:map-of [:or simple-keyword? [:string {:min 1}]]
      [:string {:min 1, :gen/max 1}]]]
    [:tagName
     {:optional true,
      :doc
        "Regex matching tags to build.\n\nThe syntax of the regular expressions accepted is the syntax accepted by\nRE2 and described at https://github.com/google/re2/wiki/Syntax\n\n`string tag_name = 4;`"}
     [:string {:min 1, :gen/max 1}]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:branchName :tagName :commitSha}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:branchName :tagName :commitSha}))
                 1)))]])

(global/include-registry! "gcp.cloudbuild.v1.RepoSource"
                          {:gcp.cloudbuild.v1/RepoSource schema,
                           :gcp.cloudbuild.v1/RepoSource.RevisionCase
                             RevisionCase-schema})