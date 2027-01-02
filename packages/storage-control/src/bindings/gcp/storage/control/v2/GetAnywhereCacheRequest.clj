;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.GetAnywhereCacheRequest
  {:doc
     "Request message for GetAnywhereCache.\n\nProtobuf type `google.storage.control.v2.GetAnywhereCacheRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.GetAnywhereCacheRequest"
   :gcp.dev/certification
     {:base-seed 1798842901869
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842901869 :standard 1798842901870 :stress 1798842901871}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:01.873607894Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 GetAnywhereCacheRequest
            GetAnywhereCacheRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetAnywhereCacheRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/GetAnywhereCacheRequest arg :from-edn)
  (let [builder (GetAnywhereCacheRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^GetAnywhereCacheRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/GetAnywhereCacheRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for GetAnywhereCache.\n\nProtobuf type `google.storage.control.v2.GetAnywhereCacheRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/GetAnywhereCacheRequest}
   [:name
    {:doc
       "Required. The name field in the request should be:\n`projects/{project}/buckets/{bucket}/anywhereCaches/{anywhere_cache}`\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :doc
       "Optional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n\n`string request_id = 2 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.GetAnywhereCacheRequest"
                          {:gcp.storage.control.v2/GetAnywhereCacheRequest
                             schema})