;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.Dependency
  {:doc
     "A dependency that the Cloud Build worker will fetch before executing user\nsteps.\n\nProtobuf type `google.devtools.cloudbuild.v1.Dependency`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.Dependency"
   :gcp.dev/certification
     {:base-seed 1798854184398
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854184398 :standard 1798854184399 :stress 1798854184400}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:04.430557221Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let long
                   not= some->> some? when])
  (:require [gcp.global :as global])
  (:import
    [com.google.cloudbuild.v1 Dependency Dependency$Builder Dependency$DepCase
     Dependency$GenericArtifactDependency
     Dependency$GenericArtifactDependency$Builder Dependency$GitSourceDependency
     Dependency$GitSourceDependency$Builder Dependency$GitSourceRepository
     Dependency$GitSourceRepository$Builder
     Dependency$GitSourceRepository$RepotypeCase]))

(declare from-edn
         to-edn
         GenericArtifactDependency-from-edn
         GenericArtifactDependency-to-edn
         GitSourceDependency-from-edn
         GitSourceDependency-to-edn
         GitSourceRepository$RepotypeCase-from-edn
         GitSourceRepository$RepotypeCase-to-edn
         GitSourceRepository-from-edn
         GitSourceRepository-to-edn
         DepCase-from-edn
         DepCase-to-edn)

(defn
  ^Dependency$GenericArtifactDependency GenericArtifactDependency-from-edn
  [arg]
  (let [builder (Dependency$GenericArtifactDependency/newBuilder)]
    (when (some? (get arg :destPath))
      (.setDestPath builder (get arg :destPath)))
    (when (some? (get arg :resource))
      (.setResource builder (get arg :resource)))
    (.build builder)))

(defn
  GenericArtifactDependency-to-edn
  [^Dependency$GenericArtifactDependency arg]
  (when arg
    (cond-> {:resource (.getResource arg)}
      (some->> (.getDestPath arg)
               (not= ""))
        (assoc :destPath (.getDestPath arg)))))

(def GenericArtifactDependency-schema
  [:map
   {:closed true,
    :doc
      "Represents a generic artifact as a build dependency.\n\nProtobuf type `google.devtools.cloudbuild.v1.Dependency.GenericArtifactDependency`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/Dependency.GenericArtifactDependency}
   [:destPath
    {:optional true,
     :doc
       "Optional. Where the artifact files should be placed on the worker.\nRequired when specified in `Build.dependencies`.\n\n`string dest_path = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:resource
    {:doc
       "Required. The location to download the artifact files from. Ex:\nprojects/p1/locations/us/repositories/r1/packages/p1/versions/v1\n\n`string resource = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(defn ^Dependency$GitSourceDependency GitSourceDependency-from-edn
  [arg]
  (let [builder (Dependency$GitSourceDependency/newBuilder)]
    (when (some? (get arg :depth)) (.setDepth builder (long (get arg :depth))))
    (when (some? (get arg :destPath))
      (.setDestPath builder (get arg :destPath)))
    (when (some? (get arg :fetchTags))
      (.setFetchTags builder (get arg :fetchTags)))
    (when (some? (get arg :recurseSubmodules))
      (.setRecurseSubmodules builder (get arg :recurseSubmodules)))
    (when (some? (get arg :repository))
      (.setRepository builder
                      (GitSourceRepository-from-edn (get arg :repository))))
    (when (some? (get arg :revision))
      (.setRevision builder (get arg :revision)))
    (.build builder)))

(defn GitSourceDependency-to-edn
  [^Dependency$GitSourceDependency arg]
  (when arg
    (cond-> {:destPath (.getDestPath arg),
             :repository (GitSourceRepository-to-edn (.getRepository arg)),
             :revision (.getRevision arg)}
      (.getDepth arg) (assoc :depth (.getDepth arg))
      (.getFetchTags arg) (assoc :fetchTags (.getFetchTags arg))
      (.getRecurseSubmodules arg) (assoc :recurseSubmodules
                                    (.getRecurseSubmodules arg)))))

(def GitSourceDependency-schema
  [:map
   {:closed true,
    :doc
      "Represents a git repository as a build dependency.\n\nProtobuf type `google.devtools.cloudbuild.v1.Dependency.GitSourceDependency`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/Dependency.GitSourceDependency}
   [:depth
    {:optional true,
     :doc
       "Optional. How much history should be fetched for the build (default 1, -1\nfor all history).\n\n`int64 depth = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i64]
   [:destPath
    {:doc
       "Required. Where should the files be placed on the worker.\n\n`string dest_path = 5 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:fetchTags
    {:optional true,
     :doc
       "Optional. True if remote tags should be fetched too (default false).\nNote: when depth is 1 (default), git fetch only retrieves tags pointing\nto commits within the shallow boundary. Set depth to -1 to fetch all\nhistorical tags.\n\n`bool fetch_tags = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:recurseSubmodules
    {:optional true,
     :doc
       "Optional. True if submodules should be fetched too (default false).\n\n`bool recurse_submodules = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:repository
    {:doc
       "Required. The kind of repo (url or dev connect).\n\n`.google.devtools.cloudbuild.v1.Dependency.GitSourceRepository repository = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:ref :gcp.cloudbuild.v1/Dependency.GitSourceRepository]]
   [:revision
    {:doc
       "Required. The revision that we will fetch the repo at.\n\n`string revision = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(def GitSourceRepository$RepotypeCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/Dependency.GitSourceRepository.RepotypeCase}
   "URL" "DEVELOPER_CONNECT" "REPOTYPE_NOT_SET"])

(defn ^Dependency$GitSourceRepository GitSourceRepository-from-edn
  [arg]
  (let [builder (Dependency$GitSourceRepository/newBuilder)]
    (cond (contains? arg :developerConnect)
            (.setDeveloperConnect builder (get arg :developerConnect))
          (contains? arg :url) (.setUrl builder (get arg :url)))
    (.build builder)))

(defn GitSourceRepository-to-edn
  [^Dependency$GitSourceRepository arg]
  (when arg
    (let [res (cond-> {})
          res (case (.name (.getRepotypeCase arg))
                "DEVELOPER_CONNECT"
                  (assoc res :developerConnect (.getDeveloperConnect arg))
                "URL" (assoc res :url (.getUrl arg))
                res)]
      res)))

(def GitSourceRepository-schema
  [:and
   {:closed true,
    :doc
      "A repository for a git source.\n\nProtobuf type `google.devtools.cloudbuild.v1.Dependency.GitSourceRepository`",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v1/Dependency.GitSourceRepository}
   [:map {:closed true}
    [:developerConnect
     {:optional true,
      :doc
        "The Developer Connect Git repository link formatted as\n`projects/*/locations/*/connections/*/gitRepositoryLink/*`\n\n`string developer_connect = 2 [(.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:url
     {:optional true,
      :doc "Location of the Git repository.\n\n`string url = 1;`"}
     [:string {:min 1, :gen/max 1}]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:developerConnect :url}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:developerConnect :url}))
                 1)))]])

(def DepCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/Dependency.DepCase} "EMPTY" "GIT_SOURCE"
   "GENERIC_ARTIFACT" "DEP_NOT_SET"])

(defn ^Dependency from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/Dependency arg :from-edn)
  (let [builder (Dependency/newBuilder)]
    (cond (contains? arg :empty) (.setEmpty builder (get arg :empty))
          (contains? arg :genericArtifact) (.setGenericArtifact
                                             builder
                                             (GenericArtifactDependency-from-edn
                                               (get arg :genericArtifact)))
          (contains? arg :gitSource)
            (.setGitSource builder
                           (GitSourceDependency-from-edn (get arg :gitSource))))
    (.build builder)))

(defn to-edn
  [^Dependency arg]
  (when arg
    (let [res (let [res (cond-> {})
                    res (case (.name (.getDepCase arg))
                          "EMPTY" (assoc res :empty (.getEmpty arg))
                          "GENERIC_ARTIFACT"
                            (assoc res
                              :genericArtifact (GenericArtifactDependency-to-edn
                                                 (.getGenericArtifact arg)))
                          "GIT_SOURCE" (assoc res
                                         :gitSource (GitSourceDependency-to-edn
                                                      (.getGitSource arg)))
                          res)]
                res)]
      (global/strict! :gcp.cloudbuild.v1/Dependency res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "A dependency that the Cloud Build worker will fetch before executing user\nsteps.\n\nProtobuf type `google.devtools.cloudbuild.v1.Dependency`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v1/Dependency}
   [:map {:closed true}
    [:empty
     {:optional true,
      :doc
        "If set to true disable all dependency fetching (ignoring the default\nsource as well).\n\n`bool empty = 1;`"}
     :boolean]
    [:genericArtifact
     {:optional true,
      :doc
        "Represents a generic artifact as a build dependency.\n\n`.google.devtools.cloudbuild.v1.Dependency.GenericArtifactDependency generic_artifact = 3;`"}
     [:ref :gcp.cloudbuild.v1/Dependency.GenericArtifactDependency]]
    [:gitSource
     {:optional true,
      :doc
        "Represents a git repository as a build dependency.\n\n`.google.devtools.cloudbuild.v1.Dependency.GitSourceDependency git_source = 2;`"}
     [:ref :gcp.cloudbuild.v1/Dependency.GitSourceDependency]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:genericArtifact :empty :gitSource}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:genericArtifact :empty :gitSource}))
                 1)))]])

(global/include-registry!
  "gcp.cloudbuild.v1.Dependency"
  {:gcp.cloudbuild.v1/Dependency schema,
   :gcp.cloudbuild.v1/Dependency.DepCase DepCase-schema,
   :gcp.cloudbuild.v1/Dependency.GenericArtifactDependency
     GenericArtifactDependency-schema,
   :gcp.cloudbuild.v1/Dependency.GitSourceDependency GitSourceDependency-schema,
   :gcp.cloudbuild.v1/Dependency.GitSourceRepository GitSourceRepository-schema,
   :gcp.cloudbuild.v1/Dependency.GitSourceRepository.RepotypeCase
     GitSourceRepository$RepotypeCase-schema})