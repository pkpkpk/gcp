;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.UpdateVPCSCConfigRequest
  {:doc
     "<pre>\nSets the VPCSC config of the project.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpdateVPCSCConfigRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.UpdateVPCSCConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798404309158
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404309158 :standard 1798404309159 :stress 1798404309160}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:45:10.562544502Z"}}
  (:require [gcp.artifact-registry.v1.VPCSCConfig :as VPCSCConfig]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 UpdateVPCSCConfigRequest
            UpdateVPCSCConfigRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateVPCSCConfigRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/UpdateVPCSCConfigRequest
                  arg
                  :from-edn)
  (let [builder (UpdateVPCSCConfigRequest/newBuilder)]
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (when (some? (get arg :vpcscConfig))
      (.setVpcscConfig builder (VPCSCConfig/from-edn (get arg :vpcscConfig))))
    (.build builder)))

(defn to-edn
  [^UpdateVPCSCConfigRequest arg]
  {:post [(global/strict! :gcp.artifact-registry.v1/UpdateVPCSCConfigRequest
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.hasUpdateMask arg) (assoc :updateMask
                             (protobuf/FieldMask-to-edn (.getUpdateMask arg)))
      (.hasVpcscConfig arg) (assoc :vpcscConfig
                              (VPCSCConfig/to-edn (.getVpcscConfig arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nSets the VPCSC config of the project.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.UpdateVPCSCConfigRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/UpdateVPCSCConfigRequest}
   [:updateMask
    {:optional true,
     :getter-doc
       "<pre>\nField mask to support partial updates.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nField mask to support partial updates.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]
   [:vpcscConfig
    {:optional true,
     :getter-doc
       "<pre>\nThe project config.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.VPCSCConfig vpcsc_config = 1;</code>\n\n@return The vpcscConfig.",
     :setter-doc
       "<pre>\nThe project config.\n</pre>\n\n<code>.google.devtools.artifactregistry.v1.VPCSCConfig vpcsc_config = 1;</code>"}
    :gcp.artifact-registry.v1/VPCSCConfig]])

(global/include-registry! "gcp.artifact-registry.v1.UpdateVPCSCConfigRequest"
                          {:gcp.artifact-registry.v1/UpdateVPCSCConfigRequest
                             schema})