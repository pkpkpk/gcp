;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListNpmPackagesResponse
  {:doc
     "<pre>\nThe response from listing npm packages.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListNpmPackagesResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListNpmPackagesResponse"
   :gcp.dev/certification
     {:base-seed 1798637250406
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637250406 :standard 1798637250407 :stress 1798637250408}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:30.418312418Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.artifact-registry.v1.NpmPackage :as NpmPackage]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListNpmPackagesResponse
            ListNpmPackagesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListNpmPackagesResponse from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListNpmPackagesResponse
                  arg
                  :from-edn)
  (let [builder (ListNpmPackagesResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :npmPackages))
      (.addAllNpmPackages builder
                          (mapv NpmPackage/from-edn (get arg :npmPackages))))
    (.build builder)))

(defn to-edn
  [^ListNpmPackagesResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getNpmPackagesList arg))
                  (assoc :npmPackages
                    (mapv NpmPackage/to-edn (.getNpmPackagesList arg))))]
      (global/strict! :gcp.artifact-registry.v1/ListNpmPackagesResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe response from listing npm packages.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListNpmPackagesResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListNpmPackagesResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe token to retrieve the next page of artifacts, or empty if there are no\nmore artifacts to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nThe token to retrieve the next page of artifacts, or empty if there are no\nmore artifacts to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:npmPackages
    {:optional true,
     :getter-doc
       "<pre>\nThe npm packages returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.NpmPackage npm_packages = 1;</code>",
     :setter-doc
       "<pre>\nThe npm packages returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.NpmPackage npm_packages = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/NpmPackage]]])

(global/include-registry! "gcp.artifact-registry.v1.ListNpmPackagesResponse"
                          {:gcp.artifact-registry.v1/ListNpmPackagesResponse
                             schema})