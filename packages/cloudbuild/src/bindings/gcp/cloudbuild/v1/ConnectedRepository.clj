;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.ConnectedRepository
  {:doc
     "Location of the source in a 2nd-gen Google Cloud Build repository resource.\n\nProtobuf type `google.devtools.cloudbuild.v1.ConnectedRepository`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.ConnectedRepository"
   :gcp.dev/certification
     {:base-seed 1798854183602
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183602 :standard 1798854183603 :stress 1798854183604}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.606682800Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 ConnectedRepository
            ConnectedRepository$Builder]))

(declare from-edn to-edn)

(defn ^ConnectedRepository from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/ConnectedRepository arg :from-edn)
  (let [builder (ConnectedRepository/newBuilder)]
    (when (some? (get arg :dir)) (.setDir builder (get arg :dir)))
    (when (some? (get arg :repository))
      (.setRepository builder (get arg :repository)))
    (when (some? (get arg :revision))
      (.setRevision builder (get arg :revision)))
    (.build builder)))

(defn to-edn
  [^ConnectedRepository arg]
  (when arg
    (let [res (cond-> {:repository (.getRepository arg),
                       :revision (.getRevision arg)}
                (some->> (.getDir arg)
                         (not= ""))
                  (assoc :dir (.getDir arg)))]
      (global/strict! :gcp.cloudbuild.v1/ConnectedRepository res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Location of the source in a 2nd-gen Google Cloud Build repository resource.\n\nProtobuf type `google.devtools.cloudbuild.v1.ConnectedRepository`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/ConnectedRepository}
   [:dir
    {:optional true,
     :doc
       "Optional. Directory, relative to the source root, in which to run the\nbuild.\n\n`string dir = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:repository
    {:doc
       "Required. Name of the Google Cloud Build repository, formatted as\n`projects/*/locations/*/connections/*/repositories/*`.\n\n`string repository = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:revision
    {:doc
       "Required. The revision to fetch from the Git repository such as a branch, a\ntag, a commit SHA, or any Git ref.\n\n`string revision = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.ConnectedRepository"
                          {:gcp.cloudbuild.v1/ConnectedRepository schema})