;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.CreateJobRequest
  {:doc
     "<pre>\nRequest message for creating a Job.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.CreateJobRequest}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.CreateJobRequest"
   :gcp.dev/certification
     {:base-seed 1798637216436
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637216436 :standard 1798637216437 :stress 1798637216438}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:56.698451342Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global]
            [gcp.run.v2.Job :as Job])
  (:import [com.google.cloud.run.v2 CreateJobRequest CreateJobRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateJobRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/CreateJobRequest arg :from-edn)
  (let [builder (CreateJobRequest/newBuilder)]
    (when (some? (get arg :job))
      (.setJob builder (Job/from-edn (get arg :job))))
    (when (some? (get arg :jobId)) (.setJobId builder (get arg :jobId)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^CreateJobRequest arg]
  (when arg
    (let [res (cond-> {:job (Job/to-edn (.getJob arg)),
                       :parent (.getParent arg)}
                (some->> (.getJobId arg)
                         (not= ""))
                  (assoc :jobId (.getJobId arg))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.run.v2/CreateJobRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for creating a Job.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.CreateJobRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/CreateJobRequest}
   [:job
    {:getter-doc
       "<pre>\nRequired. The Job instance to create.\n</pre>\n\n<code>.google.cloud.run.v2.Job job = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The job.",
     :setter-doc
       "<pre>\nRequired. The Job instance to create.\n</pre>\n\n<code>.google.cloud.run.v2.Job job = 2 [(.google.api.field_behavior) = REQUIRED];</code>"}
    :gcp.run.v2/Job]
   [:jobId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The unique identifier for the Job. The name of the job becomes\n{parent}/jobs/{job_id}.\nIf not provided, the server will generate a unique `job_id`.\n</pre>\n\n<code>string job_id = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The jobId.",
     :setter-doc
       "<pre>\nOptional. The unique identifier for the Job. The name of the job becomes\n{parent}/jobs/{job_id}.\nIf not provided, the server will generate a unique `job_id`.\n</pre>\n\n<code>string job_id = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The jobId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The location and project in which this Job should be created.\nFormat: projects/{project}/locations/{location}, where {project} can be\nproject id or number.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The location and project in which this Job should be created.\nFormat: projects/{project}/locations/{location}, where {project} can be\nproject id or number.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nIndicates that the request should be validated and default values\npopulated, without persisting the request or creating any resources.\n</pre>\n\n<code>bool validate_only = 4;</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nIndicates that the request should be validated and default values\npopulated, without persisting the request or creating any resources.\n</pre>\n\n<code>bool validate_only = 4;</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.run.v2.CreateJobRequest"
                          {:gcp.run.v2/CreateJobRequest schema})