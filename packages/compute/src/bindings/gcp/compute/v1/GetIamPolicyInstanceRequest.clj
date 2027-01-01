;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetIamPolicyInstanceRequest
  {:doc
     "<pre>\nA request message for Instances.GetIamPolicy. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GetIamPolicyInstanceRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetIamPolicyInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798810099223
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810099223 :standard 1798810099224 :stress 1798810099225}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:19.227700350Z"}}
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
      "<pre>\nA request message for Instances.GetIamPolicy. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GetIamPolicyInstanceRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetIamPolicyInstanceRequest}
   [:optionsRequestedPolicyVersion
    {:optional true,
     :getter-doc
       "<pre>\nRequested IAM Policy version.\n</pre>\n\n<code>optional int32 options_requested_policy_version = 499220029;</code>\n\n@return The optionsRequestedPolicyVersion.",
     :setter-doc
       "<pre>\nRequested IAM Policy version.\n</pre>\n\n<code>optional int32 options_requested_policy_version = 499220029;</code>\n\n@param value The optionsRequestedPolicyVersion to set.\n@return This builder for chaining."}
    :i32]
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
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GetIamPolicyInstanceRequest"
                          {:gcp.compute.v1/GetIamPolicyInstanceRequest schema})