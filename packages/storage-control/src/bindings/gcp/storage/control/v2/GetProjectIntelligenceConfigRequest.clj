;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.GetProjectIntelligenceConfigRequest
  {:doc
     "<pre>\nRequest message to get the `IntelligenceConfig` resource associated with your\nproject.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetProjectIntelligenceConfigRequest}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.GetProjectIntelligenceConfigRequest"
   :gcp.dev/certification
     {:base-seed 1797179989733
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797179989733 :standard 1797179989734 :stress 1797179989735}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T16:39:50.900255018Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 GetProjectIntelligenceConfigRequest
            GetProjectIntelligenceConfigRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetProjectIntelligenceConfigRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/GetProjectIntelligenceConfigRequest
                  arg
                  :from-edn)
  (let [builder (GetProjectIntelligenceConfigRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetProjectIntelligenceConfigRequest arg]
  {:post [(global/strict!
            :gcp.storage.control.v2/GetProjectIntelligenceConfigRequest
            %
            :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message to get the `IntelligenceConfig` resource associated with your\nproject.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetProjectIntelligenceConfigRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/GetProjectIntelligenceConfigRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the `IntelligenceConfig` resource associated with\nyour project.\n\nFormat: `projects/{id}/locations/global/intelligenceConfig`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the `IntelligenceConfig` resource associated with\nyour project.\n\nFormat: `projects/{id}/locations/global/intelligenceConfig`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.storage.control.v2.GetProjectIntelligenceConfigRequest"
  {:gcp.storage.control.v2/GetProjectIntelligenceConfigRequest schema})