;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.WorkloadIdentityConfig
  {:doc
     "Workload identity settings.\n\nProtobuf type `google.cloud.run.v2.WorkloadIdentityConfig`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.WorkloadIdentityConfig"
   :gcp.dev/certification
     {:base-seed 1798842882233
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842882233 :standard 1798842882234 :stress 1798842882235}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:42.238390005Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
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
  (when arg
    (let [res (cond-> {}
                (some->> (.getIdentity arg)
                         (not= ""))
                  (assoc :identity (.getIdentity arg))
                (.hasIdentityCertificateEnabled arg)
                  (assoc :identityCertificateEnabled
                    (.getIdentityCertificateEnabled arg))
                (.getIdentityType arg) (assoc :identityType
                                         (.name (.getIdentityType arg))))]
      (global/strict! :gcp.run.v2/WorkloadIdentityConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Workload identity settings.\n\nProtobuf type `google.cloud.run.v2.WorkloadIdentityConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/WorkloadIdentityConfig}
   [:identity
    {:optional true,
     :doc
       "Optional. The Revision's SPIFFE workload identity. Enables provisioning of\nSPIFFE workload certificates.\n\n`string identity = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:identityCertificateEnabled
    {:optional true,
     :doc
       "Optional. Controls whether an instance receives a MWLID certificate.\nCorresponds to the intention of the original --[no-]identity-certificate\nflag.\n\n`optional bool identity_certificate_enabled = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:identityType
    {:optional true,
     :doc
       "Optional. The type of identity to use.\n\n`.google.cloud.run.v2.IdentityType identity_type = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:enum {:closed true} "IDENTITY_TYPE_UNSPECIFIED"
     "IDENTITY_TYPE_SERVICE_ACCOUNT" "IDENTITY_TYPE_AGENT_IDENTITY"]]])

(global/include-registry! "gcp.run.v2.WorkloadIdentityConfig"
                          {:gcp.run.v2/WorkloadIdentityConfig schema})