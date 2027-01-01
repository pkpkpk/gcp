;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListPackagesResponse
  {:doc
     "<pre>\nThe response from listing packages.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListPackagesResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListPackagesResponse"
   :gcp.dev/certification
     {:base-seed 1798637252341
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637252341 :standard 1798637252342 :stress 1798637252343}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:32.352040106Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.artifact-registry.v1.Package :as Package]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListPackagesResponse
            ListPackagesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListPackagesResponse from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListPackagesResponse arg :from-edn)
  (let [builder (ListPackagesResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :packages))
      (.addAllPackages builder (mapv Package/from-edn (get arg :packages))))
    (.build builder)))

(defn to-edn
  [^ListPackagesResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getPackagesList arg)) (assoc :packages
                                               (mapv Package/to-edn
                                                 (.getPackagesList arg))))]
      (global/strict! :gcp.artifact-registry.v1/ListPackagesResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe response from listing packages.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListPackagesResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListPackagesResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe token to retrieve the next page of packages, or empty if there are no\nmore packages to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nThe token to retrieve the next page of packages, or empty if there are no\nmore packages to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:packages
    {:optional true,
     :getter-doc
       "<pre>\nThe packages returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.Package packages = 1;</code>",
     :setter-doc
       "<pre>\nThe packages returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.Package packages = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Package]]])

(global/include-registry! "gcp.artifact-registry.v1.ListPackagesResponse"
                          {:gcp.artifact-registry.v1/ListPackagesResponse
                             schema})