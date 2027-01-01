;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GuestOsFeature
  {:doc
     "<pre>\nGuest OS features.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GuestOsFeature}"
   :file-git-sha "6233cd66e4239405c36d2f1812ae7322f9c12be7"
   :fqcn "com.google.cloud.compute.v1.GuestOsFeature"
   :gcp.dev/certification
     {:base-seed 1798810096368
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810096368 :standard 1798810096369 :stress 1798810096370}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:16.371876665Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GuestOsFeature GuestOsFeature$Builder
            GuestOsFeature$Type]))

(declare from-edn to-edn Type-from-edn Type-to-edn)

(def Type-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe ID of a supported feature. To add multiple values, use commas to\nseparate values. Set to one or more of the following values:\n\n- VIRTIO_SCSI_MULTIQUEUE\n- WINDOWS\n- MULTI_IP_SUBNET\n- UEFI_COMPATIBLE\n- GVNIC\n- SEV_CAPABLE\n- SUSPEND_RESUME_COMPATIBLE\n- SEV_LIVE_MIGRATABLE_V2\n- SEV_SNP_CAPABLE\n- TDX_CAPABLE\n- IDPF\n- SNP_SVSM_CAPABLE\n- CCA_CAPABLE\n- SUSPEND_SAFE_FPR\n\n\nFor more information, see\nEnabling guest operating system features.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.GuestOsFeature.Type}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/GuestOsFeature.Type} "UNDEFINED_TYPE"
   "BARE_METAL_LINUX_COMPATIBLE" "BMSAI_CAPABLE" "CCA_CAPABLE"
   "FEATURE_TYPE_UNSPECIFIED" "GVNIC" "IDPF" "MULTI_IP_SUBNET" "SECURE_BOOT"
   "SEV_CAPABLE" "SEV_LIVE_MIGRATABLE" "SEV_LIVE_MIGRATABLE_V2"
   "SEV_SNP_CAPABLE" "SNP_SVSM_CAPABLE" "SUSPEND_SAFE_FPR" "TDX_CAPABLE"
   "UEFI_COMPATIBLE" "VIRTIO_SCSI_MULTIQUEUE" "WINDOWS"])

(defn ^GuestOsFeature from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GuestOsFeature arg :from-edn)
  (let [builder (GuestOsFeature/newBuilder)]
    (when (some? (get arg :type)) (.setType builder (get arg :type)))
    (.build builder)))

(defn to-edn
  [^GuestOsFeature arg]
  (when arg
    (let [res (cond-> {} (.hasType arg) (assoc :type (.getType arg)))]
      (global/strict! :gcp.compute.v1/GuestOsFeature res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nGuest OS features.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GuestOsFeature}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GuestOsFeature}
   [:type
    {:optional true,
     :getter-doc
       "<pre>\nThe ID of a supported feature. To add multiple values, use commas to\nseparate values. Set to one or more of the following values:\n\n- VIRTIO_SCSI_MULTIQUEUE\n- WINDOWS\n- MULTI_IP_SUBNET\n- UEFI_COMPATIBLE\n- GVNIC\n- SEV_CAPABLE\n- SUSPEND_RESUME_COMPATIBLE\n- SEV_LIVE_MIGRATABLE_V2\n- SEV_SNP_CAPABLE\n- TDX_CAPABLE\n- IDPF\n- SNP_SVSM_CAPABLE\n- CCA_CAPABLE\n- SUSPEND_SAFE_FPR\n\n\nFor more information, see\nEnabling guest operating system features.\nCheck the Type enum for the list of possible values.\n</pre>\n\n<code>optional string type = 3575610;</code>\n\n@return The type.",
     :setter-doc
       "<pre>\nThe ID of a supported feature. To add multiple values, use commas to\nseparate values. Set to one or more of the following values:\n\n- VIRTIO_SCSI_MULTIQUEUE\n- WINDOWS\n- MULTI_IP_SUBNET\n- UEFI_COMPATIBLE\n- GVNIC\n- SEV_CAPABLE\n- SUSPEND_RESUME_COMPATIBLE\n- SEV_LIVE_MIGRATABLE_V2\n- SEV_SNP_CAPABLE\n- TDX_CAPABLE\n- IDPF\n- SNP_SVSM_CAPABLE\n- CCA_CAPABLE\n- SUSPEND_SAFE_FPR\n\n\nFor more information, see\nEnabling guest operating system features.\nCheck the Type enum for the list of possible values.\n</pre>\n\n<code>optional string type = 3575610;</code>\n\n@param value The type to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GuestOsFeature"
                          {:gcp.compute.v1/GuestOsFeature schema,
                           :gcp.compute.v1/GuestOsFeature.Type Type-schema})