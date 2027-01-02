;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetIamPolicyInstanceRequest
  {:doc
     "A request message for Instances.GetIamPolicy. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetIamPolicyInstanceRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetIamPolicyInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798842825572
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842825572 :standard 1798842825573 :stress 1798842825574}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:45.576745296Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetIamPolicyInstanceRequest
            GetIamPolicyInstanceRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetIamPolicyInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetIamPolicyInstanceRequest arg :from-edn)
  (let [builder (GetIamPolicyInstanceRequest/newBuilder)]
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
  [^GetIamPolicyInstanceRequest arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg),
                       :resource (.getResource arg),
                       :zone (.getZone arg)}
                (.hasOptionsRequestedPolicyVersion arg)
                  (assoc :optionsRequestedPolicyVersion
                    (.getOptionsRequestedPolicyVersion arg)))]
      (global/strict! :gcp.compute.v1/GetIamPolicyInstanceRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Instances.GetIamPolicy. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetIamPolicyInstanceRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetIamPolicyInstanceRequest}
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

(global/include-registry! "gcp.compute.v1.GetIamPolicyInstanceRequest"
                          {:gcp.compute.v1/GetIamPolicyInstanceRequest schema})