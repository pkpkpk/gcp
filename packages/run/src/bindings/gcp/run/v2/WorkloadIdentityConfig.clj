;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.WorkloadIdentityConfig
  {:doc
     "<pre>\nWorkload identity settings.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.WorkloadIdentityConfig}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.WorkloadIdentityConfig"
   :gcp.dev/certification
     {:base-seed 1798408346831
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408346831 :standard 1798408346832 :stress 1798408346833}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:52:30.724534131Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 IdentityType WorkloadIdentityConfig
            WorkloadIdentityConfig$Builder]))

(declare from-edn to-edn)

(defn ^WorkloadIdentityConfig from-edn
  [arg]
  (global/strict! :gcp.run.v2/WorkloadIdentityConfig arg :from-edn)
  (let [builder (WorkloadIdentityConfig/newBuilder)]
    (when (some? (get arg :identity))
      (.setIdentity builder (get arg :identity)))
    (when (some? (get arg :identityCertificateEnabled))
      (.setIdentityCertificateEnabled builder
                                      (get arg :identityCertificateEnabled)))
    (when (some? (get arg :identityType))
      (.setIdentityType builder (IdentityType/valueOf (get arg :identityType))))
    (.build builder)))

(defn to-edn
  [^WorkloadIdentityConfig arg]
  {:post [(global/strict! :gcp.run.v2/WorkloadIdentityConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getIdentity arg)
               (not= ""))
        (assoc :identity (.getIdentity arg))
      (.hasIdentityCertificateEnabled arg)
        (assoc :identityCertificateEnabled (.getIdentityCertificateEnabled arg))
      (.getIdentityType arg) (assoc :identityType
                               (.name (.getIdentityType arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nWorkload identity settings.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.WorkloadIdentityConfig}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/WorkloadIdentityConfig}
   [:identity
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The Revision's SPIFFE workload identity. Enables provisioning of\nSPIFFE workload certificates.\n</pre>\n\n<code>string identity = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The identity.",
     :setter-doc
       "<pre>\nOptional. The Revision's SPIFFE workload identity. Enables provisioning of\nSPIFFE workload certificates.\n</pre>\n\n<code>string identity = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The identity to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:identityCertificateEnabled
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Controls whether an instance receives a MWLID certificate.\nCorresponds to the intention of the original --[no-]identity-certificate\nflag.\n</pre>\n\n<code>optional bool identity_certificate_enabled = 3 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The identityCertificateEnabled.",
     :setter-doc
       "<pre>\nOptional. Controls whether an instance receives a MWLID certificate.\nCorresponds to the intention of the original --[no-]identity-certificate\nflag.\n</pre>\n\n<code>\noptional bool identity_certificate_enabled = 3 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The identityCertificateEnabled to set.\n@return This builder for chaining."}
    :boolean]
   [:identityType
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The type of identity to use.\n</pre>\n\n<code>\n.google.cloud.run.v2.IdentityType identity_type = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The identityType.",
     :setter-doc
       "<pre>\nOptional. The type of identity to use.\n</pre>\n\n<code>\n.google.cloud.run.v2.IdentityType identity_type = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The identityType to set.\n@return This builder for chaining."}
    [:enum {:closed true} "IDENTITY_TYPE_UNSPECIFIED"
     "IDENTITY_TYPE_SERVICE_ACCOUNT" "IDENTITY_TYPE_AGENT_IDENTITY"]]])

(global/include-registry! "gcp.run.v2.WorkloadIdentityConfig"
                          {:gcp.run.v2/WorkloadIdentityConfig schema})