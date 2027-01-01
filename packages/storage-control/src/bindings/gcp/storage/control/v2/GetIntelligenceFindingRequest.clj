;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.GetIntelligenceFindingRequest
  {:doc
     "<pre>\nRequest message to get the `IntelligenceFinding` resource associated with a\nproject.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetIntelligenceFindingRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.GetIntelligenceFindingRequest"
   :gcp.dev/certification
     {:base-seed 1798637270105
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637270105 :standard 1798637270106 :stress 1798637270107}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:50.107976229Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.storage.control.v2/GetIntelligenceFindingRequest
                      res
                      :to-edn)
      res)))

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