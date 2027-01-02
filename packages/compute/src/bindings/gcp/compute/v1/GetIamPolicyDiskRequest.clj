;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetIamPolicyDiskRequest
  {:doc
     "A request message for Disks.GetIamPolicy. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetIamPolicyDiskRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetIamPolicyDiskRequest"
   :gcp.dev/certification
     {:base-seed 1798842835229
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842835229 :standard 1798842835230 :stress 1798842835231}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:55.233419730Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetIamPolicyDiskRequest
            GetIamPolicyDiskRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetIamPolicyDiskRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetIamPolicyDiskRequest arg :from-edn)
  (let [builder (GetIamPolicyDiskRequest/newBuilder)]
    (when (some? (get arg :optionsRequestedPolicyVersion))
      (.setOptionsRequestedPolicyVersion
        builder
        (int (get arg :optionsRequestedPolicyVersion))))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :resource))
      (.setResource builder (get arg :resource)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^GetIamPolicyDiskRequest arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg),
                       :resource (.getResource arg),
                       :zone (.getZone arg)}
                (.hasOptionsRequestedPolicyVersion arg)
                  (assoc :optionsRequestedPolicyVersion
                    (.getOptionsRequestedPolicyVersion arg)))]
      (global/strict! :gcp.compute.v1/GetIamPolicyDiskRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Disks.GetIamPolicy. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetIamPolicyDiskRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetIamPolicyDiskRequest}
   [:optionsRequestedPolicyVersion
    {:optional true,
     :doc
       "Requested IAM Policy version.\n\n`optional int32 options_requested_policy_version = 499220029;`"}
    :i32]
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
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GetIamPolicyDiskRequest"
                          {:gcp.compute.v1/GetIamPolicyDiskRequest schema})