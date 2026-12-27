;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListMavenArtifactsRequest
  {:doc
     "<pre>\nThe request to list maven artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListMavenArtifactsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListMavenArtifactsRequest"
   :gcp.dev/certification
     {:base-seed 1798404273737
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404273737 :standard 1798404273738 :stress 1798404273739}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:44:35.398801691Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListMavenArtifactsRequest
            ListMavenArtifactsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListMavenArtifactsRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListMavenArtifactsRequest
                  arg
                  :from-edn)
  (let [builder (ListMavenArtifactsRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListMavenArtifactsRequest arg]
  {:post [(global/strict! :gcp.artifact-registry.v1/ListMavenArtifactsRequest
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:parent (.getParent arg)}
      (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
      (some->> (.getPageToken arg)
               (not= ""))
        (assoc :pageToken (.getPageToken arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to list maven artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListMavenArtifactsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListMavenArtifactsRequest}
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nThe maximum number of artifacts to return. Maximum page size is 1,000.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nThe maximum number of artifacts to return. Maximum page size is 1,000.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe next_page_token value returned from a previous list request, if any.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nThe next_page_token value returned from a previous list request, if any.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The name of the parent resource whose maven artifacts will be\nlisted.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The name of the parent resource whose maven artifacts will be\nlisted.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListMavenArtifactsRequest"
                          {:gcp.artifact-registry.v1/ListMavenArtifactsRequest
                             schema})