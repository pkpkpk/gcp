;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ViewObjectFullContextRequest
  {:doc
     "<pre>\nRequest message for ViewObjectFullContext.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ViewObjectFullContextRequest}"
   :file-git-sha "6bf696fa2b83da2d7e006876286632b9079920d7"
   :fqcn "com.google.storage.control.v2.ViewObjectFullContextRequest"
   :gcp.dev/certification
     {:base-seed 1798637269451
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637269451 :standard 1798637269452 :stress 1798637269453}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:49.455542172Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 ViewObjectFullContextRequest
            ViewObjectFullContextRequest$Builder]))

(declare from-edn to-edn)

(defn ^ViewObjectFullContextRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/ViewObjectFullContextRequest
                  arg
                  :from-edn)
  (let [builder (ViewObjectFullContextRequest/newBuilder)]
    (when (some? (get arg :contextKey))
      (.setContextKey builder (get arg :contextKey)))
    (when (some? (get arg :generation))
      (.setGeneration builder (long (get arg :generation))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^ViewObjectFullContextRequest arg]
  (when arg
    (let [res (cond-> {:contextKey (.getContextKey arg), :name (.getName arg)}
                (.getGeneration arg) (assoc :generation (.getGeneration arg)))]
      (global/strict! :gcp.storage.control.v2/ViewObjectFullContextRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for ViewObjectFullContext.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ViewObjectFullContextRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ViewObjectFullContextRequest}
   [:contextKey
    {:getter-doc
       "<pre>\nRequired. The key of the object context to retrieve.\n</pre>\n\n<code>string context_key = 4 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The contextKey.",
     :setter-doc
       "<pre>\nRequired. The key of the object context to retrieve.\n</pre>\n\n<code>string context_key = 4 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The contextKey to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:generation
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If present, selects a specific revision of this object (as\nopposed to the latest version, the default).\n</pre>\n\n<code>int64 generation = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The generation.",
     :setter-doc
       "<pre>\nOptional. If present, selects a specific revision of this object (as\nopposed to the latest version, the default).\n</pre>\n\n<code>int64 generation = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The generation to set.\n@return This builder for chaining."}
    :i64]
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the object.\nFormat: `projects/{project}/buckets/{bucket}/objects/{object}`\n</pre>\n\n<code>\nstring name = 5 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the object.\nFormat: `projects/{project}/buckets/{bucket}/objects/{object}`\n</pre>\n\n<code>\nstring name = 5 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ViewObjectFullContextRequest"
                          {:gcp.storage.control.v2/ViewObjectFullContextRequest
                             schema})