;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.UpdateAnywhereCacheRequest
  {:doc
     "<pre>\nRequest message for UpdateAnywhereCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.UpdateAnywhereCacheRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.UpdateAnywhereCacheRequest"
   :gcp.dev/certification
     {:base-seed 1797180032871
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797180032871 :standard 1797180032872 :stress 1797180032873}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T16:40:34.083323738Z"}}
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.AnywhereCache :as AnywhereCache])
  (:import [com.google.storage.control.v2 UpdateAnywhereCacheRequest
            UpdateAnywhereCacheRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdateAnywhereCacheRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/UpdateAnywhereCacheRequest
                  arg
                  :from-edn)
  (let [builder (UpdateAnywhereCacheRequest/newBuilder)]
    (when (some? (get arg :anywhereCache))
      (.setAnywhereCache builder
                         (AnywhereCache/from-edn (get arg :anywhereCache))))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^UpdateAnywhereCacheRequest arg]
  {:post [(global/strict! :gcp.storage.control.v2/UpdateAnywhereCacheRequest
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:anywhereCache (AnywhereCache/to-edn (.getAnywhereCache arg))}
      (some->> (.getRequestId arg)
               (not= ""))
        (assoc :requestId (.getRequestId arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for UpdateAnywhereCache.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.UpdateAnywhereCacheRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/UpdateAnywhereCacheRequest}
   [:anywhereCache
    {:getter-doc
       "<pre>\nRequired. The Anywhere Cache instance to be updated.\n</pre>\n\n<code>\n.google.storage.control.v2.AnywhereCache anywhere_cache = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The anywhereCache.",
     :setter-doc
       "<pre>\nRequired. The Anywhere Cache instance to be updated.\n</pre>\n\n<code>\n.google.storage.control.v2.AnywhereCache anywhere_cache = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.storage.control.v2/AnywhereCache]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.UpdateAnywhereCacheRequest"
                          {:gcp.storage.control.v2/UpdateAnywhereCacheRequest
                             schema})