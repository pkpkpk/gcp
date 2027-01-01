;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.GetIntelligenceFindingRevisionRequest
  {:doc
     "<pre>\nRequest message to get the `IntelligenceFindingRevision` resource associated\nwith a project.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.GetIntelligenceFindingRevisionRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.GetIntelligenceFindingRevisionRequest"
   :gcp.dev/certification
     {:base-seed 1798637269896
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637269896 :standard 1798637269897 :stress 1798637269898}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:49.899279260Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict!
        :gcp.storage.control.v2/GetIntelligenceFindingRevisionRequest
        res
        :to-edn)
      res)))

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