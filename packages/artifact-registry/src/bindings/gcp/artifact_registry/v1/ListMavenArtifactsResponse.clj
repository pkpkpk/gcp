;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListMavenArtifactsResponse
  {:doc
     "The response from listing maven artifacts.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListMavenArtifactsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListMavenArtifactsResponse"
   :gcp.dev/certification
     {:base-seed 1798842801676
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842801676 :standard 1798842801677 :stress 1798842801678}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:21.685752341Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.artifact-registry.v1.MavenArtifact :as MavenArtifact]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListMavenArtifactsResponse
            ListMavenArtifactsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListMavenArtifactsResponse from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListMavenArtifactsResponse
                  arg
                  :from-edn)
  (let [builder (ListMavenArtifactsResponse/newBuilder)]
    (when (seq (get arg :mavenArtifacts))
      (.addAllMavenArtifacts builder
                             (mapv MavenArtifact/from-edn
                               (get arg :mavenArtifacts))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^ListMavenArtifactsResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getMavenArtifactsList arg))
                  (assoc :mavenArtifacts
                    (mapv MavenArtifact/to-edn (.getMavenArtifactsList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict! :gcp.artifact-registry.v1/ListMavenArtifactsResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The response from listing maven artifacts.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListMavenArtifactsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListMavenArtifactsResponse}
   [:mavenArtifacts
    {:optional true,
     :doc
       "The maven artifacts returned.\n\n`repeated .google.devtools.artifactregistry.v1.MavenArtifact maven_artifacts = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/MavenArtifact]]
   [:nextPageToken
    {:optional true,
     :doc
       "The token to retrieve the next page of artifacts, or empty if there are no\nmore artifacts to return.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListMavenArtifactsResponse"
                          {:gcp.artifact-registry.v1/ListMavenArtifactsResponse
                             schema})