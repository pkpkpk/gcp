;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListMavenArtifactsResponse
  {:doc
     "<pre>\nThe response from listing maven artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListMavenArtifactsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListMavenArtifactsResponse"
   :gcp.dev/certification
     {:base-seed 1798404310948
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404310948 :standard 1798404310949 :stress 1798404310950}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:45:12.337360478Z"}}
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
  {:post [(global/strict! :gcp.artifact-registry.v1/ListMavenArtifactsResponse
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getMavenArtifactsList arg)) (assoc :mavenArtifacts
                                           (mapv MavenArtifact/to-edn
                                             (.getMavenArtifactsList arg)))
      (some->> (.getNextPageToken arg)
               (not= ""))
        (assoc :nextPageToken (.getNextPageToken arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe response from listing maven artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListMavenArtifactsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListMavenArtifactsResponse}
   [:mavenArtifacts
    {:optional true,
     :getter-doc
       "<pre>\nThe maven artifacts returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.MavenArtifact maven_artifacts = 1;</code>",
     :setter-doc
       "<pre>\nThe maven artifacts returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.MavenArtifact maven_artifacts = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/MavenArtifact]]
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe token to retrieve the next page of artifacts, or empty if there are no\nmore artifacts to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nThe token to retrieve the next page of artifacts, or empty if there are no\nmore artifacts to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListMavenArtifactsResponse"
                          {:gcp.artifact-registry.v1/ListMavenArtifactsResponse
                             schema})