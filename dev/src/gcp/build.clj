(ns gcp.build
  (:require
   [clojure.java.io :as io]
   [gcp.build.core :as core]
   [gcp.build.global :as global]
   [gcp.build.release :as release]
   [gcp.dev.packages :as p]
   [gcp.dev.packages.definitions :as defs]))

(defn global []
  (global/build))

(defn release-status
  "Returns read-only release status for one package (by key or map), or across
   all registered wrapper packages with deps.edn when called with no arguments."
  ([]
   {:global (global/status)
    :packages (into (sorted-map)
                    (keep (fn [[pkg-key pkg]]
                            (when (and (:lib pkg)
                                       (:googleapis/mvn-org pkg)
                                       (:googleapis/mvn-artifact pkg)
                                       (.exists (io/file (:package-root pkg) "deps.edn")))
                              [pkg-key (core/release-status pkg)])))
                    (p/packages))})
  ([pkg-like]
   (core/release-status (p/as-pkg pkg-like))))

(defn release!
  "Releases one package or a collection of packages (by key or package map)
   to Clojars after running pre-release verification."
  [pkg-or-pkgs & {:keys [snapshot? skip-verify?]}]
  (let [pkgs (if (or (sequential? pkg-or-pkgs) (set? pkg-or-pkgs))
               (mapv p/as-pkg pkg-or-pkgs)
               [(p/as-pkg pkg-or-pkgs)])]
    (release/release-many pkgs :snapshot? snapshot? :skip-verify? skip-verify?)))

(defn release-bigquery []
  (release! defs/bigquery))

(defn release-storage []
  (release! defs/storage))

(defn release-vertexai []
  (release! defs/vertexai))

(defn release-pubsub []
  (release! defs/pubsub))



#_(do (require :reload 'gcp.build) (in-ns 'gcp.build))