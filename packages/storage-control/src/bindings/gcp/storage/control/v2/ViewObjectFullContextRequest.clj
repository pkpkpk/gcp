;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ViewObjectFullContextRequest
  {:doc
     "Request message for ViewObjectFullContext.\n\nProtobuf type `google.storage.control.v2.ViewObjectFullContextRequest`"
   :file-git-sha "6bf696fa2b83da2d7e006876286632b9079920d7"
   :fqcn "com.google.storage.control.v2.ViewObjectFullContextRequest"
   :gcp.dev/certification
     {:base-seed 1798842900339
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842900339 :standard 1798842900340 :stress 1798842900341}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:00.343171371Z"}}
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
      "Request message for ViewObjectFullContext.\n\nProtobuf type `google.storage.control.v2.ViewObjectFullContextRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ViewObjectFullContextRequest}
   [:contextKey
    {:doc
       "Required. The key of the object context to retrieve.\n\n`string context_key = 4 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:generation
    {:optional true,
     :doc
       "Optional. If present, selects a specific revision of this object (as\nopposed to the latest version, the default).\n\n`int64 generation = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i64]
   [:name
    {:doc
       "Required. The name of the object.\nFormat: `projects/{project}/buckets/{bucket}/objects/{object}`\n\n`string name = 5 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ViewObjectFullContextRequest"
                          {:gcp.storage.control.v2/ViewObjectFullContextRequest
                             schema})