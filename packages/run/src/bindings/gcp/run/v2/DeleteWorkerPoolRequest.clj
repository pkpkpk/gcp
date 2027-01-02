;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.DeleteWorkerPoolRequest
  {:doc
     "Request message to delete a WorkerPool by its full name.\n\nProtobuf type `google.cloud.run.v2.DeleteWorkerPoolRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.DeleteWorkerPoolRequest"
   :gcp.dev/certification
     {:base-seed 1798842889008
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842889008 :standard 1798842889009 :stress 1798842889010}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:49.012457112Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 DeleteWorkerPoolRequest
            DeleteWorkerPoolRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteWorkerPoolRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/DeleteWorkerPoolRequest arg :from-edn)
  (let [builder (DeleteWorkerPoolRequest/newBuilder)]
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^DeleteWorkerPoolRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.run.v2/DeleteWorkerPoolRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message to delete a WorkerPool by its full name.\n\nProtobuf type `google.cloud.run.v2.DeleteWorkerPoolRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/DeleteWorkerPoolRequest}
   [:etag
    {:optional true,
     :doc
       "A system-generated fingerprint for this version of the\nresource. May be used to detect modification conflict during updates.\n\n`string etag = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:doc
       "Required. The full name of the WorkerPool.\nFormat:\n`projects/{project}/locations/{location}/workerPools/{worker_pool}`, where\n`{project}` can be project id or number.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :doc
       "Optional. Indicates that the request should be validated without actually\ndeleting any resources.\n\n`bool validate_only = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]])

(global/include-registry! "gcp.run.v2.DeleteWorkerPoolRequest"
                          {:gcp.run.v2/DeleteWorkerPoolRequest schema})