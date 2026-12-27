;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.GetIntelligenceFindingRequest
  {:doc
     "<pre>\nRequest message to get the `IntelligenceFinding` resource associated with a\nproject.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetIntelligenceFindingRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.GetIntelligenceFindingRequest"
   :gcp.dev/certification
     {:base-seed 1798410742295
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798410742295 :standard 1798410742296 :stress 1798410742297}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:32:26.350750829Z"}}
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