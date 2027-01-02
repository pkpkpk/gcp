;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ListWorkerPoolsResponse
  {:doc
     "Response message containing a list of WorkerPools.\n\nProtobuf type `google.cloud.run.v2.ListWorkerPoolsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ListWorkerPoolsResponse"
   :gcp.dev/certification
     {:base-seed 1798842891368
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842891368 :standard 1798842891369 :stress 1798842891370}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:51.624297805Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.run.v2.WorkerPool :as WorkerPool])
  (:import [com.google.cloud.run.v2 ListWorkerPoolsResponse
            ListWorkerPoolsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListWorkerPoolsResponse from-edn
  [arg]
  (global/strict! :gcp.run.v2/ListWorkerPoolsResponse arg :from-edn)
  (let [builder (ListWorkerPoolsResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :workerPools))
      (.addAllWorkerPools builder
                          (mapv WorkerPool/from-edn (get arg :workerPools))))
    (.build builder)))

(defn to-edn
  [^ListWorkerPoolsResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getWorkerPoolsList arg))
                  (assoc :workerPools
                    (mapv WorkerPool/to-edn (.getWorkerPoolsList arg))))]
      (global/strict! :gcp.run.v2/ListWorkerPoolsResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message containing a list of WorkerPools.\n\nProtobuf type `google.cloud.run.v2.ListWorkerPoolsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ListWorkerPoolsResponse}
   [:nextPageToken
    {:optional true,
     :doc
       "A token indicating there are more items than page_size. Use it in the next\nListWorkerPools request to continue.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:workerPools
    {:optional true,
     :doc
       "The resulting list of WorkerPools.\n\n`repeated .google.cloud.run.v2.WorkerPool worker_pools = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/WorkerPool]]])

(global/include-registry! "gcp.run.v2.ListWorkerPoolsResponse"
                          {:gcp.run.v2/ListWorkerPoolsResponse schema})