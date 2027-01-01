;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.UpdateFolderIntelligenceConfigRequest
  {:doc
     "<pre>\nRequest message to update the `IntelligenceConfig` resource associated with\nyour folder.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.UpdateFolderIntelligenceConfigRequest}"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.UpdateFolderIntelligenceConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798637271207
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637271207 :standard 1798637271208 :stress 1798637271209}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:51.239204848Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.storage.control.v2.IntelligenceConfig :as IntelligenceConfig])
  (:import [com.google.protobuf FieldMask]
           [com.google.storage.control.v2 UpdateFolderIntelligenceConfigRequest
            UpdateFolderIntelligenceConfigRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdateFolderIntelligenceConfigRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/UpdateFolderIntelligenceConfigRequest
                  arg
                  :from-edn)
  (let [builder (UpdateFolderIntelligenceConfigRequest/newBuilder)]
    (when (some? (get arg :intelligenceConfig))
      (.setIntelligenceConfig builder
                              (IntelligenceConfig/from-edn
                                (get arg :intelligenceConfig))))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateFolderIntelligenceConfigRequest arg]
  (when arg
    (let [res (cond-> {:intelligenceConfig (IntelligenceConfig/to-edn
                                             (.getIntelligenceConfig arg)),
                       :updateMask (protobuf/FieldMask-to-edn (.getUpdateMask
                                                                arg))}
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict!
        :gcp.storage.control.v2/UpdateFolderIntelligenceConfigRequest
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message to update the `IntelligenceConfig` resource associated with\nyour folder.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.UpdateFolderIntelligenceConfigRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/UpdateFolderIntelligenceConfigRequest}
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
    [:string {:min 1, :gen/max 1}]]
   [:updateMask
    {:getter-doc
       "<pre>\nRequired. The `update_mask` that specifies the fields within the\n`IntelligenceConfig` resource that should be modified by this update. Only\nthe listed fields are updated.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nRequired. The `update_mask` that specifies the fields within the\n`IntelligenceConfig` resource that should be modified by this update. Only\nthe listed fields are updated.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry!
  "gcp.storage.control.v2.UpdateFolderIntelligenceConfigRequest"
  {:gcp.storage.control.v2/UpdateFolderIntelligenceConfigRequest schema})