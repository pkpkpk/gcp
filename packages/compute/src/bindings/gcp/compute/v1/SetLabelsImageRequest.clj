;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SetLabelsImageRequest
  {:doc
     "A request message for Images.SetLabels. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.SetLabelsImageRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.SetLabelsImageRequest"
   :gcp.dev/certification
     {:base-seed 1798842832636
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842832636 :standard 1798842832637 :stress 1798842832638}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:52.646314791Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.GlobalSetLabelsRequest :as GlobalSetLabelsRequest]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 SetLabelsImageRequest
            SetLabelsImageRequest$Builder]))

(declare from-edn to-edn)

(defn ^SetLabelsImageRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/SetLabelsImageRequest arg :from-edn)
  (let [builder (SetLabelsImageRequest/newBuilder)]
    (when (some? (get arg :globalSetLabelsRequestResource))
      (.setGlobalSetLabelsRequestResource
        builder
        (GlobalSetLabelsRequest/from-edn
          (get arg :globalSetLabelsRequestResource))))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :resource))
      (.setResource builder (get arg :resource)))
    (.build builder)))

(defn to-edn
  [^SetLabelsImageRequest arg]
  (when arg
    (let [res (cond-> {:globalSetLabelsRequestResource
                         (GlobalSetLabelsRequest/to-edn
                           (.getGlobalSetLabelsRequestResource arg)),
                       :project (.getProject arg),
                       :resource (.getResource arg)})]
      (global/strict! :gcp.compute.v1/SetLabelsImageRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A request message for Images.SetLabels. See the method description for details.\n\nProtobuf type `google.cloud.compute.v1.SetLabelsImageRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SetLabelsImageRequest}
   [:globalSetLabelsRequestResource
    {:doc
       "The body resource for this request\n\n`.google.cloud.compute.v1.GlobalSetLabelsRequest global_set_labels_request_resource = 319917189 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.compute.v1/GlobalSetLabelsRequest]
   [:project
    {:doc
       "Project ID for this request.\n\n`string project = 227560217 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"project\"];`"}
    [:string {:min 1, :gen/max 1}]]
   [:resource
    {:doc
       "Name or id of the resource for this request.\n\n`string resource = 195806222 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.SetLabelsImageRequest"
                          {:gcp.compute.v1/SetLabelsImageRequest schema})