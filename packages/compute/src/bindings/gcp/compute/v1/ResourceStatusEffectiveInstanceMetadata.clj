;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ResourceStatusEffectiveInstanceMetadata
  {:doc
     "<pre>\nEffective values of predefined metadata keys for an instance.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ResourceStatusEffectiveInstanceMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ResourceStatusEffectiveInstanceMetadata"
   :gcp.dev/certification
     {:base-seed 1798810100209
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810100209 :standard 1798810100210 :stress 1798810100211}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:20.213538807Z"}}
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
      "<pre>\nEffective values of predefined metadata keys for an instance.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ResourceStatusEffectiveInstanceMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ResourceStatusEffectiveInstanceMetadata}
   [:blockProjectSshKeysMetadataValue
    {:optional true,
     :getter-doc
       "<pre>\nEffective block-project-ssh-keys value at Instance level.\n</pre>\n\n<code>optional bool block_project_ssh_keys_metadata_value = 338623101;</code>\n\n@return The blockProjectSshKeysMetadataValue.",
     :setter-doc
       "<pre>\nEffective block-project-ssh-keys value at Instance level.\n</pre>\n\n<code>optional bool block_project_ssh_keys_metadata_value = 338623101;</code>\n\n@param value The blockProjectSshKeysMetadataValue to set.\n@return This builder for chaining."}
    :boolean]
   [:enableGuestAttributesMetadataValue
    {:optional true,
     :getter-doc
       "<pre>\nEffective enable-guest-attributes value at Instance level.\n</pre>\n\n<code>optional bool enable_guest_attributes_metadata_value = 420155878;</code>\n\n@return The enableGuestAttributesMetadataValue.",
     :setter-doc
       "<pre>\nEffective enable-guest-attributes value at Instance level.\n</pre>\n\n<code>optional bool enable_guest_attributes_metadata_value = 420155878;</code>\n\n@param value The enableGuestAttributesMetadataValue to set.\n@return This builder for chaining."}
    :boolean]
   [:enableOsInventoryMetadataValue
    {:optional true,
     :getter-doc
       "<pre>\nEffective enable-os-inventory value at Instance level.\n</pre>\n\n<code>optional bool enable_os_inventory_metadata_value = 371752675;</code>\n\n@return The enableOsInventoryMetadataValue.",
     :setter-doc
       "<pre>\nEffective enable-os-inventory value at Instance level.\n</pre>\n\n<code>optional bool enable_os_inventory_metadata_value = 371752675;</code>\n\n@param value The enableOsInventoryMetadataValue to set.\n@return This builder for chaining."}
    :boolean]
   [:enableOsconfigMetadataValue
    {:optional true,
     :getter-doc
       "<pre>\nEffective enable-osconfig value at Instance level.\n</pre>\n\n<code>optional bool enable_osconfig_metadata_value = 502966494;</code>\n\n@return The enableOsconfigMetadataValue.",
     :setter-doc
       "<pre>\nEffective enable-osconfig value at Instance level.\n</pre>\n\n<code>optional bool enable_osconfig_metadata_value = 502966494;</code>\n\n@param value The enableOsconfigMetadataValue to set.\n@return This builder for chaining."}
    :boolean]
   [:enableOsloginMetadataValue
    {:optional true,
     :getter-doc
       "<pre>\nEffective enable-oslogin value at Instance level.\n</pre>\n\n<code>optional bool enable_oslogin_metadata_value = 216603159;</code>\n\n@return The enableOsloginMetadataValue.",
     :setter-doc
       "<pre>\nEffective enable-oslogin value at Instance level.\n</pre>\n\n<code>optional bool enable_oslogin_metadata_value = 216603159;</code>\n\n@param value The enableOsloginMetadataValue to set.\n@return This builder for chaining."}
    :boolean]
   [:gceContainerDeclarationMetadataValue
    {:optional true,
     :getter-doc
       "<pre>\nEffective gce-container-declaration value at Instance level.\n</pre>\n\n<code>optional bool gce_container_declaration_metadata_value = 219617210;</code>\n\n@return The gceContainerDeclarationMetadataValue.",
     :setter-doc
       "<pre>\nEffective gce-container-declaration value at Instance level.\n</pre>\n\n<code>optional bool gce_container_declaration_metadata_value = 219617210;</code>\n\n@param value The gceContainerDeclarationMetadataValue to set.\n@return This builder for chaining."}
    :boolean]
   [:serialPortEnableMetadataValue
    {:optional true,
     :getter-doc
       "<pre>\nEffective serial-port-enable value at Instance level.\n</pre>\n\n<code>optional bool serial_port_enable_metadata_value = 430536330;</code>\n\n@return The serialPortEnableMetadataValue.",
     :setter-doc
       "<pre>\nEffective serial-port-enable value at Instance level.\n</pre>\n\n<code>optional bool serial_port_enable_metadata_value = 430536330;</code>\n\n@param value The serialPortEnableMetadataValue to set.\n@return This builder for chaining."}
    :boolean]
   [:serialPortLoggingEnableMetadataValue
    {:optional true,
     :getter-doc
       "<pre>\nEffective serial-port-logging-enable value at Instance level.\n</pre>\n\n<code>optional bool serial_port_logging_enable_metadata_value = 311813290;</code>\n\n@return The serialPortLoggingEnableMetadataValue.",
     :setter-doc
       "<pre>\nEffective serial-port-logging-enable value at Instance level.\n</pre>\n\n<code>optional bool serial_port_logging_enable_metadata_value = 311813290;</code>\n\n@param value The serialPortLoggingEnableMetadataValue to set.\n@return This builder for chaining."}
    :boolean]
   [:vmDnsSettingMetadataValue
    {:optional true,
     :getter-doc
       "<pre>\nEffective VM DNS setting at Instance level.\n</pre>\n\n<code>optional string vm_dns_setting_metadata_value = 411127950;</code>\n\n@return The vmDnsSettingMetadataValue.",
     :setter-doc
       "<pre>\nEffective VM DNS setting at Instance level.\n</pre>\n\n<code>optional string vm_dns_setting_metadata_value = 411127950;</code>\n\n@param value The vmDnsSettingMetadataValue to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.ResourceStatusEffectiveInstanceMetadata"
  {:gcp.compute.v1/ResourceStatusEffectiveInstanceMetadata schema})