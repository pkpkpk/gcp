;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ValidateMessageResponse
  {:doc
     "Response for the `ValidateMessage` method.\nEmpty for now.\n\nProtobuf type `google.pubsub.v1.ValidateMessageResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ValidateMessageResponse"
   :gcp.dev/certification
     {:base-seed 1798842876811
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842876811 :standard 1798842876812 :stress 1798842876813}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:36.814203530Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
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
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.pubsub.v1/ValidateMessageResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response for the `ValidateMessage` method.\nEmpty for now.\n\nProtobuf type `google.pubsub.v1.ValidateMessageResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ValidateMessageResponse}])

(global/include-registry! "gcp.pubsub.v1.ValidateMessageResponse"
                          {:gcp.pubsub.v1/ValidateMessageResponse schema})