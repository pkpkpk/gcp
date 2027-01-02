;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.GitSource
  {:doc
     "Location of the source in any accessible Git repository.\n\nProtobuf type `google.devtools.cloudbuild.v1.GitSource`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.GitSource"
   :gcp.dev/certification
     {:base-seed 1798854185558
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854185558 :standard 1798854185559 :stress 1798854185560}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:05.562326592Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 GitSource GitSource$Builder]))

(declare from-edn to-edn)

(defn ^GitSource from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/GitSource arg :from-edn)
  (let [builder (GitSource/newBuilder)]
    (when (some? (get arg :dir)) (.setDir builder (get arg :dir)))
    (when (some? (get arg :revision))
      (.setRevision builder (get arg :revision)))
    (when (some? (get arg :url)) (.setUrl builder (get arg :url)))
    (.build builder)))

(defn to-edn
  [^GitSource arg]
  (when arg
    (let [res (cond-> {:url (.getUrl arg)}
                (some->> (.getDir arg)
                         (not= ""))
                  (assoc :dir (.getDir arg))
                (some->> (.getRevision arg)
                         (not= ""))
                  (assoc :revision (.getRevision arg)))]
      (global/strict! :gcp.cloudbuild.v1/GitSource res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Location of the source in any accessible Git repository.\n\nProtobuf type `google.devtools.cloudbuild.v1.GitSource`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/GitSource}
   [:dir
    {:optional true,
     :doc
       "Optional. Directory, relative to the source root, in which to run the\nbuild.\n\nThis must be a relative path. If a step's `dir` is specified and is an\nabsolute path, this value is ignored for that step's execution.\n\n`string dir = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:revision
    {:optional true,
     :doc
       "Optional. The revision to fetch from the Git repository such as a branch, a\ntag, a commit SHA, or any Git ref.\n\nCloud Build uses `git fetch` to fetch the revision from the Git\nrepository; therefore make sure that the string you provide for `revision`\nis parsable  by the command. For information on string values accepted by\n`git fetch`, see\nhttps://git-scm.com/docs/gitrevisions#_specifying_revisions. For\ninformation on `git fetch`, see https://git-scm.com/docs/git-fetch.\n\n`string revision = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:url
    {:doc
       "Required. Location of the Git repo to build.\n\nThis will be used as a `git remote`, see\nhttps://git-scm.com/docs/git-remote.\n\n`string url = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.GitSource"
                          {:gcp.cloudbuild.v1/GitSource schema})