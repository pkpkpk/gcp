;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SetIamPolicyImageRequest
  {:doc
     "A request message for Images.SetIamPolicy. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.SetIamPolicyImageRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.SetIamPolicyImageRequest"
   :gcp.dev/certification
     {:base-seed 1798842830234
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842830234 :standard 1798842830235 :stress 1798842830236}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:50.256937835Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.GlobalSetPolicyRequest :as GlobalSetPolicyRequest]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 SetIamPolicyImageRequest
            SetIamPolicyImageRequest$Builder]))

(declare from-edn to-edn)

(defn ^SetIamPolicyImageRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/SetIamPolicyImageRequest arg :from-edn)
  (let [builder (SetIamPolicyImageRequest/newBuilder)]
    (when (some? (get arg :globalSetPolicyRequestResource))
      (.setGlobalSetPolicyRequestResource
        builder
        (GlobalSetPolicyRequest/from-edn
          (get arg :globalSetPolicyRequestResource))))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :resource))
      (.setResource builder (get arg :resource)))
    (.build builder)))

(defn to-edn
  [^SetIamPolicyImageRequest arg]
  (when arg
    (let [res (cond-> {:globalSetPolicyRequestResource
                         (GlobalSetPolicyRequest/to-edn
                           (.getGlobalSetPolicyRequestResource arg)),
                       :project (.getProject arg),
                       :resource (.getResource arg)})]
      (global/strict! :gcp.compute.v1/SetIamPolicyImageRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Images.SetIamPolicy. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.SetIamPolicyImageRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SetIamPolicyImageRequest}
   [:globalSetPolicyRequestResource
    {:doc
       "The body resource for this request\n\n`.google.cloud.compute.v1.GlobalSetPolicyRequest global_set_policy_request_resource = 337048498 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.compute.v1/GlobalSetPolicyRequest]
   [:project
    {:doc
       "Project ID for this request.\n\n`string project = 227560217 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:resource
    {:doc
       "Name or id of the resource for this request.\n\n`string resource = 195806222 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.SetIamPolicyImageRequest"
                          {:gcp.compute.v1/SetIamPolicyImageRequest schema})