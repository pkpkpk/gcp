;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.UpdateOrganizationIntelligenceConfigRequest
  {:doc
     "Request message to update the `IntelligenceConfig` resource associated with\nyour organization.\n\nProtobuf type `google.storage.control.v2.UpdateOrganizationIntelligenceConfigRequest`"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn
     "com.google.storage.control.v2.UpdateOrganizationIntelligenceConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798842901049
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842901049 :standard 1798842901050 :stress 1798842901051}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:01.085676188Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.storage.control.v2.IntelligenceConfig :as IntelligenceConfig])
  (:import [com.google.protobuf FieldMask]
           [com.google.storage.control.v2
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
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateOrganizationIntelligenceConfigRequest arg]
  (when arg
    (let [res (cond-> {:intelligenceConfig (IntelligenceConfig/to-edn
                                             (.getIntelligenceConfig arg)),
                       :updateMask (protobuf/FieldMask-to-edn (.getUpdateMask
                                                                arg))}
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict!
        :gcp.storage.control.v2/UpdateOrganizationIntelligenceConfigRequest
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message to update the `IntelligenceConfig` resource associated with\nyour organization.\n\nProtobuf type `google.storage.control.v2.UpdateOrganizationIntelligenceConfigRequest`",
    :gcp/category :protobuf-message,
    :gcp/key
      :gcp.storage.control.v2/UpdateOrganizationIntelligenceConfigRequest}
   [:intelligenceConfig
    {:doc
       "Required. The `IntelligenceConfig` resource to be updated.\n\n`.google.storage.control.v2.IntelligenceConfig intelligence_config = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.storage.control.v2/IntelligenceConfig]
   [:requestId
    {:optional true,
     :doc
       "Optional. The ID that uniquely identifies the request, preventing duplicate\nprocessing.\n\n`string request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateMask
    {:doc
       "Required. The `update_mask` that specifies the fields within the\n`IntelligenceConfig` resource that should be modified by this update. Only\nthe listed fields are updated.\n\n`.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry!
  "gcp.storage.control.v2.UpdateOrganizationIntelligenceConfigRequest"
  {:gcp.storage.control.v2/UpdateOrganizationIntelligenceConfigRequest schema})