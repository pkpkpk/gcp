;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.SeekResponse
  {:doc
     "Response for the `Seek` method (this response is empty).\n\nProtobuf type `google.pubsub.v1.SeekResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.SeekResponse"
   :gcp.dev/certification
     {:base-seed 1798842878071
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842878071 :standard 1798842878072 :stress 1798842878073}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:38.073741268Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 SeekResponse SeekResponse$Builder]))

(declare from-edn to-edn)

(defn ^SeekResponse from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/SeekResponse arg :from-edn)
  (let [builder (SeekResponse/newBuilder)] (.build builder)))

(defn to-edn
  [^SeekResponse arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.pubsub.v1/SeekResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response for the `Seek` method (this response is empty).\n\nProtobuf type `google.pubsub.v1.SeekResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/SeekResponse}])

(global/include-registry! "gcp.pubsub.v1.SeekResponse"
                          {:gcp.pubsub.v1/SeekResponse schema})