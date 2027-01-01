;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Accelerators
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Accelerators}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Accelerators"
   :gcp.dev/certification
     {:base-seed 1798810099796
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810099796 :standard 1798810099797 :stress 1798810099798}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:19.799839014Z"}}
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
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Accelerators}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Accelerators}
   [:guestAcceleratorCount
    {:optional true,
     :getter-doc
       "<pre>\nNumber of accelerator cards exposed to the guest.\n</pre>\n\n<code>optional int32 guest_accelerator_count = 479079316;</code>\n\n@return The guestAcceleratorCount.",
     :setter-doc
       "<pre>\nNumber of accelerator cards exposed to the guest.\n</pre>\n\n<code>optional int32 guest_accelerator_count = 479079316;</code>\n\n@param value The guestAcceleratorCount to set.\n@return This builder for chaining."}
    :i32]
   [:guestAcceleratorType
    {:optional true,
     :getter-doc
       "<pre>\nThe accelerator type resource name, not a full URL, e.g.nvidia-tesla-t4.\n</pre>\n\n<code>optional string guest_accelerator_type = 293064725;</code>\n\n@return The guestAcceleratorType.",
     :setter-doc
       "<pre>\nThe accelerator type resource name, not a full URL, e.g.nvidia-tesla-t4.\n</pre>\n\n<code>optional string guest_accelerator_type = 293064725;</code>\n\n@param value The guestAcceleratorType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Accelerators"
                          {:gcp.compute.v1/Accelerators schema})