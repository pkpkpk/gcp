;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Items
  {:doc "Metadata\n\nProtobuf type `google.cloud.compute.v1.Items`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Items"
   :gcp.dev/certification
     {:base-seed 1798842824506
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842824506 :standard 1798842824507 :stress 1798842824508}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:44.509716012Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Items Items$Builder]))

(declare from-edn to-edn)

(defn ^Items from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Items arg :from-edn)
  (let [builder (Items/newBuilder)]
    (when (some? (get arg :key)) (.setKey builder (get arg :key)))
    (when (some? (get arg :value)) (.setValue builder (get arg :value)))
    (.build builder)))

(defn to-edn
  [^Items arg]
  (when arg
    (let [res (cond-> {}
                (.hasKey arg) (assoc :key (.getKey arg))
                (.hasValue arg) (assoc :value (.getValue arg)))]
      (global/strict! :gcp.compute.v1/Items res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Metadata\n\nProtobuf type `google.cloud.compute.v1.Items`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Items}
   [:key
    {:optional true,
     :doc
       "Key for the metadata entry. Keys must conform to the following\nregexp: [a-zA-Z0-9-_]+, and be less than 128 bytes in length.\nThis is reflected as part of a URL in the metadata server. Additionally, to\navoid ambiguity, keys must not conflict with any other metadata keys\nfor the project.\n\n`optional string key = 106079;`"}
    [:string {:gen/max 1}]]
   [:value
    {:optional true,
     :doc
       "Value for the metadata entry. These are free-form strings, and only\nhave meaning as interpreted by the image running in the instance. The\nonly restriction placed on values is that their size must be less than\nor equal to 262144 bytes (256 KiB).\n\n`optional string value = 111972721;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Items" {:gcp.compute.v1/Items schema})