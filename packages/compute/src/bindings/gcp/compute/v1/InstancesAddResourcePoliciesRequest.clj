;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesAddResourcePoliciesRequest
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesAddResourcePoliciesRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesAddResourcePoliciesRequest"
   :gcp.dev/certification
     {:base-seed 1798810097154
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810097154 :standard 1798810097155 :stress 1798810097156}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:17.162660833Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstancesAddResourcePoliciesRequest
            InstancesAddResourcePoliciesRequest$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^InstancesAddResourcePoliciesRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstancesAddResourcePoliciesRequest
                  arg
                  :from-edn)
  (let [builder (InstancesAddResourcePoliciesRequest/newBuilder)]
    (when (seq (get arg :resourcePolicies))
      (.addAllResourcePolicies builder (seq (get arg :resourcePolicies))))
    (.build builder)))

(defn to-edn
  [^InstancesAddResourcePoliciesRequest arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getResourcePoliciesList arg))
                  (assoc :resourcePolicies
                    (protobuf/ProtocolStringList-to-edn
                      (.getResourcePoliciesList arg))))]
      (global/strict! :gcp.compute.v1/InstancesAddResourcePoliciesRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesAddResourcePoliciesRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesAddResourcePoliciesRequest}
   [:resourcePolicies
    {:optional true,
     :getter-doc
       "<pre>\nResource policies to be added to this instance.\n</pre>\n\n<code>repeated string resource_policies = 22220385;</code>\n\n@return A list containing the resourcePolicies.",
     :setter-doc
       "<pre>\nResource policies to be added to this instance.\n</pre>\n\n<code>repeated string resource_policies = 22220385;</code>\n\n@param values The resourcePolicies to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.compute.v1.InstancesAddResourcePoliciesRequest"
                          {:gcp.compute.v1/InstancesAddResourcePoliciesRequest
                             schema})