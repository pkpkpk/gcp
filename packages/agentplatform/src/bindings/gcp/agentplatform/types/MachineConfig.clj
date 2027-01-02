;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.MachineConfig
  {:doc "The machine config of the code execution environment."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.MachineConfig"
   :gcp.dev/certification
     {:base-seed 1798888671816
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671816 :standard 1798888671817 :stress 1798888671818}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:51.818814488Z"}}
  (:refer-clojure :only [declare defn let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types MachineConfig
            MachineConfig$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for MachineConfig.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.agentplatform.types/MachineConfig.Known}
   "MACHINE_CONFIG_UNSPECIFIED" "MACHINE_CONFIG_VCPU4_RAM4GIB"])

(defn ^MachineConfig from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/MachineConfig arg :from-edn)
  (MachineConfig. arg))

(defn to-edn
  [^MachineConfig arg]
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.agentplatform.types/MachineConfig res :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "The machine config of the code execution environment.",
    :gcp/category :string-enum,
    :gcp/key :gcp.agentplatform.types/MachineConfig}
   "MACHINE_CONFIG_UNSPECIFIED" "MACHINE_CONFIG_VCPU4_RAM4GIB"])

(global/include-registry! "gcp.agentplatform.types.MachineConfig"
                          {:gcp.agentplatform.types/MachineConfig schema,
                           :gcp.agentplatform.types/MachineConfig.Known
                             Known-schema})