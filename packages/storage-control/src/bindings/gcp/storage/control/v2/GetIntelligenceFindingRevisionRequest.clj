;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.GetIntelligenceFindingRevisionRequest
  {:doc
     "<pre>\nRequest message to get the `IntelligenceFindingRevision` resource associated\nwith a project.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetIntelligenceFindingRevisionRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.GetIntelligenceFindingRevisionRequest"
   :gcp.dev/certification
     {:base-seed 1797254212031
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797254212031 :standard 1797254212032 :stress 1797254212033}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-14T13:16:52.866185425Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 GetIntelligenceFindingRevisionRequest
            GetIntelligenceFindingRevisionRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetIntelligenceFindingRevisionRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/GetIntelligenceFindingRevisionRequest
                  arg
                  :from-edn)
  (let [builder (GetIntelligenceFindingRevisionRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetIntelligenceFindingRevisionRequest arg]
  {:post [(global/strict!
            :gcp.storage.control.v2/GetIntelligenceFindingRevisionRequest
            %
            :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message to get the `IntelligenceFindingRevision` resource associated\nwith a project.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetIntelligenceFindingRevisionRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/GetIntelligenceFindingRevisionRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the `IntelligenceFindingRevision` resource.\n## Format:\n\n`projects/{project}/locations/{location}/intelligenceFindings/{intelligence_finding}/revisions/{revision}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the `IntelligenceFindingRevision` resource.\n## Format:\n\n`projects/{project}/locations/{location}/intelligenceFindings/{intelligence_finding}/revisions/{revision}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.storage.control.v2.GetIntelligenceFindingRevisionRequest"
  {:gcp.storage.control.v2/GetIntelligenceFindingRevisionRequest schema})