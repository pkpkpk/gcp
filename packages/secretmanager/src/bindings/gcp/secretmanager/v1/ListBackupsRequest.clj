;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.ListBackupsRequest
  {:doc
     "<pre>\nRequest message for\n[SecretOperationsService.ListBackups][google.cloud.secretmanager.v1.SecretOperationsService.ListBackups].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.ListBackupsRequest}"
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.ListBackupsRequest"
   :gcp.dev/certification
     {:base-seed 1798637267117
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637267117 :standard 1798637267118 :stress 1798637267119}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:47.121789845Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 ListBackupsRequest
            ListBackupsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListBackupsRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/ListBackupsRequest arg :from-edn)
  (let [builder (ListBackupsRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :orderBy)) (.setOrderBy builder (get arg :orderBy)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListBackupsRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (some->> (.getFilter arg)
                         (not= ""))
                  (assoc :filter (.getFilter arg))
                (some->> (.getOrderBy arg)
                         (not= ""))
                  (assoc :orderBy (.getOrderBy arg))
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.secretmanager.v1/ListBackupsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[SecretOperationsService.ListBackups][google.cloud.secretmanager.v1.SecretOperationsService.ListBackups].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.ListBackupsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/ListBackupsRequest}
   [:filter
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Filter expression to restrict the returned\n[Backups][google.cloud.secretmanager.v1.Backup].\n</pre>\n\n<code>string filter = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The filter.",
     :setter-doc
       "<pre>\nOptional. Filter expression to restrict the returned\n[Backups][google.cloud.secretmanager.v1.Backup].\n</pre>\n\n<code>string filter = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The filter to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:orderBy
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Field specification for sorting the results in the response.\n</pre>\n\n<code>string order_by = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The orderBy.",
     :setter-doc
       "<pre>\nOptional. Field specification for sorting the results in the response.\n</pre>\n\n<code>string order_by = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The orderBy to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Maximum number of backups to return. The service may return fewer\nthan this value. If unspecified, at most 50 backups will be returned. The\nmaximum value is 1000; values above 1000 will be coerced to 1000.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nOptional. Maximum number of backups to return. The service may return fewer\nthan this value. If unspecified, at most 50 backups will be returned. The\nmaximum value is 1000; values above 1000 will be coerced to 1000.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A token identifying a page of results the server should return.\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nOptional. A token identifying a page of results the server should return.\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The resource name of the location associated with the\n[Backups][google.cloud.secretmanager.v1.Backup], in the format\n`projects/{project}/locations/{location}`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The resource name of the location associated with the\n[Backups][google.cloud.secretmanager.v1.Backup], in the format\n`projects/{project}/locations/{location}`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.ListBackupsRequest"
                          {:gcp.secretmanager.v1/ListBackupsRequest schema})