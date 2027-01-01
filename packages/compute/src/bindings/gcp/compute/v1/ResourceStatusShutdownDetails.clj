;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ResourceStatusShutdownDetails
  {:doc
     "<pre>\nSpecifies if the instance is in `PENDING_STOP` state or there is a\nprogrammed stop scheduled.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ResourceStatusShutdownDetails}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.cloud.compute.v1.ResourceStatusShutdownDetails"
   :gcp.dev/certification
     {:base-seed 1798810100318
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810100318 :standard 1798810100319 :stress 1798810100320}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:20.323504943Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.Duration :as Duration]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ResourceStatusShutdownDetails
            ResourceStatusShutdownDetails$Builder
            ResourceStatusShutdownDetails$StopState
            ResourceStatusShutdownDetails$TargetState]))

(declare from-edn
         to-edn
         StopState-from-edn
         StopState-to-edn
         TargetState-from-edn
         TargetState-to-edn)

(def StopState-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nCurrent stopping state of the instance.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.ResourceStatusShutdownDetails.StopState}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/ResourceStatusShutdownDetails.StopState}
   "UNDEFINED_STOP_STATE" "PENDING_STOP" "STOPPING"])

(def TargetState-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nTarget instance state.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.ResourceStatusShutdownDetails.TargetState}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/ResourceStatusShutdownDetails.TargetState}
   "UNDEFINED_TARGET_STATE" "DELETED" "STOPPED"])

(defn ^ResourceStatusShutdownDetails from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ResourceStatusShutdownDetails arg :from-edn)
  (let [builder (ResourceStatusShutdownDetails/newBuilder)]
    (when (some? (get arg :maxDuration))
      (.setMaxDuration builder (Duration/from-edn (get arg :maxDuration))))
    (when (some? (get arg :requestTimestamp))
      (.setRequestTimestamp builder (get arg :requestTimestamp)))
    (when (some? (get arg :stopState))
      (.setStopState builder (get arg :stopState)))
    (when (some? (get arg :targetState))
      (.setTargetState builder (get arg :targetState)))
    (.build builder)))

(defn to-edn
  [^ResourceStatusShutdownDetails arg]
  (when arg
    (let [res (cond-> {}
                (.hasMaxDuration arg) (assoc :maxDuration
                                        (Duration/to-edn (.getMaxDuration arg)))
                (.hasRequestTimestamp arg) (assoc :requestTimestamp
                                             (.getRequestTimestamp arg))
                (.hasStopState arg) (assoc :stopState (.getStopState arg))
                (.hasTargetState arg) (assoc :targetState
                                        (.getTargetState arg)))]
      (global/strict! :gcp.compute.v1/ResourceStatusShutdownDetails res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nSpecifies if the instance is in `PENDING_STOP` state or there is a\nprogrammed stop scheduled.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ResourceStatusShutdownDetails}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ResourceStatusShutdownDetails}
   [:maxDuration
    {:optional true,
     :getter-doc
       "<pre>\nThe duration for graceful shutdown. Only applicable when\n`stop_state=PENDING_STOP`.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Duration max_duration = 39954959;</code>\n\n@return The maxDuration.",
     :setter-doc
       "<pre>\nThe duration for graceful shutdown. Only applicable when\n`stop_state=PENDING_STOP`.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Duration max_duration = 39954959;</code>"}
    :gcp.compute.v1/Duration]
   [:requestTimestamp
    {:optional true,
     :getter-doc
       "<pre>\nPast timestamp indicating the beginning of current `stopState` in RFC3339 text format.\n</pre>\n\n<code>optional string request_timestamp = 521301862;</code>\n\n@return The requestTimestamp.",
     :setter-doc
       "<pre>\nPast timestamp indicating the beginning of current `stopState` in RFC3339 text format.\n</pre>\n\n<code>optional string request_timestamp = 521301862;</code>\n\n@param value The requestTimestamp to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:stopState
    {:optional true,
     :getter-doc
       "<pre>\nCurrent stopping state of the instance.\nCheck the StopState enum for the list of possible values.\n</pre>\n\n<code>optional string stop_state = 67347988;</code>\n\n@return The stopState.",
     :setter-doc
       "<pre>\nCurrent stopping state of the instance.\nCheck the StopState enum for the list of possible values.\n</pre>\n\n<code>optional string stop_state = 67347988;</code>\n\n@param value The stopState to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:targetState
    {:optional true,
     :getter-doc
       "<pre>\nTarget instance state.\nCheck the TargetState enum for the list of possible values.\n</pre>\n\n<code>optional string target_state = 338978915;</code>\n\n@return The targetState.",
     :setter-doc
       "<pre>\nTarget instance state.\nCheck the TargetState enum for the list of possible values.\n</pre>\n\n<code>optional string target_state = 338978915;</code>\n\n@param value The targetState to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.ResourceStatusShutdownDetails"
  {:gcp.compute.v1/ResourceStatusShutdownDetails schema,
   :gcp.compute.v1/ResourceStatusShutdownDetails.StopState StopState-schema,
   :gcp.compute.v1/ResourceStatusShutdownDetails.TargetState
     TargetState-schema})