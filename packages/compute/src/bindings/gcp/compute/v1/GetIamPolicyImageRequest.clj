;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetIamPolicyImageRequest
  {:doc
     "A request message for Images.GetIamPolicy. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetIamPolicyImageRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetIamPolicyImageRequest"
   :gcp.dev/certification
     {:base-seed 1798842830286
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842830286 :standard 1798842830287 :stress 1798842830288}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:50.290551149Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetIamPolicyImageRequest
            GetIamPolicyImageRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetIamPolicyImageRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetIamPolicyImageRequest arg :from-edn)
  (let [builder (GetIamPolicyImageRequest/newBuilder)]
    (when (some? (get arg :optionsRequestedPolicyVersion))
      (.setOptionsRequestedPolicyVersion
        builder
        (int (get arg :optionsRequestedPolicyVersion))))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :resource))
      (.setResource builder (get arg :resource)))
    (.build builder)))

(defn to-edn
  [^GetIamPolicyImageRequest arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg), :resource (.getResource arg)}
                (.hasOptionsRequestedPolicyVersion arg)
                  (assoc :optionsRequestedPolicyVersion
                    (.getOptionsRequestedPolicyVersion arg)))]
      (global/strict! :gcp.compute.v1/GetIamPolicyImageRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Images.GetIamPolicy. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.GetIamPolicyImageRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetIamPolicyImageRequest}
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
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GetIamPolicyImageRequest"
                          {:gcp.compute.v1/GetIamPolicyImageRequest schema})