;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ResourceStatusScheduling
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ResourceStatusScheduling}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.compute.v1.ResourceStatusScheduling"
   :gcp.dev/certification
     {:base-seed 1798810100281
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810100281 :standard 1798810100282 :stress 1798810100283}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:20.285759585Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ResourceStatusScheduling
            ResourceStatusScheduling$Builder
            ResourceStatusScheduling$ProtectionTier]))

(declare from-edn to-edn ProtectionTier-from-edn ProtectionTier-to-edn)

(def ProtectionTier-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nOutput only. Protection tier for the workload which specifies the workload\nexpectations in the event of infrastructure failures at data center\n(e.g. power and/or cooling failures).\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.ResourceStatusScheduling.ProtectionTier}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/ResourceStatusScheduling.ProtectionTier}
   "UNDEFINED_PROTECTION_TIER" "PROTECTION_TIER_CAPACITY_OPTIMIZED"
   "PROTECTION_TIER_STANDARD" "PROTECTION_TIER_UNSPECIFIED"])

(defn ^ResourceStatusScheduling from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ResourceStatusScheduling arg :from-edn)
  (let [builder (ResourceStatusScheduling/newBuilder)]
    (when (some? (get arg :availabilityDomain))
      (.setAvailabilityDomain builder (int (get arg :availabilityDomain))))
    (when (some? (get arg :gracefulShutdownTimestamp))
      (.setGracefulShutdownTimestamp builder
                                     (get arg :gracefulShutdownTimestamp)))
    (when (some? (get arg :protectionTier))
      (.setProtectionTier builder (get arg :protectionTier)))
    (when (some? (get arg :terminationTimestamp))
      (.setTerminationTimestamp builder (get arg :terminationTimestamp)))
    (.build builder)))

(defn to-edn
  [^ResourceStatusScheduling arg]
  (when arg
    (let [res (cond-> {}
                (.hasAvailabilityDomain arg) (assoc :availabilityDomain
                                               (.getAvailabilityDomain arg))
                (.hasGracefulShutdownTimestamp arg)
                  (assoc :gracefulShutdownTimestamp
                    (.getGracefulShutdownTimestamp arg))
                (.hasProtectionTier arg) (assoc :protectionTier
                                           (.getProtectionTier arg))
                (.hasTerminationTimestamp arg)
                  (assoc :terminationTimestamp (.getTerminationTimestamp arg)))]
      (global/strict! :gcp.compute.v1/ResourceStatusScheduling res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ResourceStatusScheduling}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ResourceStatusScheduling}
   [:availabilityDomain
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the availability domain to place the instance in. The value\nmust be a number between 1 and the number of availability domains\nspecified in the spread placement policy attached to the instance.\n</pre>\n\n<code>optional int32 availability_domain = 252514344;</code>\n\n@return The availabilityDomain.",
     :setter-doc
       "<pre>\nSpecifies the availability domain to place the instance in. The value\nmust be a number between 1 and the number of availability domains\nspecified in the spread placement policy attached to the instance.\n</pre>\n\n<code>optional int32 availability_domain = 252514344;</code>\n\n@param value The availabilityDomain to set.\n@return This builder for chaining."}
    :i32]
   [:gracefulShutdownTimestamp
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Specifies the timestamp, when the instance will start graceful shutdown\nprocess, in RFC3339 text format.\n</pre>\n\n<code>optional string graceful_shutdown_timestamp = 403022375;</code>\n\n@return The gracefulShutdownTimestamp."}
    [:string {:gen/max 1}]]
   [:protectionTier
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Protection tier for the workload which specifies the workload\nexpectations in the event of infrastructure failures at data center\n(e.g. power and/or cooling failures).\nCheck the ProtectionTier enum for the list of possible values.\n</pre>\n\n<code>optional string protection_tier = 503959432;</code>\n\n@return The protectionTier."}
    [:string {:gen/max 1}]]
   [:terminationTimestamp
    {:optional true,
     :getter-doc
       "<pre>\nTime in future when the instance will be terminated inRFC3339 text format.\n</pre>\n\n<code>optional string termination_timestamp = 364180891;</code>\n\n@return The terminationTimestamp.",
     :setter-doc
       "<pre>\nTime in future when the instance will be terminated inRFC3339 text format.\n</pre>\n\n<code>optional string termination_timestamp = 364180891;</code>\n\n@param value The terminationTimestamp to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.ResourceStatusScheduling"
  {:gcp.compute.v1/ResourceStatusScheduling schema,
   :gcp.compute.v1/ResourceStatusScheduling.ProtectionTier
     ProtectionTier-schema})