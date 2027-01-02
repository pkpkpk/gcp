;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GuestAttributesEntry
  {:doc
     "A guest attributes namespace/key/value entry.\n\nProtobuf type `google.cloud.compute.v1.GuestAttributesEntry`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GuestAttributesEntry"
   :gcp.dev/certification
     {:base-seed 1798842829762
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842829762 :standard 1798842829763 :stress 1798842829764}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:49.765763555Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GuestAttributesEntry
            GuestAttributesEntry$Builder]))

(declare from-edn to-edn)

(defn ^GuestAttributesEntry from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GuestAttributesEntry arg :from-edn)
  (let [builder (GuestAttributesEntry/newBuilder)]
    (when (some? (get arg :key)) (.setKey builder (get arg :key)))
    (when (some? (get arg :namespace))
      (.setNamespace builder (get arg :namespace)))
    (when (some? (get arg :value)) (.setValue builder (get arg :value)))
    (.build builder)))

(defn to-edn
  [^GuestAttributesEntry arg]
  (when arg
    (let [res (cond-> {}
                (.hasKey arg) (assoc :key (.getKey arg))
                (.hasNamespace arg) (assoc :namespace (.getNamespace arg))
                (.hasValue arg) (assoc :value (.getValue arg)))]
      (global/strict! :gcp.compute.v1/GuestAttributesEntry res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A guest attributes namespace/key/value entry.\n\nProtobuf type `google.cloud.compute.v1.GuestAttributesEntry`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GuestAttributesEntry}
   [:key
    {:optional true,
     :doc
       "Key for the guest attribute entry.\n\n`optional string key = 106079;`"}
    [:string {:gen/max 1}]]
   [:namespace
    {:optional true,
     :doc
       "Namespace for the guest attribute entry.\n\n`optional string namespace = 178476379;`"}
    [:string {:gen/max 1}]]
   [:value
    {:optional true,
     :doc
       "Value for the guest attribute entry.\n\n`optional string value = 111972721;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GuestAttributesEntry"
                          {:gcp.compute.v1/GuestAttributesEntry schema})