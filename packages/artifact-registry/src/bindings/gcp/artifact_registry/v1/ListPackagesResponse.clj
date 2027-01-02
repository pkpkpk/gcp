;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListPackagesResponse
  {:doc
     "The response from listing packages.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListPackagesResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListPackagesResponse"
   :gcp.dev/certification
     {:base-seed 1798842801440
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842801440 :standard 1798842801441 :stress 1798842801442}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:21.450601242Z"}}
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
      "The response from listing packages.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListPackagesResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListPackagesResponse}
   [:nextPageToken
    {:optional true,
     :doc
       "The token to retrieve the next page of packages, or empty if there are no\nmore packages to return.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:packages
    {:optional true,
     :doc
       "The packages returned.\n\n`repeated .google.devtools.artifactregistry.v1.Package packages = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Package]]])

(global/include-registry! "gcp.artifact-registry.v1.ListPackagesResponse"
                          {:gcp.artifact-registry.v1/ListPackagesResponse
                             schema})