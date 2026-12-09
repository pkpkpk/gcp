(ns gcp.build.global
  (:require
   [clojure.java.io :as io]
   [clojure.string :as string]
   [clojure.tools.build.api :as b]
   [gcp.build.util :as util]
   [gcp.dev.packages.definitions :as defs]
   [gcp.dev.packages.git :as git]
   [gcp.dev.util :as dev-util])
  (:import
   (java.time Instant ZoneOffset)
   (java.time.format DateTimeFormatter)))

(def lib (:lib defs/global))
(def package-root (:package-root defs/global))
(def src-root (:src-root defs/global))
(def state-file (io/file (:state-root defs/global) "deployment.edn"))

(defn current-state []
  (if (.exists state-file)
    (read-string (slurp state-file))
    {}))

(defn write-state!
  "Persists gcp.global deployment state after a successful deploy."
  [hash version]
  (io/make-parents state-file)
  (spit state-file (pr-str {:hash hash
                            :version version})))

(defn- current-hash []
  (util/hash-dir [src-root (io/file package-root "deps.edn")]))

(defn needs-deploy? []
  (let [state (current-state)
        new-hash (current-hash)]
    (not= (:hash state) new-hash)))

(def ^:private version-formatter
  (-> (DateTimeFormatter/ofPattern "yyyy.MM.dd.HHmmss")
      (.withZone ZoneOffset/UTC)))

(defn next-version
  "Returns a deterministic UTC version string derived from the latest git commit
   touching packages/global (falling back to current UTC time if uncommitted)."
  []
  (let [repo-root (dev-util/get-gcp-repo-root)
        rel-path (dev-util/relative-path repo-root package-root)
        epoch-str (try
                    (string/trim (or (git/run-git repo-root "log" "-1" "--format=%ct" "--" rel-path) ""))
                    (catch Throwable _ ""))
        instant (if (and (seq epoch-str) (re-matches #"\d+" epoch-str))
                  (Instant/ofEpochSecond (parse-long epoch-str))
                  (Instant/now))]
    (.format version-formatter instant)))

(defn status
  "Returns read-only deployment status and version preview for gcp.global."
  []
  (let [state (current-state)
        new-hash (current-hash)
        repo-root (dev-util/get-gcp-repo-root)
        rel-path (dev-util/relative-path repo-root package-root)
        is-dirty? (git/dirty? repo-root rel-path)
        deploy? (or is-dirty? (not= (:hash state) new-hash))
        current-version (:version state)
        next-ver (when deploy?
                   (if is-dirty?
                     (str (or current-version (next-version)) "-DIRTY")
                     (next-version)))]
    (cond-> {:package (:name defs/global)
             :lib lib
             :needs-deploy? deploy?
             :dirty? is-dirty?
             :hash new-hash}
      current-version (assoc :current-version current-version)
      next-ver (assoc :next-version next-ver))))

(defn pom [version]
  (let [basis (b/create-basis {:project (.getPath (io/file package-root "deps.edn"))})
        target-root (.getPath (io/file package-root "target"))
        clean-version (string/replace version #"-SNAPSHOT$" "")]
    {:src-dirs    [(.getPath src-root)]
     :lib         lib
     :version     version
     :basis       basis
     :target-root target-root
     :pom-data    (util/pom-template {:version     version
                                      :description (:description defs/global)
                                      :url         "https://github.com/pkpkpk/gcp"
                                      :tag         (str (name (:name defs/global)) "-" clean-version)})}))

(defn build-result
  "Jars and locally installs gcp.global when needed without mutating deployment.edn.
   Returns build metadata (including :pom when built) so callers can persist state
   after remote deploy succeeds."
  ([]
   (build-result false))
  ([snapshot?]
   (let [new-hash (current-hash)
         state (current-state)
         repo-root (dev-util/get-gcp-repo-root)
         rel-path (dev-util/relative-path repo-root package-root)
         is-dirty? (git/dirty? repo-root rel-path)
         needs-deploy? (or is-dirty? (not= (:hash state) new-hash))
         version (cond
                   is-dirty? (str (or (:version state) (next-version)) "-DIRTY")
                   needs-deploy? (next-version)
                   :else (or (:version state) (next-version)))
         published-version (cond-> version
                             snapshot? (str "-SNAPSHOT"))
         base {:package "gcp.global"
               :version version
               :published-version published-version
               :needs-deploy? needs-deploy?
               :dirty? is-dirty?
               :hash new-hash}]
     (if (or needs-deploy? snapshot?)
       (let [p (pom published-version)]
         (if is-dirty?
           (println "Building DIRTY global package version:" published-version "(state will not be updated)")
           (println "Building global package version:" published-version))
         (util/jar p)
         (util/install-local p)
         (assoc base :pom p))
       (do
         (println "Global package up to date:" published-version)
         base)))))

(defn build
  ([]
   (build false))
  ([snapshot?]
   (:published-version (build-result snapshot?))))

(comment
  (current-hash)
  (needs-deploy?)
  (build))
