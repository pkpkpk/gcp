;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.DeleteWorkerPoolRequest
  {:doc
     "Request to delete a `WorkerPool`.\n\nProtobuf type `google.devtools.cloudbuild.v1.DeleteWorkerPoolRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.DeleteWorkerPoolRequest"
   :gcp.dev/certification
     {:base-seed 1798854193528
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854193528 :standard 1798854193529 :stress 1798854193530}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:13.533609696Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 DeleteWorkerPoolRequest
            DeleteWorkerPoolRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteWorkerPoolRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/DeleteWorkerPoolRequest arg :from-edn)
  (let [builder (DeleteWorkerPoolRequest/newBuilder)]
    (when (some? (get arg :allowMissing))
      (.setAllowMissing builder (get arg :allowMissing)))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^DeleteWorkerPoolRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (.getAllowMissing arg) (assoc :allowMissing
                                         (.getAllowMissing arg))
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.cloudbuild.v1/DeleteWorkerPoolRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request to delete a `WorkerPool`.\n\nProtobuf type `google.devtools.cloudbuild.v1.DeleteWorkerPoolRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/DeleteWorkerPoolRequest}
   [:allowMissing
    {:optional true,
     :doc
       "If set to true, and the `WorkerPool` is not found, the request will succeed\nbut no action will be taken on the server.\n\n`bool allow_missing = 3;`"}
    :boolean]
   [:etag
    {:optional true,
     :doc
       "Optional. If provided, it must match the server's etag on the workerpool\nfor the request to be processed.\n\n`string etag = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:doc
       "Required. The name of the `WorkerPool` to delete.\nFormat:\n`projects/{project}/locations/{location}/workerPools/{workerPool}`.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :doc
       "If set, validate the request and preview the response, but do not actually\npost it.\n\n`bool validate_only = 4;`"}
    :boolean]])

(global/include-registry! "gcp.cloudbuild.v1.DeleteWorkerPoolRequest"
                          {:gcp.cloudbuild.v1/DeleteWorkerPoolRequest schema})