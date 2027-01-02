;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ResourceStatusPhysicalHostTopology
  {:doc
     "Represents the physical host topology of the host on which the VM is\nrunning.\n\nProtobuf type `google.cloud.compute.v1.ResourceStatusPhysicalHostTopology`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ResourceStatusPhysicalHostTopology"
   :gcp.dev/certification
     {:base-seed 1798842826695
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842826695 :standard 1798842826696 :stress 1798842826697}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:46.701766682Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require
    [gcp.compute.v1.ResourceStatusPhysicalHostTopologyAdditionalAttributes :as
     ResourceStatusPhysicalHostTopologyAdditionalAttributes]
    [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ResourceStatusPhysicalHostTopology
            ResourceStatusPhysicalHostTopology$Builder]))

(declare from-edn to-edn)

(defn ^ResourceStatusPhysicalHostTopology from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ResourceStatusPhysicalHostTopology
                  arg
                  :from-edn)
  (let [builder (ResourceStatusPhysicalHostTopology/newBuilder)]
    (when (some? (get arg :additionalAttributes))
      (.setAdditionalAttributes
        builder
        (ResourceStatusPhysicalHostTopologyAdditionalAttributes/from-edn
          (get arg :additionalAttributes))))
    (when (some? (get arg :block)) (.setBlock builder (get arg :block)))
    (when (some? (get arg :cluster)) (.setCluster builder (get arg :cluster)))
    (when (some? (get arg :host)) (.setHost builder (get arg :host)))
    (when (some? (get arg :subblock))
      (.setSubblock builder (get arg :subblock)))
    (.build builder)))

(defn to-edn
  [^ResourceStatusPhysicalHostTopology arg]
  (when arg
    (let [res
            (cond-> {}
              (.hasAdditionalAttributes arg)
                (assoc :additionalAttributes
                  (ResourceStatusPhysicalHostTopologyAdditionalAttributes/to-edn
                    (.getAdditionalAttributes arg)))
              (.hasBlock arg) (assoc :block (.getBlock arg))
              (.hasCluster arg) (assoc :cluster (.getCluster arg))
              (.hasHost arg) (assoc :host (.getHost arg))
              (.hasSubblock arg) (assoc :subblock (.getSubblock arg)))]
      (global/strict! :gcp.compute.v1/ResourceStatusPhysicalHostTopology
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents the physical host topology of the host on which the VM is\nrunning.\n\nProtobuf type `google.cloud.compute.v1.ResourceStatusPhysicalHostTopology`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ResourceStatusPhysicalHostTopology}
   [:additionalAttributes
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Additional location information of the running instance.\n\n`optional .google.cloud.compute.v1.ResourceStatusPhysicalHostTopologyAdditionalAttributes additional_attributes = 74463343;`"}
    :gcp.compute.v1/ResourceStatusPhysicalHostTopologyAdditionalAttributes]
   [:block
    {:optional true,
     :doc
       "[Output Only] The ID of the block in which the running instance is\nlocated. Instances within the same block experience low network latency.\n\n`optional string block = 93832333;`"}
    [:string {:gen/max 1}]]
   [:cluster
    {:optional true,
     :doc
       "[Output Only] The global name of the Compute Engine cluster where the\nrunning instance is located.\n\n`optional string cluster = 335221242;`"}
    [:string {:gen/max 1}]]
   [:host
    {:optional true,
     :doc
       "[Output Only] The ID of the host on which the running instance is located.\nInstances on the same host experience the lowest possible network\nlatency.\n\n`optional string host = 3208616;`"}
    [:string {:gen/max 1}]]
   [:subblock
    {:optional true,
     :doc
       "[Output Only] The ID of the sub-block in which the running instance is\nlocated. Instances in the same sub-block experience lower network latency\nthan instances in the same block.\n\n`optional string subblock = 70446669;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.ResourceStatusPhysicalHostTopology"
                          {:gcp.compute.v1/ResourceStatusPhysicalHostTopology
                             schema})