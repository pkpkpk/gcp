;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListFilesResponse
  {:doc
     "The response from listing files.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListFilesResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListFilesResponse"
   :gcp.dev/certification
     {:base-seed 1798842802958
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842802958 :standard 1798842802959 :stress 1798842802960}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:22.987992044Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.artifact-registry.v1.File :as File]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListFilesResponse
            ListFilesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListFilesResponse from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListFilesResponse arg :from-edn)
  (let [builder (ListFilesResponse/newBuilder)]
    (when (seq (get arg :files))
      (.addAllFiles builder (mapv File/from-edn (get arg :files))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^ListFilesResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getFilesList arg))
                  (assoc :files (mapv File/to-edn (.getFilesList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict! :gcp.artifact-registry.v1/ListFilesResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The response from listing files.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListFilesResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListFilesResponse}
   [:files
    {:optional true,
     :doc
       "The files returned.\n\n`repeated .google.devtools.artifactregistry.v1.File files = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/File]]
   [:nextPageToken
    {:optional true,
     :doc
       "The token to retrieve the next page of files, or empty if there are no\nmore files to return.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListFilesResponse"
                          {:gcp.artifact-registry.v1/ListFilesResponse schema})