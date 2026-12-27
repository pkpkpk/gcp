;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.GetOrganizationIntelligenceConfigRequest
  {:doc
     "<pre>\nRequest message to get the `IntelligenceConfig` resource associated with your\norganization.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetOrganizationIntelligenceConfigRequest}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.GetOrganizationIntelligenceConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798410799553
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798410799553 :standard 1798410799554 :stress 1798410799555}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:33:22.963783564Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2
            GetOrganizationIntelligenceConfigRequest
            GetOrganizationIntelligenceConfigRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetOrganizationIntelligenceConfigRequest from-edn
  [arg]
  (global/strict!
    :gcp.storage.control.v2/GetOrganizationIntelligenceConfigRequest
    arg
    :from-edn)
  (let [builder (GetOrganizationIntelligenceConfigRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetOrganizationIntelligenceConfigRequest arg]
  {:post [(global/strict!
            :gcp.storage.control.v2/GetOrganizationIntelligenceConfigRequest
            %
            :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message to get the `IntelligenceConfig` resource associated with your\norganization.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetOrganizationIntelligenceConfigRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/GetOrganizationIntelligenceConfigRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the `IntelligenceConfig` resource associated with\nyour organization.\n\nFormat: `organizations/{org_id}/locations/global/intelligenceConfig`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the `IntelligenceConfig` resource associated with\nyour organization.\n\nFormat: `organizations/{org_id}/locations/global/intelligenceConfig`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.storage.control.v2.GetOrganizationIntelligenceConfigRequest"
  {:gcp.storage.control.v2/GetOrganizationIntelligenceConfigRequest schema})