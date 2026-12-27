;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.GetExecutionRequest
  {:doc
     "<pre>\nRequest message for obtaining a Execution by its full name.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.GetExecutionRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.GetExecutionRequest"
   :gcp.dev/certification
     {:base-seed 1798408605138
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408605138 :standard 1798408605139 :stress 1798408605140}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:56:47.750167553Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 GetExecutionRequest
            GetExecutionRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetExecutionRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/GetExecutionRequest arg :from-edn)
  (let [builder (GetExecutionRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetExecutionRequest arg]
  {:post [(global/strict! :gcp.run.v2/GetExecutionRequest % :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for obtaining a Execution by its full name.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.GetExecutionRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/GetExecutionRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The full name of the Execution.\nFormat:\n`projects/{project}/locations/{location}/jobs/{job}/executions/{execution}`,\nwhere `{project}` can be project id or number.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The full name of the Execution.\nFormat:\n`projects/{project}/locations/{location}/jobs/{job}/executions/{execution}`,\nwhere `{project}` can be project id or number.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.GetExecutionRequest"
                          {:gcp.run.v2/GetExecutionRequest schema})