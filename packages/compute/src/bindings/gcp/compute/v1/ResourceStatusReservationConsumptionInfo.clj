;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ResourceStatusReservationConsumptionInfo
  {:doc
     "Reservation consumption information that the instance is consuming from.\n\nProtobuf type `google.cloud.compute.v1.ResourceStatusReservationConsumptionInfo`"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.cloud.compute.v1.ResourceStatusReservationConsumptionInfo"
   :gcp.dev/certification
     {:base-seed 1798842823051
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842823051 :standard 1798842823052 :stress 1798842823053}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:43.055856934Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ResourceStatusReservationConsumptionInfo
            ResourceStatusReservationConsumptionInfo$Builder]))

(declare from-edn to-edn)

(defn ^ResourceStatusReservationConsumptionInfo from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ResourceStatusReservationConsumptionInfo
                  arg
                  :from-edn)
  (let [builder (ResourceStatusReservationConsumptionInfo/newBuilder)]
    (when (some? (get arg :consumedReservation))
      (.setConsumedReservation builder (get arg :consumedReservation)))
    (when (some? (get arg :consumedReservationBlock))
      (.setConsumedReservationBlock builder
                                    (get arg :consumedReservationBlock)))
    (when (some? (get arg :consumedReservationSubBlock))
      (.setConsumedReservationSubBlock builder
                                       (get arg :consumedReservationSubBlock)))
    (.build builder)))

(defn to-edn
  [^ResourceStatusReservationConsumptionInfo arg]
  (when arg
    (let [res (cond-> {}
                (.hasConsumedReservation arg) (assoc :consumedReservation
                                                (.getConsumedReservation arg))
                (.hasConsumedReservationBlock arg)
                  (assoc :consumedReservationBlock
                    (.getConsumedReservationBlock arg))
                (.hasConsumedReservationSubBlock arg)
                  (assoc :consumedReservationSubBlock
                    (.getConsumedReservationSubBlock arg)))]
      (global/strict! :gcp.compute.v1/ResourceStatusReservationConsumptionInfo
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Reservation consumption information that the instance is consuming from.\n\nProtobuf type `google.cloud.compute.v1.ResourceStatusReservationConsumptionInfo`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ResourceStatusReservationConsumptionInfo}
   [:consumedReservation
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The full resource name of the reservation that this\ninstance is consuming from.\n\n`optional string consumed_reservation = 318474741;`"}
    [:string {:gen/max 1}]]
   [:consumedReservationBlock
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The full resource name of the reservation block that this\ninstance is consuming from.\n\n`optional string consumed_reservation_block = 142321091;`"}
    [:string {:gen/max 1}]]
   [:consumedReservationSubBlock
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The full resource name of the reservation sub-block that\nthis instance is consuming from.\n\n`optional string consumed_reservation_sub_block = 461540356;`"}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.ResourceStatusReservationConsumptionInfo"
  {:gcp.compute.v1/ResourceStatusReservationConsumptionInfo schema})