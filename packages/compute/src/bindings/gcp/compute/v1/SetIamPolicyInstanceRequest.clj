;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SetIamPolicyInstanceRequest
  {:doc
     "A request message for Instances.SetIamPolicy. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.SetIamPolicyInstanceRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.SetIamPolicyInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798842829034
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842829034 :standard 1798842829035 :stress 1798842829036}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:49.055186472Z"}}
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
      "A request message for Instances.SetIamPolicy. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.SetIamPolicyInstanceRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SetIamPolicyInstanceRequest}
   [:project
    {:doc
       "Project ID for this request.\n\n`string project = 227560217 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:resource
    {:doc
       "Name or id of the resource for this request.\n\n`string resource = 195806222 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:zone
    {:doc
       "The name of the zone for this request.\n\n`string zone = 3744684 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:zoneSetPolicyRequestResource
    {:doc
       "The body resource for this request\n\n`.google.cloud.compute.v1.ZoneSetPolicyRequest zone_set_policy_request_resource = 382082107 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.compute.v1/ZoneSetPolicyRequest]])

(global/include-registry! "gcp.compute.v1.SetIamPolicyInstanceRequest"
                          {:gcp.compute.v1/SetIamPolicyInstanceRequest schema})