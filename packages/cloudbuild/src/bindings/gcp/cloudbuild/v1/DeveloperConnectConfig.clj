;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.DeveloperConnectConfig
  {:doc
     "This config defines the location of a source through Developer Connect.\n\nProtobuf type `google.devtools.cloudbuild.v1.DeveloperConnectConfig`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.DeveloperConnectConfig"
   :gcp.dev/certification
     {:base-seed 1798854185526
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854185526 :standard 1798854185527 :stress 1798854185528}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:05.529667671Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 DeveloperConnectConfig
            DeveloperConnectConfig$Builder]))

(declare from-edn to-edn)

(defn ^DeveloperConnectConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/DeveloperConnectConfig arg :from-edn)
  (let [builder (DeveloperConnectConfig/newBuilder)]
    (when (some? (get arg :dir)) (.setDir builder (get arg :dir)))
    (when (some? (get arg :gitRepositoryLink))
      (.setGitRepositoryLink builder (get arg :gitRepositoryLink)))
    (when (some? (get arg :revision))
      (.setRevision builder (get arg :revision)))
    (.build builder)))

(defn to-edn
  [^DeveloperConnectConfig arg]
  (when arg
    (let [res (cond-> {:dir (.getDir arg),
                       :gitRepositoryLink (.getGitRepositoryLink arg),
                       :revision (.getRevision arg)})]
      (global/strict! :gcp.cloudbuild.v1/DeveloperConnectConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "This config defines the location of a source through Developer Connect.\n\nProtobuf type `google.devtools.cloudbuild.v1.DeveloperConnectConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/DeveloperConnectConfig}
   [:dir
    {:doc
       "Required. Directory, relative to the source root, in which to run the\nbuild.\n\n`string dir = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:gitRepositoryLink
    {:doc
       "Required. The Developer Connect Git repository link, formatted as\n`projects/*/locations/*/connections/*/gitRepositoryLink/*`.\n\n`string git_repository_link = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:revision
    {:doc
       "Required. The revision to fetch from the Git repository such as a branch, a\ntag, a commit SHA, or any Git ref.\n\n`string revision = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.DeveloperConnectConfig"
                          {:gcp.cloudbuild.v1/DeveloperConnectConfig schema})