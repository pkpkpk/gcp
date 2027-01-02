;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ConfidentialParavisorConfig
  {:doc
     "A set of Confidential Paravisor (SVSM) options.\n\nProtobuf type `google.cloud.compute.v1.ConfidentialParavisorConfig`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.compute.v1.ConfidentialParavisorConfig"
   :gcp.dev/certification
     {:base-seed 1798842824434
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842824434 :standard 1798842824435 :stress 1798842824436}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:44.437859795Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ConfidentialParavisorConfig
            ConfidentialParavisorConfig$Builder
            ConfidentialParavisorConfig$ConfidentialTpmType
            ConfidentialParavisorConfig$SevSnpIrqMode]))

(declare from-edn
         to-edn
         ConfidentialTpmType-from-edn
         ConfidentialTpmType-to-edn
         SevSnpIrqMode-from-edn
         SevSnpIrqMode-to-edn)

(def ConfidentialTpmType-schema
  [:enum
   {:closed true,
    :doc
      "Defines the type of TPM to use for the confidential instance.\n\nProtobuf enum `google.cloud.compute.v1.ConfidentialParavisorConfig.ConfidentialTpmType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/ConfidentialParavisorConfig.ConfidentialTpmType}
   "UNDEFINED_CONFIDENTIAL_TPM_TYPE" "CONFIDENTIAL_TPM_TYPE_UNSPECIFIED"
   "EPHEMERAL" "NO_CC_TPM"])

(def SevSnpIrqMode-schema
  [:enum
   {:closed true,
    :doc
      "Defines the IRQ mode to use for the confidential instance.\n\nProtobuf enum `google.cloud.compute.v1.ConfidentialParavisorConfig.SevSnpIrqMode`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/ConfidentialParavisorConfig.SevSnpIrqMode}
   "UNDEFINED_SEV_SNP_IRQ_MODE" "RESTRICTED" "SEV_SNP_IRQ_MODE_UNSPECIFIED"
   "UNRESTRICTED"])

(defn ^ConfidentialParavisorConfig from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ConfidentialParavisorConfig arg :from-edn)
  (let [builder (ConfidentialParavisorConfig/newBuilder)]
    (when (some? (get arg :confidentialTpmType))
      (.setConfidentialTpmType builder (get arg :confidentialTpmType)))
    (when (some? (get arg :sevSnpIrqMode))
      (.setSevSnpIrqMode builder (get arg :sevSnpIrqMode)))
    (.build builder)))

(defn to-edn
  [^ConfidentialParavisorConfig arg]
  (when arg
    (let [res (cond-> {}
                (.hasConfidentialTpmType arg) (assoc :confidentialTpmType
                                                (.getConfidentialTpmType arg))
                (.hasSevSnpIrqMode arg) (assoc :sevSnpIrqMode
                                          (.getSevSnpIrqMode arg)))]
      (global/strict! :gcp.compute.v1/ConfidentialParavisorConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A set of Confidential Paravisor (SVSM) options.\n\nProtobuf type `google.cloud.compute.v1.ConfidentialParavisorConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ConfidentialParavisorConfig}
   [:confidentialTpmType
    {:optional true,
     :doc
       "Defines the type of TPM to use for the confidential instance.\nCheck the ConfidentialTpmType enum for the list of possible values.\n\n`optional string confidential_tpm_type = 61175327;`"}
    [:string {:gen/max 1}]]
   [:sevSnpIrqMode
    {:optional true,
     :doc
       "Defines the IRQ mode to use for the confidential instance.\nCheck the SevSnpIrqMode enum for the list of possible values.\n\n`optional string sev_snp_irq_mode = 195957407;`"}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.ConfidentialParavisorConfig"
  {:gcp.compute.v1/ConfidentialParavisorConfig schema,
   :gcp.compute.v1/ConfidentialParavisorConfig.ConfidentialTpmType
     ConfidentialTpmType-schema,
   :gcp.compute.v1/ConfidentialParavisorConfig.SevSnpIrqMode
     SevSnpIrqMode-schema})