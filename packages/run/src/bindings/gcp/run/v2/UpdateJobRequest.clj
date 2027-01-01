;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.UpdateJobRequest
  {:doc
     "<pre>\nRequest message for updating a Job.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.UpdateJobRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.UpdateJobRequest"
   :gcp.dev/certification
     {:base-seed 1798637216740
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637216740 :standard 1798637216741 :stress 1798637216742}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:57.006519514Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global]
            [gcp.run.v2.Job :as Job])
  (:import [com.google.cloud.run.v2 UpdateJobRequest UpdateJobRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdateJobRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/UpdateJobRequest arg :from-edn)
  (let [builder (UpdateJobRequest/newBuilder)]
    (when (some? (get arg :allowMissing))
      (.setAllowMissing builder (get arg :allowMissing)))
    (when (some? (get arg :job))
      (.setJob builder (Job/from-edn (get arg :job))))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^UpdateJobRequest arg]
  (when arg
    (let [res (cond-> {:job (Job/to-edn (.getJob arg))}
                (.getAllowMissing arg) (assoc :allowMissing
                                         (.getAllowMissing arg))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.run.v2/UpdateJobRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for updating a Job.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.UpdateJobRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/UpdateJobRequest}
   [:allowMissing
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set to true, and if the Job does not exist, it will create a\nnew one. Caller must have both create and update permissions for this call\nif this is set to true.\n</pre>\n\n<code>bool allow_missing = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The allowMissing.",
     :setter-doc
       "<pre>\nOptional. If set to true, and if the Job does not exist, it will create a\nnew one. Caller must have both create and update permissions for this call\nif this is set to true.\n</pre>\n\n<code>bool allow_missing = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The allowMissing to set.\n@return This builder for chaining."}
    :boolean]
   [:job
    {:getter-doc
       "<pre>\nRequired. The Job to be updated.\n</pre>\n\n<code>.google.cloud.run.v2.Job job = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The job.",
     :setter-doc
       "<pre>\nRequired. The Job to be updated.\n</pre>\n\n<code>.google.cloud.run.v2.Job job = 1 [(.google.api.field_behavior) = REQUIRED];</code>"}
    :gcp.run.v2/Job]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nIndicates that the request should be validated and default values\npopulated, without persisting the request or updating any resources.\n</pre>\n\n<code>bool validate_only = 3;</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nIndicates that the request should be validated and default values\npopulated, without persisting the request or updating any resources.\n</pre>\n\n<code>bool validate_only = 3;</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.run.v2.UpdateJobRequest"
                          {:gcp.run.v2/UpdateJobRequest schema})