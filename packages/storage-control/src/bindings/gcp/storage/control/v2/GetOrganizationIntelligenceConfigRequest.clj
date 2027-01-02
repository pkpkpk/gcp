;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.GetOrganizationIntelligenceConfigRequest
  {:doc
     "Request message to get the `IntelligenceConfig` resource associated with your\norganization.\n\nProtobuf type `google.storage.control.v2.GetOrganizationIntelligenceConfigRequest`"
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.GetOrganizationIntelligenceConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798842901835
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842901835 :standard 1798842901836 :stress 1798842901837}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:01.839081317Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict!
        :gcp.storage.control.v2/GetOrganizationIntelligenceConfigRequest
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message to get the `IntelligenceConfig` resource associated with your\norganization.\n\nProtobuf type `google.storage.control.v2.GetOrganizationIntelligenceConfigRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/GetOrganizationIntelligenceConfigRequest}
   [:name
    {:doc
       "Required. The name of the `IntelligenceConfig` resource associated with\nyour organization.\n\nFormat: `organizations/{org_id}/locations/global/intelligenceConfig`\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.storage.control.v2.GetOrganizationIntelligenceConfigRequest"
  {:gcp.storage.control.v2/GetOrganizationIntelligenceConfigRequest schema})