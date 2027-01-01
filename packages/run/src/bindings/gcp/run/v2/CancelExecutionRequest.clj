;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.CancelExecutionRequest
  {:doc
     "<pre>\nRequest message for deleting an Execution.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.CancelExecutionRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.CancelExecutionRequest"
   :gcp.dev/certification
     {:base-seed 1798637209057
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637209057 :standard 1798637209058 :stress 1798637209059}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:49.061219784Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 CancelExecutionRequest
            CancelExecutionRequest$Builder]))

(declare from-edn to-edn)

(defn ^CancelExecutionRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/CancelExecutionRequest arg :from-edn)
  (let [builder (CancelExecutionRequest/newBuilder)]
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^CancelExecutionRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.run.v2/CancelExecutionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for deleting an Execution.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.CancelExecutionRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/CancelExecutionRequest}
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nA system-generated fingerprint for this version of the resource.\nThis may be used to detect modification conflict during updates.\n</pre>\n\n<code>string etag = 3;</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nA system-generated fingerprint for this version of the resource.\nThis may be used to detect modification conflict during updates.\n</pre>\n\n<code>string etag = 3;</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the Execution to cancel.\nFormat:\n`projects/{project}/locations/{location}/jobs/{job}/executions/{execution}`,\nwhere `{project}` can be project id or number.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the Execution to cancel.\nFormat:\n`projects/{project}/locations/{location}/jobs/{job}/executions/{execution}`,\nwhere `{project}` can be project id or number.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nIndicates that the request should be validated without actually\ncancelling any resources.\n</pre>\n\n<code>bool validate_only = 2;</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nIndicates that the request should be validated without actually\ncancelling any resources.\n</pre>\n\n<code>bool validate_only = 2;</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.run.v2.CancelExecutionRequest"
                          {:gcp.run.v2/CancelExecutionRequest schema})