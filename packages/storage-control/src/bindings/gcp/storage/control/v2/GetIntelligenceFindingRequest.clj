;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.GetIntelligenceFindingRequest
  {:doc
     "<pre>\nRequest message to get the `IntelligenceFinding` resource associated with a\nproject.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetIntelligenceFindingRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.GetIntelligenceFindingRequest"
   :gcp.dev/certification
     {:base-seed 1797179985046
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797179985046 :standard 1797179985047 :stress 1797179985048}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T16:39:46.209304811Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 GetIntelligenceFindingRequest
            GetIntelligenceFindingRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetIntelligenceFindingRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/GetIntelligenceFindingRequest
                  arg
                  :from-edn)
  (let [builder (GetIntelligenceFindingRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetIntelligenceFindingRequest arg]
  {:post [(global/strict! :gcp.storage.control.v2/GetIntelligenceFindingRequest
                          %
                          :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message to get the `IntelligenceFinding` resource associated with a\nproject.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetIntelligenceFindingRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/GetIntelligenceFindingRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the `IntelligenceFinding` resource.\n\nFormat:\n`projects/{project}/locations/{location}/intelligenceFindings/{intelligence_finding}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the `IntelligenceFinding` resource.\n\nFormat:\n`projects/{project}/locations/{location}/intelligenceFindings/{intelligence_finding}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.GetIntelligenceFindingRequest"
                          {:gcp.storage.control.v2/GetIntelligenceFindingRequest
                             schema})