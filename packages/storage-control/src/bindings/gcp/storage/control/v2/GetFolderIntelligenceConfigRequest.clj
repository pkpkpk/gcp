;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.GetFolderIntelligenceConfigRequest
  {:doc
     "<pre>\nRequest message to get the `IntelligenceConfig` resource associated with your\nfolder.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetFolderIntelligenceConfigRequest}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.GetFolderIntelligenceConfigRequest"
   :gcp.dev/certification
     {:base-seed 1797179983498
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797179983498 :standard 1797179983499 :stress 1797179983500}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T16:39:44.668117478Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 GetFolderIntelligenceConfigRequest
            GetFolderIntelligenceConfigRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetFolderIntelligenceConfigRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/GetFolderIntelligenceConfigRequest
                  arg
                  :from-edn)
  (let [builder (GetFolderIntelligenceConfigRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetFolderIntelligenceConfigRequest arg]
  {:post [(global/strict!
            :gcp.storage.control.v2/GetFolderIntelligenceConfigRequest
            %
            :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message to get the `IntelligenceConfig` resource associated with your\nfolder.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetFolderIntelligenceConfigRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/GetFolderIntelligenceConfigRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the `IntelligenceConfig` resource associated with\nyour folder.\n\nFormat: `folders/{id}/locations/global/intelligenceConfig`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the `IntelligenceConfig` resource associated with\nyour folder.\n\nFormat: `folders/{id}/locations/global/intelligenceConfig`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.storage.control.v2.GetFolderIntelligenceConfigRequest"
  {:gcp.storage.control.v2/GetFolderIntelligenceConfigRequest schema})