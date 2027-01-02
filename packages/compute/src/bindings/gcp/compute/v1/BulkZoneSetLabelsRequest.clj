;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.BulkZoneSetLabelsRequest
  {:doc "Protobuf type `google.cloud.compute.v1.BulkZoneSetLabelsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.BulkZoneSetLabelsRequest"
   :gcp.dev/certification
     {:base-seed 1798842830497
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842830497 :standard 1798842830498 :stress 1798842830499}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:50.505124346Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.compute.v1.BulkSetLabelsRequest :as BulkSetLabelsRequest]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 BulkZoneSetLabelsRequest
            BulkZoneSetLabelsRequest$Builder]))

(declare from-edn to-edn)

(defn ^BulkZoneSetLabelsRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/BulkZoneSetLabelsRequest arg :from-edn)
  (let [builder (BulkZoneSetLabelsRequest/newBuilder)]
    (when (seq (get arg :requests))
      (.addAllRequests builder
                       (mapv BulkSetLabelsRequest/from-edn
                         (get arg :requests))))
    (.build builder)))

(defn to-edn
  [^BulkZoneSetLabelsRequest arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getRequestsList arg)) (assoc :requests
                                               (mapv BulkSetLabelsRequest/to-edn
                                                 (.getRequestsList arg))))]
      (global/strict! :gcp.compute.v1/BulkZoneSetLabelsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.BulkZoneSetLabelsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/BulkZoneSetLabelsRequest}
   [:requests
    {:optional true,
     :doc
       "`repeated .google.cloud.compute.v1.BulkSetLabelsRequest requests = 143613892;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/BulkSetLabelsRequest]]])

(global/include-registry! "gcp.compute.v1.BulkZoneSetLabelsRequest"
                          {:gcp.compute.v1/BulkZoneSetLabelsRequest schema})