;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ServiceScaling
  {:doc
     "<pre>\nScaling settings applied at the service level rather than\nat the revision level.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ServiceScaling}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ServiceScaling"
   :gcp.dev/certification
     {:base-seed 1798637207916
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637207916 :standard 1798637207917 :stress 1798637207918}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:47.920400857Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 ServiceScaling ServiceScaling$Builder
            ServiceScaling$ScalingMode]))

(declare from-edn to-edn ScalingMode-from-edn ScalingMode-to-edn)

(def ScalingMode-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe scaling mode for the service. If not provided, it defaults to\nAUTOMATIC.\n</pre>\n\nProtobuf enum {@code google.cloud.run.v2.ServiceScaling.ScalingMode}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/ServiceScaling.ScalingMode} "SCALING_MODE_UNSPECIFIED"
   "AUTOMATIC" "MANUAL"])

(defn ^ServiceScaling from-edn
  [arg]
  (global/strict! :gcp.run.v2/ServiceScaling arg :from-edn)
  (let [builder (ServiceScaling/newBuilder)]
    (when (some? (get arg :manualInstanceCount))
      (.setManualInstanceCount builder (int (get arg :manualInstanceCount))))
    (when (some? (get arg :maxInstanceCount))
      (.setMaxInstanceCount builder (int (get arg :maxInstanceCount))))
    (when (some? (get arg :minInstanceCount))
      (.setMinInstanceCount builder (int (get arg :minInstanceCount))))
    (when (some? (get arg :scalingMode))
      (.setScalingMode builder
                       (ServiceScaling$ScalingMode/valueOf (get arg
                                                                :scalingMode))))
    (.build builder)))

(defn to-edn
  [^ServiceScaling arg]
  (when arg
    (let [res (cond-> {}
                (.hasManualInstanceCount arg) (assoc :manualInstanceCount
                                                (.getManualInstanceCount arg))
                (.getMaxInstanceCount arg) (assoc :maxInstanceCount
                                             (.getMaxInstanceCount arg))
                (.getMinInstanceCount arg) (assoc :minInstanceCount
                                             (.getMinInstanceCount arg))
                (.getScalingMode arg) (assoc :scalingMode
                                        (.name (.getScalingMode arg))))]
      (global/strict! :gcp.run.v2/ServiceScaling res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nScaling settings applied at the service level rather than\nat the revision level.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ServiceScaling}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ServiceScaling}
   [:manualInstanceCount
    {:optional true,
     :getter-doc
       "<pre>\nOptional. total instance count for the service in manual scaling mode. This\nnumber of instances is divided among all revisions with specified traffic\nbased on the percent of traffic they are receiving.\n</pre>\n\n<code>optional int32 manual_instance_count = 6 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The manualInstanceCount.",
     :setter-doc
       "<pre>\nOptional. total instance count for the service in manual scaling mode. This\nnumber of instances is divided among all revisions with specified traffic\nbased on the percent of traffic they are receiving.\n</pre>\n\n<code>optional int32 manual_instance_count = 6 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The manualInstanceCount to set.\n@return This builder for chaining."}
    :i32]
   [:maxInstanceCount
    {:optional true,
     :getter-doc
       "<pre>\nOptional. total max instances for the service. This number of instances is\ndivided among all revisions with specified traffic based on the percent\nof traffic they are receiving.\n</pre>\n\n<code>int32 max_instance_count = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The maxInstanceCount.",
     :setter-doc
       "<pre>\nOptional. total max instances for the service. This number of instances is\ndivided among all revisions with specified traffic based on the percent\nof traffic they are receiving.\n</pre>\n\n<code>int32 max_instance_count = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The maxInstanceCount to set.\n@return This builder for chaining."}
    :i32]
   [:minInstanceCount
    {:optional true,
     :getter-doc
       "<pre>\nOptional. total min instances for the service. This number of instances is\ndivided among all revisions with specified traffic based on the percent\nof traffic they are receiving.\n</pre>\n\n<code>int32 min_instance_count = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The minInstanceCount.",
     :setter-doc
       "<pre>\nOptional. total min instances for the service. This number of instances is\ndivided among all revisions with specified traffic based on the percent\nof traffic they are receiving.\n</pre>\n\n<code>int32 min_instance_count = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The minInstanceCount to set.\n@return This builder for chaining."}
    :i32]
   [:scalingMode
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The scaling mode for the service.\n</pre>\n\n<code>\n.google.cloud.run.v2.ServiceScaling.ScalingMode scaling_mode = 3 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The scalingMode.",
     :setter-doc
       "<pre>\nOptional. The scaling mode for the service.\n</pre>\n\n<code>\n.google.cloud.run.v2.ServiceScaling.ScalingMode scaling_mode = 3 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The scalingMode to set.\n@return This builder for chaining."}
    [:enum {:closed true} "SCALING_MODE_UNSPECIFIED" "AUTOMATIC" "MANUAL"]]])

(global/include-registry! "gcp.run.v2.ServiceScaling"
                          {:gcp.run.v2/ServiceScaling schema,
                           :gcp.run.v2/ServiceScaling.ScalingMode
                             ScalingMode-schema})