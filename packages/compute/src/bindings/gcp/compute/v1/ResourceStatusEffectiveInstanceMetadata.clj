;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ResourceStatusEffectiveInstanceMetadata
  {:doc
     "Effective values of predefined metadata keys for an instance.\n\nProtobuf type `google.cloud.compute.v1.ResourceStatusEffectiveInstanceMetadata`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ResourceStatusEffectiveInstanceMetadata"
   :gcp.dev/certification
     {:base-seed 1798842826655
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842826655 :standard 1798842826656 :stress 1798842826657}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:46.659441679Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ResourceStatusEffectiveInstanceMetadata
            ResourceStatusEffectiveInstanceMetadata$Builder]))

(declare from-edn to-edn)

(defn ^ResourceStatusEffectiveInstanceMetadata from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ResourceStatusEffectiveInstanceMetadata
                  arg
                  :from-edn)
  (let [builder (ResourceStatusEffectiveInstanceMetadata/newBuilder)]
    (when (some? (get arg :blockProjectSshKeysMetadataValue))
      (.setBlockProjectSshKeysMetadataValue
        builder
        (get arg :blockProjectSshKeysMetadataValue)))
    (when (some? (get arg :enableGuestAttributesMetadataValue))
      (.setEnableGuestAttributesMetadataValue
        builder
        (get arg :enableGuestAttributesMetadataValue)))
    (when (some? (get arg :enableOsInventoryMetadataValue))
      (.setEnableOsInventoryMetadataValue
        builder
        (get arg :enableOsInventoryMetadataValue)))
    (when (some? (get arg :enableOsconfigMetadataValue))
      (.setEnableOsconfigMetadataValue builder
                                       (get arg :enableOsconfigMetadataValue)))
    (when (some? (get arg :enableOsloginMetadataValue))
      (.setEnableOsloginMetadataValue builder
                                      (get arg :enableOsloginMetadataValue)))
    (when (some? (get arg :gceContainerDeclarationMetadataValue))
      (.setGceContainerDeclarationMetadataValue
        builder
        (get arg :gceContainerDeclarationMetadataValue)))
    (when (some? (get arg :serialPortEnableMetadataValue))
      (.setSerialPortEnableMetadataValue builder
                                         (get arg
                                              :serialPortEnableMetadataValue)))
    (when (some? (get arg :serialPortLoggingEnableMetadataValue))
      (.setSerialPortLoggingEnableMetadataValue
        builder
        (get arg :serialPortLoggingEnableMetadataValue)))
    (when (some? (get arg :vmDnsSettingMetadataValue))
      (.setVmDnsSettingMetadataValue builder
                                     (get arg :vmDnsSettingMetadataValue)))
    (.build builder)))

(defn to-edn
  [^ResourceStatusEffectiveInstanceMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.hasBlockProjectSshKeysMetadataValue arg)
                  (assoc :blockProjectSshKeysMetadataValue
                    (.getBlockProjectSshKeysMetadataValue arg))
                (.hasEnableGuestAttributesMetadataValue arg)
                  (assoc :enableGuestAttributesMetadataValue
                    (.getEnableGuestAttributesMetadataValue arg))
                (.hasEnableOsInventoryMetadataValue arg)
                  (assoc :enableOsInventoryMetadataValue
                    (.getEnableOsInventoryMetadataValue arg))
                (.hasEnableOsconfigMetadataValue arg)
                  (assoc :enableOsconfigMetadataValue
                    (.getEnableOsconfigMetadataValue arg))
                (.hasEnableOsloginMetadataValue arg)
                  (assoc :enableOsloginMetadataValue
                    (.getEnableOsloginMetadataValue arg))
                (.hasGceContainerDeclarationMetadataValue arg)
                  (assoc :gceContainerDeclarationMetadataValue
                    (.getGceContainerDeclarationMetadataValue arg))
                (.hasSerialPortEnableMetadataValue arg)
                  (assoc :serialPortEnableMetadataValue
                    (.getSerialPortEnableMetadataValue arg))
                (.hasSerialPortLoggingEnableMetadataValue arg)
                  (assoc :serialPortLoggingEnableMetadataValue
                    (.getSerialPortLoggingEnableMetadataValue arg))
                (.hasVmDnsSettingMetadataValue arg)
                  (assoc :vmDnsSettingMetadataValue
                    (.getVmDnsSettingMetadataValue arg)))]
      (global/strict! :gcp.compute.v1/ResourceStatusEffectiveInstanceMetadata
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Effective values of predefined metadata keys for an instance.\n\nProtobuf type `google.cloud.compute.v1.ResourceStatusEffectiveInstanceMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ResourceStatusEffectiveInstanceMetadata}
   [:blockProjectSshKeysMetadataValue
    {:optional true,
     :doc
       "Effective block-project-ssh-keys value at Instance level.\n\n`optional bool block_project_ssh_keys_metadata_value = 338623101;`"}
    :boolean]
   [:enableGuestAttributesMetadataValue
    {:optional true,
     :doc
       "Effective enable-guest-attributes value at Instance level.\n\n`optional bool enable_guest_attributes_metadata_value = 420155878;`"}
    :boolean]
   [:enableOsInventoryMetadataValue
    {:optional true,
     :doc
       "Effective enable-os-inventory value at Instance level.\n\n`optional bool enable_os_inventory_metadata_value = 371752675;`"}
    :boolean]
   [:enableOsconfigMetadataValue
    {:optional true,
     :doc
       "Effective enable-osconfig value at Instance level.\n\n`optional bool enable_osconfig_metadata_value = 502966494;`"}
    :boolean]
   [:enableOsloginMetadataValue
    {:optional true,
     :doc
       "Effective enable-oslogin value at Instance level.\n\n`optional bool enable_oslogin_metadata_value = 216603159;`"}
    :boolean]
   [:gceContainerDeclarationMetadataValue
    {:optional true,
     :doc
       "Effective gce-container-declaration value at Instance level.\n\n`optional bool gce_container_declaration_metadata_value = 219617210;`"}
    :boolean]
   [:serialPortEnableMetadataValue
    {:optional true,
     :doc
       "Effective serial-port-enable value at Instance level.\n\n`optional bool serial_port_enable_metadata_value = 430536330;`"}
    :boolean]
   [:serialPortLoggingEnableMetadataValue
    {:optional true,
     :doc
       "Effective serial-port-logging-enable value at Instance level.\n\n`optional bool serial_port_logging_enable_metadata_value = 311813290;`"}
    :boolean]
   [:vmDnsSettingMetadataValue
    {:optional true,
     :doc
       "Effective VM DNS setting at Instance level.\n\n`optional string vm_dns_setting_metadata_value = 411127950;`"}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.ResourceStatusEffectiveInstanceMetadata"
  {:gcp.compute.v1/ResourceStatusEffectiveInstanceMetadata schema})