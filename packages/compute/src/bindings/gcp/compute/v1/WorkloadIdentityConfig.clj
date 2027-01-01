;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.WorkloadIdentityConfig
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.WorkloadIdentityConfig}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.compute.v1.WorkloadIdentityConfig"
   :gcp.dev/certification
     {:base-seed 1798810098685
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810098685 :standard 1798810098686 :stress 1798810098687}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:18.688608601Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 WorkloadIdentityConfig
            WorkloadIdentityConfig$Builder
            WorkloadIdentityConfig$IdentityType]))

(declare from-edn to-edn IdentityType-from-edn IdentityType-to-edn)

(def IdentityType-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.WorkloadIdentityConfig.IdentityType}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/WorkloadIdentityConfig.IdentityType}
   "UNDEFINED_IDENTITY_TYPE" "AGENT_IDENTITY" "IDENTITY_TYPE_UNSPECIFIED"
   "SERVICE_ACCOUNT"])

(defn ^WorkloadIdentityConfig from-edn
  [arg]
  (global/strict! :gcp.compute.v1/WorkloadIdentityConfig arg :from-edn)
  (let [builder (WorkloadIdentityConfig/newBuilder)]
    (when (some? (get arg :identity))
      (.setIdentity builder (get arg :identity)))
    (when (some? (get arg :identityCertificateEnabled))
      (.setIdentityCertificateEnabled builder
                                      (get arg :identityCertificateEnabled)))
    (when (some? (get arg :identityType))
      (.setIdentityType builder (get arg :identityType)))
    (.build builder)))

(defn to-edn
  [^WorkloadIdentityConfig arg]
  (when arg
    (let [res (cond-> {}
                (.hasIdentity arg) (assoc :identity (.getIdentity arg))
                (.hasIdentityCertificateEnabled arg)
                  (assoc :identityCertificateEnabled
                    (.getIdentityCertificateEnabled arg))
                (.hasIdentityType arg) (assoc :identityType
                                         (.getIdentityType arg)))]
      (global/strict! :gcp.compute.v1/WorkloadIdentityConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.WorkloadIdentityConfig}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/WorkloadIdentityConfig}
   [:identity
    {:optional true,
     :getter-doc
       "<code>optional string identity = 401109182;</code>\n\n@return The identity.",
     :setter-doc
       "<code>optional string identity = 401109182;</code>\n\n@param value The identity to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:identityCertificateEnabled
    {:optional true,
     :getter-doc
       "<code>optional bool identity_certificate_enabled = 342892440;</code>\n\n@return The identityCertificateEnabled.",
     :setter-doc
       "<code>optional bool identity_certificate_enabled = 342892440;</code>\n\n@param value The identityCertificateEnabled to set.\n@return This builder for chaining."}
    :boolean]
   [:identityType
    {:optional true,
     :getter-doc
       "<pre>\n\nCheck the IdentityType enum for the list of possible values.\n</pre>\n\n<code>optional string identity_type = 25665051;</code>\n\n@return The identityType.",
     :setter-doc
       "<pre>\n\nCheck the IdentityType enum for the list of possible values.\n</pre>\n\n<code>optional string identity_type = 25665051;</code>\n\n@param value The identityType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.WorkloadIdentityConfig"
                          {:gcp.compute.v1/WorkloadIdentityConfig schema,
                           :gcp.compute.v1/WorkloadIdentityConfig.IdentityType
                             IdentityType-schema})