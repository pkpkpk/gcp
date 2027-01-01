;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ReservationAffinity
  {:doc
     "<pre>\nSpecifies the reservations that this instance can consume from.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ReservationAffinity}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ReservationAffinity"
   :gcp.dev/certification
     {:base-seed 1798810096843
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810096843 :standard 1798810096844 :stress 1798810096845}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:16.852209965Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ReservationAffinity
            ReservationAffinity$Builder
            ReservationAffinity$ConsumeReservationType]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         ConsumeReservationType-from-edn
         ConsumeReservationType-to-edn)

(def ConsumeReservationType-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nSpecifies the type of reservation from which this instance can consume\nresources: ANY_RESERVATION (default),SPECIFIC_RESERVATION, or NO_RESERVATION. See\nConsuming reserved instances for examples.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.ReservationAffinity.ConsumeReservationType}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/ReservationAffinity.ConsumeReservationType}
   "UNDEFINED_CONSUME_RESERVATION_TYPE" "ANY_RESERVATION" "NO_RESERVATION"
   "SPECIFIC_RESERVATION" "UNSPECIFIED"])

(defn ^ReservationAffinity from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ReservationAffinity arg :from-edn)
  (let [builder (ReservationAffinity/newBuilder)]
    (when (some? (get arg :consumeReservationType))
      (.setConsumeReservationType builder (get arg :consumeReservationType)))
    (when (some? (get arg :key)) (.setKey builder (get arg :key)))
    (when (seq (get arg :values))
      (.addAllValues builder (seq (get arg :values))))
    (.build builder)))

(defn to-edn
  [^ReservationAffinity arg]
  (when arg
    (let [res (cond-> {}
                (.hasConsumeReservationType arg) (assoc :consumeReservationType
                                                   (.getConsumeReservationType
                                                     arg))
                (.hasKey arg) (assoc :key (.getKey arg))
                (seq (.getValuesList arg)) (assoc :values
                                             (protobuf/ProtocolStringList-to-edn
                                               (.getValuesList arg))))]
      (global/strict! :gcp.compute.v1/ReservationAffinity res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nSpecifies the reservations that this instance can consume from.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ReservationAffinity}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ReservationAffinity}
   [:consumeReservationType
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the type of reservation from which this instance can consume\nresources: ANY_RESERVATION (default),SPECIFIC_RESERVATION, or NO_RESERVATION. See\nConsuming reserved instances for examples.\nCheck the ConsumeReservationType enum for the list of possible values.\n</pre>\n\n<code>optional string consume_reservation_type = 300736944;</code>\n\n@return The consumeReservationType.",
     :setter-doc
       "<pre>\nSpecifies the type of reservation from which this instance can consume\nresources: ANY_RESERVATION (default),SPECIFIC_RESERVATION, or NO_RESERVATION. See\nConsuming reserved instances for examples.\nCheck the ConsumeReservationType enum for the list of possible values.\n</pre>\n\n<code>optional string consume_reservation_type = 300736944;</code>\n\n@param value The consumeReservationType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:key
    {:optional true,
     :getter-doc
       "<pre>\nCorresponds to the label key of a reservation resource. To target aSPECIFIC_RESERVATION by name, specifygoogleapis.com/reservation-name as the key and specify\nthe name of your reservation as its value.\n</pre>\n\n<code>optional string key = 106079;</code>\n\n@return The key.",
     :setter-doc
       "<pre>\nCorresponds to the label key of a reservation resource. To target aSPECIFIC_RESERVATION by name, specifygoogleapis.com/reservation-name as the key and specify\nthe name of your reservation as its value.\n</pre>\n\n<code>optional string key = 106079;</code>\n\n@param value The key to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:values
    {:optional true,
     :getter-doc
       "<pre>\nCorresponds to the label values of a reservation resource. This can be\neither a name to a reservation in the same project or\n\"projects/different-project/reservations/some-reservation-name\" to target a\nshared reservation in the same zone but in a different project.\n</pre>\n\n<code>repeated string values = 249928994;</code>\n\n@return A list containing the values.",
     :setter-doc
       "<pre>\nCorresponds to the label values of a reservation resource. This can be\neither a name to a reservation in the same project or\n\"projects/different-project/reservations/some-reservation-name\" to target a\nshared reservation in the same zone but in a different project.\n</pre>\n\n<code>repeated string values = 249928994;</code>\n\n@param values The values to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry!
  "gcp.compute.v1.ReservationAffinity"
  {:gcp.compute.v1/ReservationAffinity schema,
   :gcp.compute.v1/ReservationAffinity.ConsumeReservationType
     ConsumeReservationType-schema})