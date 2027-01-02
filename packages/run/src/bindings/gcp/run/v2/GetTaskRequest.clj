;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.GetTaskRequest
  {:doc
     "Request message for obtaining a Task by its full name.\n\nProtobuf type `google.cloud.run.v2.GetTaskRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.GetTaskRequest"
   :gcp.dev/certification
     {:base-seed 1798842889104
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842889104 :standard 1798842889105 :stress 1798842889106}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:49.107950515Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 GetTaskRequest GetTaskRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetTaskRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/GetTaskRequest arg :from-edn)
  (let [builder (GetTaskRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetTaskRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.run.v2/GetTaskRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for obtaining a Task by its full name.\n\nProtobuf type `google.cloud.run.v2.GetTaskRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/GetTaskRequest}
   [:name
    {:doc
       "Required. The full name of the Task.\nFormat:\nprojects/{project}/locations/{location}/jobs/{job}/executions/{execution}/tasks/{task}\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.GetTaskRequest"
                          {:gcp.run.v2/GetTaskRequest schema})