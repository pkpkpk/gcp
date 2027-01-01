;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListFilesResponse
  {:doc
     "<pre>\nThe response from listing files.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListFilesResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListFilesResponse"
   :gcp.dev/certification
     {:base-seed 1798637253618
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637253618 :standard 1798637253619 :stress 1798637253620}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:33.645145631Z"}}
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
      "<pre>\nThe response from listing files.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListFilesResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListFilesResponse}
   [:files
    {:optional true,
     :getter-doc
       "<pre>\nThe files returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.File files = 1;</code>",
     :setter-doc
       "<pre>\nThe files returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.File files = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/File]]
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe token to retrieve the next page of files, or empty if there are no\nmore files to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nThe token to retrieve the next page of files, or empty if there are no\nmore files to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListFilesResponse"
                          {:gcp.artifact-registry.v1/ListFilesResponse schema})