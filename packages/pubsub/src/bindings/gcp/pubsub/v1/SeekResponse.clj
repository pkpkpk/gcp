;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.SeekResponse
  {:doc
     "<pre>\nResponse for the `Seek` method (this response is empty).\n</pre>\n\nProtobuf type {@code google.pubsub.v1.SeekResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.SeekResponse"
   :gcp.dev/certification
     {:base-seed 1798407596282
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798407596282 :standard 1798407596283 :stress 1798407596284}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:39:58.878737822Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 SeekResponse SeekResponse$Builder]))

(declare from-edn to-edn)

(defn ^SeekResponse from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/SeekResponse arg :from-edn)
  (let [builder (SeekResponse/newBuilder)] (.build builder)))

(defn to-edn
  [^SeekResponse arg]
  {:post [(global/strict! :gcp.pubsub.v1/SeekResponse % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse for the `Seek` method (this response is empty).\n</pre>\n\nProtobuf type {@code google.pubsub.v1.SeekResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/SeekResponse}])

(global/include-registry! "gcp.pubsub.v1.SeekResponse"
                          {:gcp.pubsub.v1/SeekResponse schema})