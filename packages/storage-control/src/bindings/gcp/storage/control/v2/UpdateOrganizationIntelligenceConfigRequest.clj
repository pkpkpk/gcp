;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.UpdateOrganizationIntelligenceConfigRequest
  {:doc
     "<pre>\nRequest message to update the `IntelligenceConfig` resource associated with\nyour organization.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.UpdateOrganizationIntelligenceConfigRequest}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn
     "com.google.storage.control.v2.UpdateOrganizationIntelligenceConfigRequest"
   :gcp.dev/certification
     {:base-seed 1797254214365
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797254214365 :standard 1797254214366 :stress 1797254214367}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-14T13:16:55.313482344Z"}}
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.IntelligenceConfig :as IntelligenceConfig])
  (:import [com.google.storage.control.v2
            UpdateOrganizationIntelligenceConfigRequest
            UpdateOrganizationIntelligenceConfigRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdateOrganizationIntelligenceConfigRequest from-edn
  [arg]
  (global/strict!
    :gcp.storage.control.v2/UpdateOrganizationIntelligenceConfigRequest
    arg
    :from-edn)
  (let [builder (UpdateOrganizationIntelligenceConfigRequest/newBuilder)]
    (when (some? (get arg :intelligenceConfig))
      (.setIntelligenceConfig builder
                              (IntelligenceConfig/from-edn
                                (get arg :intelligenceConfig))))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^UpdateOrganizationIntelligenceConfigRequest arg]
  {:post [(global/strict!
            :gcp.storage.control.v2/UpdateOrganizationIntelligenceConfigRequest
            %
            :to-edn)]}
  (when arg
    (cond-> {:intelligenceConfig (IntelligenceConfig/to-edn
                                   (.getIntelligenceConfig arg))}
      (some->> (.getRequestId arg)
               (not= ""))
        (assoc :requestId (.getRequestId arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message to update the `IntelligenceConfig` resource associated with\nyour organization.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.UpdateOrganizationIntelligenceConfigRequest}",
    :gcp/category :protobuf-message,
    :gcp/key
      :gcp.storage.control.v2/UpdateOrganizationIntelligenceConfigRequest}
   [:intelligenceConfig
    {:getter-doc
       "<pre>\nRequired. The `IntelligenceConfig` resource to be updated.\n</pre>\n\n<code>\n.google.storage.control.v2.IntelligenceConfig intelligence_config = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The intelligenceConfig.",
     :setter-doc
       "<pre>\nRequired. The `IntelligenceConfig` resource to be updated.\n</pre>\n\n<code>\n.google.storage.control.v2.IntelligenceConfig intelligence_config = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.storage.control.v2/IntelligenceConfig]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The ID that uniquely identifies the request, preventing duplicate\nprocessing.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. The ID that uniquely identifies the request, preventing duplicate\nprocessing.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.storage.control.v2.UpdateOrganizationIntelligenceConfigRequest"
  {:gcp.storage.control.v2/UpdateOrganizationIntelligenceConfigRequest schema})