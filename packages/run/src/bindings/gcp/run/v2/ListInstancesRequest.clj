;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ListInstancesRequest
  {:doc
     "<pre>\nRequest message for retrieving a list of Instances.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ListInstancesRequest}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.ListInstancesRequest"
   :gcp.dev/certification
     {:base-seed 1798408492209
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408492209 :standard 1798408492210 :stress 1798408492211}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:54:54.895449835Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 ListInstancesRequest
            ListInstancesRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListInstancesRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/ListInstancesRequest arg :from-edn)
  (let [builder (ListInstancesRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :showDeleted))
      (.setShowDeleted builder (get arg :showDeleted)))
    (.build builder)))

(defn to-edn
  [^ListInstancesRequest arg]
  {:post [(global/strict! :gcp.run.v2/ListInstancesRequest % :to-edn)]}
  (when arg
    (cond-> {:parent (.getParent arg)}
      (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
      (some->> (.getPageToken arg)
               (not= ""))
        (assoc :pageToken (.getPageToken arg))
      (.getShowDeleted arg) (assoc :showDeleted (.getShowDeleted arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for retrieving a list of Instances.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ListInstancesRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ListInstancesRequest}
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Maximum number of Instances to return in this call.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nOptional. Maximum number of Instances to return in this call.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A page token received from a previous call to ListInstances.\nAll other parameters must match.\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nOptional. A page token received from a previous call to ListInstances.\nAll other parameters must match.\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The location and project to list resources on.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The location and project to list resources on.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:showDeleted
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If true, returns deleted (but unexpired) resources along with\nactive ones.\n</pre>\n\n<code>bool show_deleted = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The showDeleted.",
     :setter-doc
       "<pre>\nOptional. If true, returns deleted (but unexpired) resources along with\nactive ones.\n</pre>\n\n<code>bool show_deleted = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The showDeleted to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.run.v2.ListInstancesRequest"
                          {:gcp.run.v2/ListInstancesRequest schema})