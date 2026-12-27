;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListPythonPackagesRequest
  {:doc
     "<pre>\nThe request to list python packages.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListPythonPackagesRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListPythonPackagesRequest"
   :gcp.dev/certification
     {:base-seed 1798404222030
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404222030 :standard 1798404222031 :stress 1798404222032}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:43:43.361695089Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListPythonPackagesRequest
            ListPythonPackagesRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListPythonPackagesRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListPythonPackagesRequest
                  arg
                  :from-edn)
  (let [builder (ListPythonPackagesRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListPythonPackagesRequest arg]
  {:post [(global/strict! :gcp.artifact-registry.v1/ListPythonPackagesRequest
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
      "<pre>\nThe request to list python packages.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListPythonPackagesRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListPythonPackagesRequest}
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
       "<pre>\nRequired. The name of the parent resource whose python packages will be\nlisted.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The name of the parent resource whose python packages will be\nlisted.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListPythonPackagesRequest"
                          {:gcp.artifact-registry.v1/ListPythonPackagesRequest
                             schema})