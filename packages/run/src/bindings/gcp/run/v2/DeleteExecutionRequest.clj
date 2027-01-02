;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.DeleteExecutionRequest
  {:doc
     "Request message for deleting an Execution.\n\nProtobuf type `google.cloud.run.v2.DeleteExecutionRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.DeleteExecutionRequest"
   :gcp.dev/certification
     {:base-seed 1798842889074
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842889074 :standard 1798842889075 :stress 1798842889076}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:49.078961008Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 DeleteExecutionRequest
            DeleteExecutionRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteExecutionRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/DeleteExecutionRequest arg :from-edn)
  (let [builder (DeleteExecutionRequest/newBuilder)]
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^DeleteExecutionRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.run.v2/DeleteExecutionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for deleting an Execution.\n\nProtobuf type `google.cloud.run.v2.DeleteExecutionRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/DeleteExecutionRequest}
   [:etag
    {:optional true,
     :doc
       "A system-generated fingerprint for this version of the resource.\nThis may be used to detect modification conflict during updates.\n\n`string etag = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:doc
       "Required. The name of the Execution to delete.\nFormat:\n`projects/{project}/locations/{location}/jobs/{job}/executions/{execution}`,\nwhere `{project}` can be project id or number.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :doc
       "Indicates that the request should be validated without actually\ndeleting any resources.\n\n`bool validate_only = 2;`"}
    :boolean]])

(global/include-registry! "gcp.run.v2.DeleteExecutionRequest"
                          {:gcp.run.v2/DeleteExecutionRequest schema})