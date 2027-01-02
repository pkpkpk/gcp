(ns gcp.build
  (:require
   [clojure.java.io :as io]
   [gcp.build.core :as core]
   [gcp.build.global :as global]
   [gcp.build.readme :as readme]
   [gcp.build.release :as release]
   [gcp.dev.packages.all]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.changelog :as changelog]
   [gcp.dev.pkg.registry :as reg]))

(def ^:private default-excluded-packages
  #{:vertexai :monitoring})

(defn- support-package-keys
  []
  (into #{} (mapcat :support-packages (vals (p/packages)))))

(defn releasable-package-keys
  "Returns a sorted vector of release-eligible package keys, excluding support
   packages, deprecated/stub packages (:vertexai, :monitoring), and WIP packages
   marked {:releasable? false} (e.g. :compute, :agentplatform)."
  []
  (let [excluded (into default-excluded-packages (support-package-keys))]
    (->> (p/packages)
         (keep (fn [[pkg-key pkg]]
                 (when (and (not (contains? excluded pkg-key))
                            (not (false? (:releasable? pkg)))
                            (:lib pkg)
                            (:googleapis/mvn-org pkg)
                            (:googleapis/mvn-artifact pkg)
                            (.exists (io/file (:package-root pkg) "deps.edn")))
                   pkg-key)))
         sort
         vec)))

(defn global []
  (global/build))

(defn release-status
  "Returns read-only release status for one package (by key or map), or across
   all non-support active wrapper packages when called with no arguments."
  ([]
   (let [gst      (global/status)
         gver     (or (:next-version gst) (:current-version gst))
         cl-st    (changelog/changelog-status reg/global gver)
         g-out    (cond-> (assoc gst :changelog-ready? (:ready? cl-st))
                    (not (:ready? cl-st)) (assoc :changelog cl-st))
         excluded (into default-excluded-packages (support-package-keys))]
     {:global            g-out
      :root-readme-fresh? (not (readme/root-readme-stale?))
      :releasable-keys   (releasable-package-keys)
      :packages          (into (sorted-map)
                               (keep (fn [[pkg-key pkg]]
                                       (when (and (not (contains? excluded pkg-key))
                                                  (:lib pkg)
                                                  (:googleapis/mvn-org pkg)
                                                  (:googleapis/mvn-artifact pkg)
                                                  (.exists (io/file (:package-root pkg) "deps.edn")))
                                         [pkg-key (core/release-status pkg)])))
                               (p/packages))}))
  ([pkg-like]
   (core/release-status (p/as-pkg pkg-like))))

(defn release!
  "Releases one package or a collection of packages (by key or package map)
   to Clojars after running pre-release verification."
  [pkg-or-pkgs & {:keys [snapshot? skip-verify? require-cloud? require-judge? require-arity-fuzz? skip-changelog? skip-readme? allow-breaking-contracts? allow-unreleasable?]}]
  (let [pkgs (if (or (sequential? pkg-or-pkgs) (set? pkg-or-pkgs))
               (mapv p/as-pkg pkg-or-pkgs)
               [(p/as-pkg pkg-or-pkgs)])]
    (release/release-many pkgs
                          :snapshot?                 snapshot?
                          :skip-verify?              skip-verify?
                          :require-cloud?            require-cloud?
                          :require-judge?            require-judge?
                          :require-arity-fuzz?       require-arity-fuzz?
                          :skip-changelog?           skip-changelog?
                          :skip-readme?              skip-readme?
                          :allow-breaking-contracts? allow-breaking-contracts?
                          :allow-unreleasable?       allow-unreleasable?)))

(defn release-all!
  "Releases gcp.global and all release-eligible wrapper packages (excluding
   :releasable? false WIP packages such as :compute and :agentplatform)."
  [& opts]
  (apply release! (releasable-package-keys) opts))

(defn release-bigquery []
  (release! :bigquery))

(defn release-storage []
  (release! :storage))

(defn release-vertexai []
  (release! :vertexai))

(defn release-pubsub []
  (release! :pubsub))



#_(do (require :reload 'gcp.build) (in-ns 'gcp.build))