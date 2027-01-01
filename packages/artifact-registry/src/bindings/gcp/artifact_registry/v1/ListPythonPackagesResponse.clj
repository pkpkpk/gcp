;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListPythonPackagesResponse
  {:doc
     "<pre>\nThe response from listing python packages.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListPythonPackagesResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListPythonPackagesResponse"
   :gcp.dev/certification
     {:base-seed 1798637253300
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637253300 :standard 1798637253301 :stress 1798637253302}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:33.308939109Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.artifact-registry.v1.PythonPackage :as PythonPackage]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListPythonPackagesResponse
            ListPythonPackagesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListPythonPackagesResponse from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListPythonPackagesResponse
                  arg
                  :from-edn)
  (let [builder (ListPythonPackagesResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :pythonPackages))
      (.addAllPythonPackages builder
                             (mapv PythonPackage/from-edn
                               (get arg :pythonPackages))))
    (.build builder)))

(defn to-edn
  [^ListPythonPackagesResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getPythonPackagesList arg))
                  (assoc :pythonPackages
                    (mapv PythonPackage/to-edn (.getPythonPackagesList arg))))]
      (global/strict! :gcp.artifact-registry.v1/ListPythonPackagesResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe response from listing python packages.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListPythonPackagesResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListPythonPackagesResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe token to retrieve the next page of artifacts, or empty if there are no\nmore artifacts to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nThe token to retrieve the next page of artifacts, or empty if there are no\nmore artifacts to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pythonPackages
    {:optional true,
     :getter-doc
       "<pre>\nThe python packages returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.PythonPackage python_packages = 1;</code>",
     :setter-doc
       "<pre>\nThe python packages returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.PythonPackage python_packages = 1;</code>"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.artifact-registry.v1/PythonPackage]]])

(global/include-registry! "gcp.artifact-registry.v1.ListPythonPackagesResponse"
                          {:gcp.artifact-registry.v1/ListPythonPackagesResponse
                             schema})