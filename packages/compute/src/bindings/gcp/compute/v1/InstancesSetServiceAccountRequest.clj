;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesSetServiceAccountRequest
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesSetServiceAccountRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesSetServiceAccountRequest"
   :gcp.dev/certification
     {:base-seed 1798810101059
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101059 :standard 1798810101060 :stress 1798810101061}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.069836221Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstancesSetServiceAccountRequest
            InstancesSetServiceAccountRequest$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^InstancesSetServiceAccountRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstancesSetServiceAccountRequest
                  arg
                  :from-edn)
  (let [builder (InstancesSetServiceAccountRequest/newBuilder)]
    (when (some? (get arg :email)) (.setEmail builder (get arg :email)))
    (when (seq (get arg :scopes))
      (.addAllScopes builder (seq (get arg :scopes))))
    (.build builder)))

(defn to-edn
  [^InstancesSetServiceAccountRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasEmail arg) (assoc :email (.getEmail arg))
                (seq (.getScopesList arg)) (assoc :scopes
                                             (protobuf/ProtocolStringList-to-edn
                                               (.getScopesList arg))))]
      (global/strict! :gcp.compute.v1/InstancesSetServiceAccountRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesSetServiceAccountRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesSetServiceAccountRequest}
   [:email
    {:optional true,
     :getter-doc
       "<pre>\nEmail address of the service account.\n</pre>\n\n<code>optional string email = 96619420;</code>\n\n@return The email.",
     :setter-doc
       "<pre>\nEmail address of the service account.\n</pre>\n\n<code>optional string email = 96619420;</code>\n\n@param value The email to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:scopes
    {:optional true,
     :getter-doc
       "<pre>\nThe list of scopes to be made available for this service account.\n</pre>\n\n<code>repeated string scopes = 165973151;</code>\n\n@return A list containing the scopes.",
     :setter-doc
       "<pre>\nThe list of scopes to be made available for this service account.\n</pre>\n\n<code>repeated string scopes = 165973151;</code>\n\n@param values The scopes to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.compute.v1.InstancesSetServiceAccountRequest"
                          {:gcp.compute.v1/InstancesSetServiceAccountRequest
                             schema})