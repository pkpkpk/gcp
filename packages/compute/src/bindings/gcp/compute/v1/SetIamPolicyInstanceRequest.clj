;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SetIamPolicyInstanceRequest
  {:doc
     "<pre>\nA request message for Instances.SetIamPolicy. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SetIamPolicyInstanceRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.SetIamPolicyInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798810102491
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810102491 :standard 1798810102492 :stress 1798810102493}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:22.510993294Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.ZoneSetPolicyRequest :as ZoneSetPolicyRequest]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 SetIamPolicyInstanceRequest
            SetIamPolicyInstanceRequest$Builder]))

(declare from-edn to-edn)

(defn ^SetIamPolicyInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/SetIamPolicyInstanceRequest arg :from-edn)
  (let [builder (SetIamPolicyInstanceRequest/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :resource))
      (.setResource builder (get arg :resource)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (when (some? (get arg :zoneSetPolicyRequestResource))
      (.setZoneSetPolicyRequestResource builder
                                        (ZoneSetPolicyRequest/from-edn
                                          (get arg
                                               :zoneSetPolicyRequestResource))))
    (.build builder)))

(defn to-edn
  [^SetIamPolicyInstanceRequest arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg),
                       :resource (.getResource arg),
                       :zone (.getZone arg),
                       :zoneSetPolicyRequestResource
                         (ZoneSetPolicyRequest/to-edn
                           (.getZoneSetPolicyRequestResource arg))})]
      (global/strict! :gcp.compute.v1/SetIamPolicyInstanceRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA request message for Instances.SetIamPolicy. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SetIamPolicyInstanceRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SetIamPolicyInstanceRequest}
   [:project
    {:getter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>string project = 227560217 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The project.",
     :setter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>string project = 227560217 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The project to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:resource
    {:getter-doc
       "<pre>\nName or id of the resource for this request.\n</pre>\n\n<code>string resource = 195806222 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The resource.",
     :setter-doc
       "<pre>\nName or id of the resource for this request.\n</pre>\n\n<code>string resource = 195806222 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The resource to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:zone
    {:getter-doc
       "<pre>\nThe name of the zone for this request.\n</pre>\n\n<code>string zone = 3744684 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The zone.",
     :setter-doc
       "<pre>\nThe name of the zone for this request.\n</pre>\n\n<code>string zone = 3744684 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The zone to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:zoneSetPolicyRequestResource
    {:getter-doc
       "<pre>\nThe body resource for this request\n</pre>\n\n<code>\n.google.cloud.compute.v1.ZoneSetPolicyRequest zone_set_policy_request_resource = 382082107 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The zoneSetPolicyRequestResource.",
     :setter-doc
       "<pre>\nThe body resource for this request\n</pre>\n\n<code>\n.google.cloud.compute.v1.ZoneSetPolicyRequest zone_set_policy_request_resource = 382082107 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.compute.v1/ZoneSetPolicyRequest]])

(global/include-registry! "gcp.compute.v1.SetIamPolicyInstanceRequest"
                          {:gcp.compute.v1/SetIamPolicyInstanceRequest schema})