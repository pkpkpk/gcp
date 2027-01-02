;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListDockerImagesResponse
  {:doc
     "The response from listing docker images.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListDockerImagesResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListDockerImagesResponse"
   :gcp.dev/certification
     {:base-seed 1798842798051
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842798051 :standard 1798842798052 :stress 1798842798053}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:18.076439112Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.artifact-registry.v1.DockerImage :as DockerImage]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListDockerImagesResponse
            ListDockerImagesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListDockerImagesResponse from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListDockerImagesResponse
                  arg
                  :from-edn)
  (let [builder (ListDockerImagesResponse/newBuilder)]
    (when (seq (get arg :dockerImages))
      (.addAllDockerImages builder
                           (mapv DockerImage/from-edn (get arg :dockerImages))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^ListDockerImagesResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getDockerImagesList arg))
                  (assoc :dockerImages
                    (mapv DockerImage/to-edn (.getDockerImagesList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict! :gcp.artifact-registry.v1/ListDockerImagesResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The response from listing docker images.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListDockerImagesResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListDockerImagesResponse}
   [:dockerImages
    {:optional true,
     :doc
       "The docker images returned.\n\n`repeated .google.devtools.artifactregistry.v1.DockerImage docker_images = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/DockerImage]]
   [:nextPageToken
    {:optional true,
     :doc
       "The token to retrieve the next page of artifacts, or empty if there are no\nmore artifacts to return.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListDockerImagesResponse"
                          {:gcp.artifact-registry.v1/ListDockerImagesResponse
                             schema})