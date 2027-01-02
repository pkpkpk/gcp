;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.PushFilter
  {:doc
     "Push contains filter properties for matching GitHub git pushes.\n\nProtobuf type `google.devtools.cloudbuild.v1.PushFilter`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.PushFilter"
   :gcp.dev/certification
     {:base-seed 1798854187043
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854187043 :standard 1798854187044 :stress 1798854187045}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:07.064777413Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 PushFilter PushFilter$Builder
            PushFilter$GitRefCase]))

(declare from-edn to-edn GitRefCase-from-edn GitRefCase-to-edn)

(def GitRefCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/PushFilter.GitRefCase} "BRANCH" "TAG"
   "GITREF_NOT_SET"])

(defn ^PushFilter from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/PushFilter arg :from-edn)
  (let [builder (PushFilter/newBuilder)]
    (when (some? (get arg :invertRegex))
      (.setInvertRegex builder (get arg :invertRegex)))
    (cond (contains? arg :branch) (.setBranch builder (get arg :branch))
          (contains? arg :tag) (.setTag builder (get arg :tag)))
    (.build builder)))

(defn to-edn
  [^PushFilter arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (.getInvertRegex arg) (assoc :invertRegex
                                                  (.getInvertRegex arg)))
                    res (case (.name (.getGitRefCase arg))
                          "BRANCH" (assoc res :branch (.getBranch arg))
                          "TAG" (assoc res :tag (.getTag arg))
                          res)]
                res)]
      (global/strict! :gcp.cloudbuild.v1/PushFilter res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "Push contains filter properties for matching GitHub git pushes.\n\nProtobuf type `google.devtools.cloudbuild.v1.PushFilter`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v1/PushFilter}
   [:map {:closed true}
    [:branch
     {:optional true,
      :doc
        "Regexes matching branches to build.\n\nThe syntax of the regular expressions accepted is the syntax accepted by\nRE2 and described at https://github.com/google/re2/wiki/Syntax\n\n`string branch = 2;`"}
     [:string {:min 1, :gen/max 1}]]
    [:invertRegex
     {:optional true,
      :doc
        "When true, only trigger a build if the revision regex does NOT match the\ngit_ref regex.\n\n`bool invert_regex = 4;`"}
     :boolean]
    [:tag
     {:optional true,
      :doc
        "Regexes matching tags to build.\n\nThe syntax of the regular expressions accepted is the syntax accepted by\nRE2 and described at https://github.com/google/re2/wiki/Syntax\n\n`string tag = 3;`"}
     [:string {:min 1, :gen/max 1}]]]
   [:fn
    {:error/message "Only one of these keys may be present: #{:tag :branch}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:tag :branch})) 1)))]])

(global/include-registry! "gcp.cloudbuild.v1.PushFilter"
                          {:gcp.cloudbuild.v1/PushFilter schema,
                           :gcp.cloudbuild.v1/PushFilter.GitRefCase
                             GitRefCase-schema})