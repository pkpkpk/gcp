;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GuestAttributesEntry
  {:doc
     "<pre>\nA guest attributes namespace/key/value entry.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GuestAttributesEntry}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GuestAttributesEntry"
   :gcp.dev/certification
     {:base-seed 1798810103162
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810103162 :standard 1798810103163 :stress 1798810103164}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:23.166199360Z"}}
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
      "<pre>\nA guest attributes namespace/key/value entry.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GuestAttributesEntry}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GuestAttributesEntry}
   [:key
    {:optional true,
     :getter-doc
       "<pre>\nKey for the guest attribute entry.\n</pre>\n\n<code>optional string key = 106079;</code>\n\n@return The key.",
     :setter-doc
       "<pre>\nKey for the guest attribute entry.\n</pre>\n\n<code>optional string key = 106079;</code>\n\n@param value The key to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:namespace
    {:optional true,
     :getter-doc
       "<pre>\nNamespace for the guest attribute entry.\n</pre>\n\n<code>optional string namespace = 178476379;</code>\n\n@return The namespace.",
     :setter-doc
       "<pre>\nNamespace for the guest attribute entry.\n</pre>\n\n<code>optional string namespace = 178476379;</code>\n\n@param value The namespace to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:value
    {:optional true,
     :getter-doc
       "<pre>\nValue for the guest attribute entry.\n</pre>\n\n<code>optional string value = 111972721;</code>\n\n@return The value.",
     :setter-doc
       "<pre>\nValue for the guest attribute entry.\n</pre>\n\n<code>optional string value = 111972721;</code>\n\n@param value The value to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GuestAttributesEntry"
                          {:gcp.compute.v1/GuestAttributesEntry schema})