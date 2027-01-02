;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Accelerators
  {:doc "Protobuf type `google.cloud.compute.v1.Accelerators`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Accelerators"
   :gcp.dev/certification
     {:base-seed 1798842826189
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842826189 :standard 1798842826190 :stress 1798842826191}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:46.193181119Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Accelerators Accelerators$Builder]))

(declare from-edn to-edn)

(defn ^Accelerators from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Accelerators arg :from-edn)
  (let [builder (Accelerators/newBuilder)]
    (when (some? (get arg :guestAcceleratorCount))
      (.setGuestAcceleratorCount builder
                                 (int (get arg :guestAcceleratorCount))))
    (when (some? (get arg :guestAcceleratorType))
      (.setGuestAcceleratorType builder (get arg :guestAcceleratorType)))
    (.build builder)))

(defn to-edn
  [^Accelerators arg]
  (when arg
    (let [res (cond-> {}
                (.hasGuestAcceleratorCount arg)
                  (assoc :guestAcceleratorCount (.getGuestAcceleratorCount arg))
                (.hasGuestAcceleratorType arg)
                  (assoc :guestAcceleratorType (.getGuestAcceleratorType arg)))]
      (global/strict! :gcp.compute.v1/Accelerators res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.Accelerators`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Accelerators}
   [:guestAcceleratorCount
    {:optional true,
     :doc
       "Number of accelerator cards exposed to the guest.\n\n`optional int32 guest_accelerator_count = 479079316;`"}
    :i32]
   [:guestAcceleratorType
    {:optional true,
     :doc
       "The accelerator type resource name, not a full URL, e.g.nvidia-tesla-t4.\n\n`optional string guest_accelerator_type = 293064725;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Accelerators"
                          {:gcp.compute.v1/Accelerators schema})