;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListVersionsResponse
  {:doc
     "The response from listing versions.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListVersionsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListVersionsResponse"
   :gcp.dev/certification
     {:base-seed 1798842802323
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842802323 :standard 1798842802324 :stress 1798842802325}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:22.362039004Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.artifact-registry.v1.Version :as Version]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListVersionsResponse
            ListVersionsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListVersionsResponse from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListVersionsResponse arg :from-edn)
  (let [builder (ListVersionsResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :versions))
      (.addAllVersions builder (mapv Version/from-edn (get arg :versions))))
    (.build builder)))

(defn to-edn
  [^ListVersionsResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getVersionsList arg)) (assoc :versions
                                               (mapv Version/to-edn
                                                 (.getVersionsList arg))))]
      (global/strict! :gcp.artifact-registry.v1/ListVersionsResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The response from listing versions.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListVersionsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListVersionsResponse}
   [:nextPageToken
    {:optional true,
     :doc
       "The token to retrieve the next page of versions, or empty if there are no\nmore versions to return.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:versions
    {:optional true,
     :doc
       "The versions returned.\n\n`repeated .google.devtools.artifactregistry.v1.Version versions = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Version]]])

(global/include-registry! "gcp.artifact-registry.v1.ListVersionsResponse"
                          {:gcp.artifact-registry.v1/ListVersionsResponse
                             schema})