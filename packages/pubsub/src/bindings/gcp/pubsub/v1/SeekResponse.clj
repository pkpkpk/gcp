;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.SeekResponse
  {:doc
     "<pre>\nResponse for the `Seek` method (this response is empty).\n</pre>\n\nProtobuf type {@code google.pubsub.v1.SeekResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.SeekResponse"
   :gcp.dev/certification
     {:base-seed 1797003928491
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003928491 :standard 1797003928492 :stress 1797003928493}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:29.486835939Z"}}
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