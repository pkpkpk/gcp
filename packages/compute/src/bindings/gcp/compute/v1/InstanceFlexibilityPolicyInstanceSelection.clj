;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstanceFlexibilityPolicyInstanceSelection
  {:doc
     "Specification of machine type to use. Every position inside this message\nis an alternative.\nThe count specified in the shape flexibility must not exceed the number\nof entries in per_instance_properties or the capacity of the\nname_pattern, if used.\n\nProtobuf type `google.cloud.compute.v1.InstanceFlexibilityPolicyInstanceSelection`"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.cloud.compute.v1.InstanceFlexibilityPolicyInstanceSelection"
   :gcp.dev/certification
     {:base-seed 1798842828857
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842828857 :standard 1798842828858 :stress 1798842828859}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:48.896703361Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv seq some? when])
  (:require [gcp.compute.v1.AttachedDisk :as AttachedDisk]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1
            InstanceFlexibilityPolicyInstanceSelection
            InstanceFlexibilityPolicyInstanceSelection$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^InstanceFlexibilityPolicyInstanceSelection from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstanceFlexibilityPolicyInstanceSelection
                  arg
                  :from-edn)
  (let [builder (InstanceFlexibilityPolicyInstanceSelection/newBuilder)]
    (when (seq (get arg :disks))
      (.addAllDisks builder (mapv AttachedDisk/from-edn (get arg :disks))))
    (when (seq (get arg :machineTypes))
      (.addAllMachineTypes builder (seq (get arg :machineTypes))))
    (when (some? (get arg :minCpuPlatform))
      (.setMinCpuPlatform builder (get arg :minCpuPlatform)))
    (when (some? (get arg :rank)) (.setRank builder (long (get arg :rank))))
    (.build builder)))

(defn to-edn
  [^InstanceFlexibilityPolicyInstanceSelection arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getDisksList arg))
                  (assoc :disks (mapv AttachedDisk/to-edn (.getDisksList arg)))
                (seq (.getMachineTypesList arg))
                  (assoc :machineTypes
                    (protobuf/ProtocolStringList-to-edn (.getMachineTypesList
                                                          arg)))
                (.hasMinCpuPlatform arg) (assoc :minCpuPlatform
                                           (.getMinCpuPlatform arg))
                (.hasRank arg) (assoc :rank (.getRank arg)))]
      (global/strict! :gcp.compute.v1/InstanceFlexibilityPolicyInstanceSelection
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Specification of machine type to use. Every position inside this message\nis an alternative.\nThe count specified in the shape flexibility must not exceed the number\nof entries in per_instance_properties or the capacity of the\nname_pattern, if used.\n\nProtobuf type `google.cloud.compute.v1.InstanceFlexibilityPolicyInstanceSelection`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstanceFlexibilityPolicyInstanceSelection}
   [:disks
    {:optional true,
     :doc
       "Disks to be attached to the instances created from in this selection.\nThey override the disks specified in the instance properties.\n\n`repeated .google.cloud.compute.v1.AttachedDisk disks = 95594102;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AttachedDisk]]
   [:machineTypes
    {:optional true,
     :doc
       "Alternative machine types to use for instances that are created from\nthese properties. This field only accepts a machine type names, for\nexample `n2-standard-4` and not URLs or partial URLs.\n\n`repeated string machine_types = 79720065;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:minCpuPlatform
    {:optional true,
     :doc
       "Name of the minimum CPU platform to be used by this instance selection.\ne.g. 'Intel Ice Lake'.\n\n`optional string min_cpu_platform = 242912759;`"}
    [:string {:gen/max 1}]]
   [:rank
    {:optional true,
     :doc
       "Rank when prioritizing the shape flexibilities.\nThe instance selections with rank are considered\nfirst, in the ascending order of the rank.\nIf not set, defaults to 0.\n\n`optional int64 rank = 3492908;`"}
    :i64]])

(global/include-registry!
  "gcp.compute.v1.InstanceFlexibilityPolicyInstanceSelection"
  {:gcp.compute.v1/InstanceFlexibilityPolicyInstanceSelection schema})