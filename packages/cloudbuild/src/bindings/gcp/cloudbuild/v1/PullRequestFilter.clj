;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.PullRequestFilter
  {:doc
     "PullRequestFilter contains filter properties for matching GitHub Pull\nRequests.\n\nProtobuf type `google.devtools.cloudbuild.v1.PullRequestFilter`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.PullRequestFilter"
   :gcp.dev/certification
     {:base-seed 1798854186985
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854186985 :standard 1798854186986 :stress 1798854186987}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:07.007771669Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 PullRequestFilter PullRequestFilter$Builder
            PullRequestFilter$CommentControl PullRequestFilter$GitRefCase]))

(declare from-edn
         to-edn
         CommentControl-from-edn
         CommentControl-to-edn
         GitRefCase-from-edn
         GitRefCase-to-edn)

(def CommentControl-schema
  [:enum
   {:closed true,
    :doc
      "Controls whether or not a `/gcbrun` comment is required from a user with\nrepository write permission or above in order to\ntrigger Build runs for pull requests. Pull Request update events differ\nbetween repo types.\nCheck repo specific guides\n([GitHub](https://cloud.google.com/build/docs/automating-builds/github/build-repos-from-github-enterprise#creating_a_github_enterprise_trigger),\n[Bitbucket](https://cloud.google.com/build/docs/automating-builds/bitbucket/build-repos-from-bitbucket-server#creating_a_bitbucket_server_trigger),\n[GitLab](https://cloud.google.com/build/docs/automating-builds/gitlab/build-repos-from-gitlab#creating_a_gitlab_trigger)\nfor details.\n\nProtobuf enum `google.devtools.cloudbuild.v1.PullRequestFilter.CommentControl`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/PullRequestFilter.CommentControl}
   "COMMENTS_DISABLED" "COMMENTS_ENABLED"
   "COMMENTS_ENABLED_FOR_EXTERNAL_CONTRIBUTORS_ONLY"])

(def GitRefCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/PullRequestFilter.GitRefCase} "BRANCH"
   "GITREF_NOT_SET"])

(defn ^PullRequestFilter from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/PullRequestFilter arg :from-edn)
  (let [builder (PullRequestFilter/newBuilder)]
    (when (some? (get arg :commentControl))
      (.setCommentControl builder
                          (PullRequestFilter$CommentControl/valueOf
                            (get arg :commentControl))))
    (when (some? (get arg :invertRegex))
      (.setInvertRegex builder (get arg :invertRegex)))
    (cond (contains? arg :branch) (.setBranch builder (get arg :branch)))
    (.build builder)))

(defn to-edn
  [^PullRequestFilter arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (.getCommentControl arg) (assoc :commentControl
                                                     (.name (.getCommentControl
                                                              arg)))
                          (.getInvertRegex arg) (assoc :invertRegex
                                                  (.getInvertRegex arg)))
                    res (case (.name (.getGitRefCase arg))
                          "BRANCH" (assoc res :branch (.getBranch arg))
                          res)]
                res)]
      (global/strict! :gcp.cloudbuild.v1/PullRequestFilter res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "PullRequestFilter contains filter properties for matching GitHub Pull\nRequests.\n\nProtobuf type `google.devtools.cloudbuild.v1.PullRequestFilter`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v1/PullRequestFilter}
   [:map {:closed true}
    [:branch
     {:optional true,
      :doc
        "Regex of branches to match.\n\nThe syntax of the regular expressions accepted is the syntax accepted by\nRE2 and described at https://github.com/google/re2/wiki/Syntax\n\n`string branch = 2;`"}
     [:string {:min 1, :gen/max 1}]]
    [:commentControl
     {:optional true,
      :doc
        "If CommentControl is enabled, depending on the setting, builds may not\nfire until a repository writer comments `/gcbrun` on a pull\nrequest or `/gcbrun` is in the pull request description.\nOnly PR comments that contain `/gcbrun` will trigger builds.\n\nIf CommentControl is set to disabled, comments with `/gcbrun` from a user\nwith repository write permission or above will\nstill trigger builds to run.\n\n`.google.devtools.cloudbuild.v1.PullRequestFilter.CommentControl comment_control = 5;`"}
     [:enum {:closed true} "COMMENTS_DISABLED" "COMMENTS_ENABLED"
      "COMMENTS_ENABLED_FOR_EXTERNAL_CONTRIBUTORS_ONLY"]]
    [:invertRegex
     {:optional true,
      :doc
        "If true, branches that do NOT match the git_ref will trigger a build.\n\n`bool invert_regex = 6;`"}
     :boolean]]
   [:fn {:error/message "Only one of these keys may be present: #{:branch}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:branch})) 1)))]])

(global/include-registry!
  "gcp.cloudbuild.v1.PullRequestFilter"
  {:gcp.cloudbuild.v1/PullRequestFilter schema,
   :gcp.cloudbuild.v1/PullRequestFilter.CommentControl CommentControl-schema,
   :gcp.cloudbuild.v1/PullRequestFilter.GitRefCase GitRefCase-schema})