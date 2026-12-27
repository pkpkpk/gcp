;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ValidateMessageResponse
  {:doc
     "<pre>\nResponse for the `ValidateMessage` method.\nEmpty for now.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ValidateMessageResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ValidateMessageResponse"
   :gcp.dev/certification
     {:base-seed 1798407540998
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798407540998 :standard 1798407540999 :stress 1798407541000}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:39:03.715077980Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 ValidateMessageResponse
            ValidateMessageResponse$Builder]))

(declare from-edn to-edn)

(defn ^ValidateMessageResponse from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ValidateMessageResponse arg :from-edn)
  (let [builder (ValidateMessageResponse/newBuilder)] (.build builder)))

(defn to-edn
  [^ValidateMessageResponse arg]
  {:post [(global/strict! :gcp.pubsub.v1/ValidateMessageResponse % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse for the `ValidateMessage` method.\nEmpty for now.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ValidateMessageResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ValidateMessageResponse}])

(global/include-registry! "gcp.pubsub.v1.ValidateMessageResponse"
                          {:gcp.pubsub.v1/ValidateMessageResponse schema})