;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListVersionsResponse
  {:doc
     "<pre>\nThe response from listing versions.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListVersionsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListVersionsResponse"
   :gcp.dev/certification
     {:base-seed 1798404331187
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404331187 :standard 1798404331188 :stress 1798404331189}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:45:32.643896534Z"}}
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
  {:post [(global/strict! :gcp.artifact-registry.v1/ListVersionsResponse
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getNextPageToken arg)
               (not= ""))
        (assoc :nextPageToken (.getNextPageToken arg))
      (seq (.getVersionsList arg))
        (assoc :versions (mapv Version/to-edn (.getVersionsList arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe response from listing versions.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListVersionsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListVersionsResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe token to retrieve the next page of versions, or empty if there are no\nmore versions to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nThe token to retrieve the next page of versions, or empty if there are no\nmore versions to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:versions
    {:optional true,
     :getter-doc
       "<pre>\nThe versions returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.Version versions = 1;</code>",
     :setter-doc
       "<pre>\nThe versions returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.Version versions = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Version]]])

(global/include-registry! "gcp.artifact-registry.v1.ListVersionsResponse"
                          {:gcp.artifact-registry.v1/ListVersionsResponse
                             schema})