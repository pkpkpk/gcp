;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.UpdateVPCSCConfigRequest
  {:doc
     "Sets the VPCSC config of the project.\n\nProtobuf type `google.devtools.artifactregistry.v1.UpdateVPCSCConfigRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.UpdateVPCSCConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798842801633
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842801633 :standard 1798842801634 :stress 1798842801635}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:21.641026742Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg)))
                (.hasVpcscConfig arg) (assoc :vpcscConfig
                                        (VPCSCConfig/to-edn (.getVpcscConfig
                                                              arg))))]
      (global/strict! :gcp.artifact-registry.v1/UpdateVPCSCConfigRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Sets the VPCSC config of the project.\n\nProtobuf type `google.devtools.artifactregistry.v1.UpdateVPCSCConfigRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/UpdateVPCSCConfigRequest}
   [:updateMask
    {:optional true,
     :doc
       "Field mask to support partial updates.\n\n`.google.protobuf.FieldMask update_mask = 2;`"}
    :gcp.foreign.com.google.protobuf/FieldMask]
   [:vpcscConfig
    {:optional true,
     :doc
       "The project config.\n\n`.google.devtools.artifactregistry.v1.VPCSCConfig vpcsc_config = 1;`"}
    :gcp.artifact-registry.v1/VPCSCConfig]])

(global/include-registry! "gcp.artifact-registry.v1.UpdateVPCSCConfigRequest"
                          {:gcp.artifact-registry.v1/UpdateVPCSCConfigRequest
                             schema})