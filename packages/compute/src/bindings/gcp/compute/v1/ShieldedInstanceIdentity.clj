;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ShieldedInstanceIdentity
  {:doc
     "A Shielded Instance Identity.\n\nProtobuf type `google.cloud.compute.v1.ShieldedInstanceIdentity`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ShieldedInstanceIdentity"
   :gcp.dev/certification
     {:base-seed 1798842824127
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842824127 :standard 1798842824128 :stress 1798842824129}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:44.136281591Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.ShieldedInstanceIdentityEntry :as
             ShieldedInstanceIdentityEntry]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ShieldedInstanceIdentity
            ShieldedInstanceIdentity$Builder]))

(declare from-edn to-edn)

(defn ^ShieldedInstanceIdentity from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ShieldedInstanceIdentity arg :from-edn)
  (let [builder (ShieldedInstanceIdentity/newBuilder)]
    (when (some? (get arg :eccP256EncryptionKey))
      (.setEccP256EncryptionKey builder
                                (ShieldedInstanceIdentityEntry/from-edn
                                  (get arg :eccP256EncryptionKey))))
    (when (some? (get arg :eccP256SigningKey))
      (.setEccP256SigningKey builder
                             (ShieldedInstanceIdentityEntry/from-edn
                               (get arg :eccP256SigningKey))))
    (when (some? (get arg :encryptionKey))
      (.setEncryptionKey builder
                         (ShieldedInstanceIdentityEntry/from-edn
                           (get arg :encryptionKey))))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :signingKey))
      (.setSigningKey builder
                      (ShieldedInstanceIdentityEntry/from-edn
                        (get arg :signingKey))))
    (.build builder)))

(defn to-edn
  [^ShieldedInstanceIdentity arg]
  (when arg
    (let [res (cond-> {}
                (.hasEccP256EncryptionKey arg)
                  (assoc :eccP256EncryptionKey
                    (ShieldedInstanceIdentityEntry/to-edn
                      (.getEccP256EncryptionKey arg)))
                (.hasEccP256SigningKey arg)
                  (assoc :eccP256SigningKey
                    (ShieldedInstanceIdentityEntry/to-edn (.getEccP256SigningKey
                                                            arg)))
                (.hasEncryptionKey arg) (assoc :encryptionKey
                                          (ShieldedInstanceIdentityEntry/to-edn
                                            (.getEncryptionKey arg)))
                (.hasKind arg) (assoc :kind (.getKind arg))
                (.hasSigningKey arg) (assoc :signingKey
                                       (ShieldedInstanceIdentityEntry/to-edn
                                         (.getSigningKey arg))))]
      (global/strict! :gcp.compute.v1/ShieldedInstanceIdentity res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A Shielded Instance Identity.\n\nProtobuf type `google.cloud.compute.v1.ShieldedInstanceIdentity`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ShieldedInstanceIdentity}
   [:eccP256EncryptionKey
    {:optional true,
     :doc
       "An Endorsement Key (EK) made by the ECC P256 algorithm\nissued to the Shielded Instance's vTPM.\n\n`optional .google.cloud.compute.v1.ShieldedInstanceIdentityEntry ecc_p256_encryption_key = 469607365;`"}
    :gcp.compute.v1/ShieldedInstanceIdentityEntry]
   [:eccP256SigningKey
    {:optional true,
     :doc
       "An Attestation Key (AK) made by the ECC P256 algorithm\nissued to the Shielded Instance's vTPM.\n\n`optional .google.cloud.compute.v1.ShieldedInstanceIdentityEntry ecc_p256_signing_key = 477678403;`"}
    :gcp.compute.v1/ShieldedInstanceIdentityEntry]
   [:encryptionKey
    {:optional true,
     :doc
       "An Endorsement Key (EK) made by the RSA 2048 algorithm\nissued to the Shielded Instance's vTPM.\n\n`optional .google.cloud.compute.v1.ShieldedInstanceIdentityEntry encryption_key = 488268707;`"}
    :gcp.compute.v1/ShieldedInstanceIdentityEntry]
   [:kind
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Type of the resource. Alwayscompute#shieldedInstanceIdentity for shielded Instance\nidentity entry.\n\n`optional string kind = 3292052;`"}
    [:string {:gen/max 1}]]
   [:signingKey
    {:optional true,
     :doc
       "An Attestation Key (AK) made by the RSA 2048 algorithm\nissued to the Shielded Instance's vTPM.\n\n`optional .google.cloud.compute.v1.ShieldedInstanceIdentityEntry signing_key = 320948261;`"}
    :gcp.compute.v1/ShieldedInstanceIdentityEntry]])

(global/include-registry! "gcp.compute.v1.ShieldedInstanceIdentity"
                          {:gcp.compute.v1/ShieldedInstanceIdentity schema})