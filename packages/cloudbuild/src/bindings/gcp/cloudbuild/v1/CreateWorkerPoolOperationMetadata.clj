;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.CreateWorkerPoolOperationMetadata
  {:doc
     "Metadata for the `CreateWorkerPool` operation.\n\nProtobuf type `google.devtools.cloudbuild.v1.CreateWorkerPoolOperationMetadata`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.CreateWorkerPoolOperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798854187491
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854187491 :standard 1798854187492 :stress 1798854187493}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:07.496078843Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 CreateWorkerPoolOperationMetadata
            CreateWorkerPoolOperationMetadata$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^CreateWorkerPoolOperationMetadata from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/CreateWorkerPoolOperationMetadata
                  arg
                  :from-edn)
  (let [builder (CreateWorkerPoolOperationMetadata/newBuilder)]
    (when (some? (get arg :completeTime))
      (.setCompleteTime builder
                        (protobuf/Timestamp-from-edn (get arg :completeTime))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :workerPool))
      (.setWorkerPool builder (get arg :workerPool)))
    (.build builder)))

(defn to-edn
  [^CreateWorkerPoolOperationMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.hasCompleteTime arg) (assoc :completeTime
                                         (protobuf/Timestamp-to-edn
                                           (.getCompleteTime arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getWorkerPool arg)
                         (not= ""))
                  (assoc :workerPool (.getWorkerPool arg)))]
      (global/strict! :gcp.cloudbuild.v1/CreateWorkerPoolOperationMetadata
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Metadata for the `CreateWorkerPool` operation.\n\nProtobuf type `google.devtools.cloudbuild.v1.CreateWorkerPoolOperationMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/CreateWorkerPoolOperationMetadata}
   [:completeTime
    {:optional true,
     :doc
       "Time the operation was completed.\n\n`.google.protobuf.Timestamp complete_time = 3;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:createTime
    {:optional true,
     :doc
       "Time the operation was created.\n\n`.google.protobuf.Timestamp create_time = 2;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:workerPool
    {:optional true,
     :doc
       "The resource name of the `WorkerPool` to create.\nFormat:\n`projects/{project}/locations/{location}/workerPools/{worker_pool}`.\n\n`string worker_pool = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.CreateWorkerPoolOperationMetadata"
                          {:gcp.cloudbuild.v1/CreateWorkerPoolOperationMetadata
                             schema})