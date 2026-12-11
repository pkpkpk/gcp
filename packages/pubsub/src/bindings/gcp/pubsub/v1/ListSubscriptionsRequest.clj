;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ListSubscriptionsRequest
  {:doc
     "<pre>\nRequest for the `ListSubscriptions` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ListSubscriptionsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ListSubscriptionsRequest"
   :gcp.dev/certification
     {:base-seed 1796999173123
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1796999173123 :standard 1796999173124 :stress 1796999173125}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T14:26:13.871660352Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 ListSubscriptionsRequest
            ListSubscriptionsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListSubscriptionsRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ListSubscriptionsRequest arg :from-edn)
  (let [builder (ListSubscriptionsRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^ListSubscriptionsRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/ListSubscriptionsRequest % :to-edn)]}
  (when arg
    (cond-> {:project (.getProject arg)}
      (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
      (some->> (.getPageToken arg)
               (not= ""))
        (assoc :pageToken (.getPageToken arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the `ListSubscriptions` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ListSubscriptionsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ListSubscriptionsRequest}
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Maximum number of subscriptions to return.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nOptional. Maximum number of subscriptions to return.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The value returned by the last `ListSubscriptionsResponse`;\nindicates that this is a continuation of a prior `ListSubscriptions` call,\nand that the system should return the next page of data.\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nOptional. The value returned by the last `ListSubscriptionsResponse`;\nindicates that this is a continuation of a prior `ListSubscriptions` call,\nand that the system should return the next page of data.\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:project
    {:getter-doc
       "<pre>\nRequired. The name of the project in which to list subscriptions.\nFormat is `projects/{project-id}`.\n</pre>\n\n<code>\nstring project = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The project.",
     :setter-doc
       "<pre>\nRequired. The name of the project in which to list subscriptions.\nFormat is `projects/{project-id}`.\n</pre>\n\n<code>\nstring project = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The project to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.ListSubscriptionsRequest"
                          {:gcp.pubsub.v1/ListSubscriptionsRequest schema})