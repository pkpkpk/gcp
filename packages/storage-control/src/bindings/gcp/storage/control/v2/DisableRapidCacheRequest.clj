;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.DisableRapidCacheRequest
  {:doc
     "Request message for DisableRapidCache.\n\nProtobuf type `google.storage.control.v2.DisableRapidCacheRequest`"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.storage.control.v2.DisableRapidCacheRequest"
   :gcp.dev/certification
     {:base-seed 1798842899377
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842899377 :standard 1798842899378 :stress 1798842899379}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:59.381247071Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 DisableRapidCacheRequest
            DisableRapidCacheRequest$Builder]))

(declare from-edn to-edn)

(defn ^DisableRapidCacheRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/DisableRapidCacheRequest
                  arg
                  :from-edn)
  (let [builder (DisableRapidCacheRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^DisableRapidCacheRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/DisableRapidCacheRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for DisableRapidCache.\n\nProtobuf type `google.storage.control.v2.DisableRapidCacheRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/DisableRapidCacheRequest}
   [:name
    {:doc
       "Required. The name field in the request should be:\n`projects/{project}/buckets/{bucket}/rapidCaches/{rapid_cache}`\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :doc
       "Optional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted. This request is only\nidempotent if a `request_id` is provided.\n\n`string request_id = 2 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.DisableRapidCacheRequest"
                          {:gcp.storage.control.v2/DisableRapidCacheRequest
                             schema})