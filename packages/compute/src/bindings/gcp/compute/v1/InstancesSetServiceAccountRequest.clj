;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesSetServiceAccountRequest
  {:doc
     "Protobuf type `google.cloud.compute.v1.InstancesSetServiceAccountRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesSetServiceAccountRequest"
   :gcp.dev/certification
     {:base-seed 1798842827476
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842827476 :standard 1798842827477 :stress 1798842827478}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:47.485919108Z"}}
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
      "Protobuf type `google.cloud.compute.v1.InstancesSetServiceAccountRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesSetServiceAccountRequest}
   [:email
    {:optional true,
     :doc
       "Email address of the service account.\n\n`optional string email = 96619420;`"}
    [:string {:gen/max 1}]]
   [:scopes
    {:optional true,
     :doc
       "The list of scopes to be made available for this service account.\n\n`repeated string scopes = 165973151;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.compute.v1.InstancesSetServiceAccountRequest"
                          {:gcp.compute.v1/InstancesSetServiceAccountRequest
                             schema})