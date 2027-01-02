;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.GetRapidCacheRequest
  {:doc
     "Request message for GetRapidCache.\n\nProtobuf type `google.storage.control.v2.GetRapidCacheRequest`"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.GetRapidCacheRequest"
   :gcp.dev/certification
     {:base-seed 1798842901627
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842901627 :standard 1798842901628 :stress 1798842901629}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:01.631022011Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 GetRapidCacheRequest
            GetRapidCacheRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetRapidCacheRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/GetRapidCacheRequest arg :from-edn)
  (let [builder (GetRapidCacheRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^GetRapidCacheRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/GetRapidCacheRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for GetRapidCache.\n\nProtobuf type `google.storage.control.v2.GetRapidCacheRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/GetRapidCacheRequest}
   [:name
    {:doc
       "Required. The name field in the request should be:\n`projects/{project}/buckets/{bucket}/rapidCaches/{rapid_cache}`\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :doc
       "Optional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n\n`string request_id = 2 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.GetRapidCacheRequest"
                          {:gcp.storage.control.v2/GetRapidCacheRequest schema})