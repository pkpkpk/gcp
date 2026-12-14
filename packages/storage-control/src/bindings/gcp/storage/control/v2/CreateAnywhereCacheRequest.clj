;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.CreateAnywhereCacheRequest
  {:doc
     "<pre>\nRequest message for CreateAnywhereCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.CreateAnywhereCacheRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.CreateAnywhereCacheRequest"
   :gcp.dev/certification
     {:base-seed 1797179923287
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797179923287 :standard 1797179923288 :stress 1797179923289}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T16:38:44.487805104Z"}}
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.AnywhereCache :as AnywhereCache])
  (:import [com.google.storage.control.v2 CreateAnywhereCacheRequest
            CreateAnywhereCacheRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateAnywhereCacheRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/CreateAnywhereCacheRequest
                  arg
                  :from-edn)
  (let [builder (CreateAnywhereCacheRequest/newBuilder)]
    (when (some? (get arg :anywhereCache))
      (.setAnywhereCache builder
                         (AnywhereCache/from-edn (get arg :anywhereCache))))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^CreateAnywhereCacheRequest arg]
  {:post [(global/strict! :gcp.storage.control.v2/CreateAnywhereCacheRequest
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:anywhereCache (AnywhereCache/to-edn (.getAnywhereCache arg)),
             :parent (.getParent arg)}
      (some->> (.getRequestId arg)
               (not= ""))
        (assoc :requestId (.getRequestId arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for CreateAnywhereCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.CreateAnywhereCacheRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/CreateAnywhereCacheRequest}
   [:anywhereCache
    {:getter-doc
       "<pre>\nRequired. Properties of the Anywhere Cache instance being created.\nThe parent bucket name is specified in the `parent` field. Server uses the\ndefault value of `ttl` or `admission_policy` if not specified in\nrequest.\n</pre>\n\n<code>\n.google.storage.control.v2.AnywhereCache anywhere_cache = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The anywhereCache.",
     :setter-doc
       "<pre>\nRequired. Properties of the Anywhere Cache instance being created.\nThe parent bucket name is specified in the `parent` field. Server uses the\ndefault value of `ttl` or `admission_policy` if not specified in\nrequest.\n</pre>\n\n<code>\n.google.storage.control.v2.AnywhereCache anywhere_cache = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.storage.control.v2/AnywhereCache]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The bucket to which this cache belongs.\nFormat: `projects/{project}/buckets/{bucket}`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The bucket to which this cache belongs.\nFormat: `projects/{project}/buckets/{bucket}`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n</pre>\n\n<code>\nstring request_id = 4 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n</pre>\n\n<code>\nstring request_id = 4 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.CreateAnywhereCacheRequest"
                          {:gcp.storage.control.v2/CreateAnywhereCacheRequest
                             schema})