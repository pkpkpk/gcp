;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListDockerImagesRequest
  {:doc
     "<pre>\nThe request to list docker images.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListDockerImagesRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListDockerImagesRequest"
   :gcp.dev/certification
     {:base-seed 1798637252625
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637252625 :standard 1798637252626 :stress 1798637252627}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:32.628975011Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListDockerImagesRequest
            ListDockerImagesRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListDockerImagesRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListDockerImagesRequest
                  arg
                  :from-edn)
  (let [builder (ListDockerImagesRequest/newBuilder)]
    (when (some? (get arg :orderBy)) (.setOrderBy builder (get arg :orderBy)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListDockerImagesRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (some->> (.getOrderBy arg)
                         (not= ""))
                  (assoc :orderBy (.getOrderBy arg))
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.artifact-registry.v1/ListDockerImagesRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to list docker images.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListDockerImagesRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListDockerImagesRequest}
   [:orderBy
    {:optional true,
     :getter-doc
       "<pre>\nThe field to order the results by.\n</pre>\n\n<code>string order_by = 4;</code>\n\n@return The orderBy.",
     :setter-doc
       "<pre>\nThe field to order the results by.\n</pre>\n\n<code>string order_by = 4;</code>\n\n@param value The orderBy to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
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
       "<pre>\nRequired. The name of the parent resource whose docker images will be\nlisted.\n</pre>\n\n<code>string parent = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The name of the parent resource whose docker images will be\nlisted.\n</pre>\n\n<code>string parent = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListDockerImagesRequest"
                          {:gcp.artifact-registry.v1/ListDockerImagesRequest
                             schema})