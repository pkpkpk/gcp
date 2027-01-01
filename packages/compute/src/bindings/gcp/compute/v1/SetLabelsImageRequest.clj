;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SetLabelsImageRequest
  {:doc
     "<pre>\nA request message for Images.SetLabels. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SetLabelsImageRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.SetLabelsImageRequest"
   :gcp.dev/certification
     {:base-seed 1798810105653
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810105653 :standard 1798810105654 :stress 1798810105655}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:25.661826744Z"}}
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
      "<pre>\nA request message for Images.SetLabels. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SetLabelsImageRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SetLabelsImageRequest}
   [:globalSetLabelsRequestResource
    {:getter-doc
       "<pre>\nThe body resource for this request\n</pre>\n\n<code>\n.google.cloud.compute.v1.GlobalSetLabelsRequest global_set_labels_request_resource = 319917189 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The globalSetLabelsRequestResource.",
     :setter-doc
       "<pre>\nThe body resource for this request\n</pre>\n\n<code>\n.google.cloud.compute.v1.GlobalSetLabelsRequest global_set_labels_request_resource = 319917189 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.compute.v1/GlobalSetLabelsRequest]
   [:project
    {:getter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>\nstring project = 227560217 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"project\"];\n</code>\n\n@return The project.",
     :setter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>\nstring project = 227560217 [(.google.api.field_behavior) = REQUIRED, (.google.cloud.operation_request_field) = \"project\"];\n</code>\n\n@param value The project to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:resource
    {:getter-doc
       "<pre>\nName or id of the resource for this request.\n</pre>\n\n<code>string resource = 195806222 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The resource.",
     :setter-doc
       "<pre>\nName or id of the resource for this request.\n</pre>\n\n<code>string resource = 195806222 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The resource to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.SetLabelsImageRequest"
                          {:gcp.compute.v1/SetLabelsImageRequest schema})