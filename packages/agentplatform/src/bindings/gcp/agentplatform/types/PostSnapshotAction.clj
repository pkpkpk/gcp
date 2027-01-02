;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.PostSnapshotAction
  {:doc
     "Input only. Action to take on the source SandboxEnvironment after the snapshot is taken. This\nfield is only used in CreateSandboxEnvironmentSnapshotRequest and it is not stored in the\nresource."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.PostSnapshotAction"
   :gcp.dev/certification
     {:base-seed 1798888671146
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671146 :standard 1798888671147 :stress 1798888671148}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:51.148931276Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types PostSnapshotAction
            PostSnapshotAction$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for PostSnapshotAction.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.agentplatform.types/PostSnapshotAction.Known}
   "POST_SNAPSHOT_ACTION_UNSPECIFIED" "RUNNING" "PAUSE"])

(defn ^PostSnapshotAction from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/PostSnapshotAction arg :from-edn)
  (PostSnapshotAction. arg))

(defn to-edn
  [^PostSnapshotAction arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.agentplatform.types/PostSnapshotAction res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Input only. Action to take on the source SandboxEnvironment after the snapshot is taken. This\nfield is only used in CreateSandboxEnvironmentSnapshotRequest and it is not stored in the\nresource.",
    :gcp/category :string-enum,
    :gcp/key :gcp.agentplatform.types/PostSnapshotAction}
   "POST_SNAPSHOT_ACTION_UNSPECIFIED" "RUNNING" "PAUSE"])

(global/include-registry! "gcp.agentplatform.types.PostSnapshotAction"
                          {:gcp.agentplatform.types/PostSnapshotAction schema,
                           :gcp.agentplatform.types/PostSnapshotAction.Known
                             Known-schema})