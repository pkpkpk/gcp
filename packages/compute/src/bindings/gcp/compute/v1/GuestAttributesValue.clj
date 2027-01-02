;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GuestAttributesValue
  {:doc
     "Array of guest attribute namespace/key/value tuples.\n\nProtobuf type `google.cloud.compute.v1.GuestAttributesValue`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GuestAttributesValue"
   :gcp.dev/certification
     {:base-seed 1798842829793
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842829793 :standard 1798842829794 :stress 1798842829795}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:49.798514370Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.compute.v1.GuestAttributesEntry :as GuestAttributesEntry]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GuestAttributesValue
            GuestAttributesValue$Builder]))

(declare from-edn to-edn)

(defn ^GuestAttributesValue from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GuestAttributesValue arg :from-edn)
  (let [builder (GuestAttributesValue/newBuilder)]
    (when (seq (get arg :items))
      (.addAllItems builder
                    (mapv GuestAttributesEntry/from-edn (get arg :items))))
    (.build builder)))

(defn to-edn
  [^GuestAttributesValue arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getItemsList arg)) (assoc :items
                                            (mapv GuestAttributesEntry/to-edn
                                              (.getItemsList arg))))]
      (global/strict! :gcp.compute.v1/GuestAttributesValue res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Array of guest attribute namespace/key/value tuples.\n\nProtobuf type `google.cloud.compute.v1.GuestAttributesValue`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GuestAttributesValue}
   [:items
    {:optional true,
     :doc
       "`repeated .google.cloud.compute.v1.GuestAttributesEntry items = 100526016;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/GuestAttributesEntry]]])

(global/include-registry! "gcp.compute.v1.GuestAttributesValue"
                          {:gcp.compute.v1/GuestAttributesValue schema})