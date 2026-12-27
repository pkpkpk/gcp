;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.HTTPHeader
  {:doc
     "<pre>\nHTTPHeader describes a custom header to be used in HTTP probes\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.HTTPHeader}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.HTTPHeader"
   :gcp.dev/certification
     {:base-seed 1798408277899
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408277899 :standard 1798408277900 :stress 1798408277901}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:51:20.474789278Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 HTTPHeader HTTPHeader$Builder]))

(declare from-edn to-edn)

(defn ^HTTPHeader from-edn
  [arg]
  (global/strict! :gcp.run.v2/HTTPHeader arg :from-edn)
  (let [builder (HTTPHeader/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :value)) (.setValue builder (get arg :value)))
    (.build builder)))

(defn to-edn
  [^HTTPHeader arg]
  {:post [(global/strict! :gcp.run.v2/HTTPHeader % :to-edn)]}
  (when arg
    (cond-> {:name (.getName arg)}
      (some->> (.getValue arg)
               (not= ""))
        (assoc :value (.getValue arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nHTTPHeader describes a custom header to be used in HTTP probes\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.HTTPHeader}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/HTTPHeader}
   [:name
    {:getter-doc
       "<pre>\nRequired. The header field name\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The header field name\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:value
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The header field value\n</pre>\n\n<code>string value = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The value.",
     :setter-doc
       "<pre>\nOptional. The header field value\n</pre>\n\n<code>string value = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The value to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.HTTPHeader"
                          {:gcp.run.v2/HTTPHeader schema})