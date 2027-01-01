;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ResourceStatusPhysicalHostTopology
  {:doc
     "<pre>\nRepresents the physical host topology of the host on which the VM is\nrunning.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ResourceStatusPhysicalHostTopology}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ResourceStatusPhysicalHostTopology"
   :gcp.dev/certification
     {:base-seed 1798810100245
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810100245 :standard 1798810100246 :stress 1798810100247}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:20.251920359Z"}}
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
      "<pre>\nRepresents the physical host topology of the host on which the VM is\nrunning.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ResourceStatusPhysicalHostTopology}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ResourceStatusPhysicalHostTopology}
   [:additionalAttributes
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Additional location information of the running instance.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.ResourceStatusPhysicalHostTopologyAdditionalAttributes additional_attributes = 74463343;\n</code>\n\n@return The additionalAttributes."}
    :gcp.compute.v1/ResourceStatusPhysicalHostTopologyAdditionalAttributes]
   [:block
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The ID of the block in which the running instance is\nlocated. Instances within the same block experience low network latency.\n</pre>\n\n<code>optional string block = 93832333;</code>\n\n@return The block.",
     :setter-doc
       "<pre>\n[Output Only] The ID of the block in which the running instance is\nlocated. Instances within the same block experience low network latency.\n</pre>\n\n<code>optional string block = 93832333;</code>\n\n@param value The block to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:cluster
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The global name of the Compute Engine cluster where the\nrunning instance is located.\n</pre>\n\n<code>optional string cluster = 335221242;</code>\n\n@return The cluster.",
     :setter-doc
       "<pre>\n[Output Only] The global name of the Compute Engine cluster where the\nrunning instance is located.\n</pre>\n\n<code>optional string cluster = 335221242;</code>\n\n@param value The cluster to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:host
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The ID of the host on which the running instance is located.\nInstances on the same host experience the lowest possible network\nlatency.\n</pre>\n\n<code>optional string host = 3208616;</code>\n\n@return The host.",
     :setter-doc
       "<pre>\n[Output Only] The ID of the host on which the running instance is located.\nInstances on the same host experience the lowest possible network\nlatency.\n</pre>\n\n<code>optional string host = 3208616;</code>\n\n@param value The host to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:subblock
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The ID of the sub-block in which the running instance is\nlocated. Instances in the same sub-block experience lower network latency\nthan instances in the same block.\n</pre>\n\n<code>optional string subblock = 70446669;</code>\n\n@return The subblock.",
     :setter-doc
       "<pre>\n[Output Only] The ID of the sub-block in which the running instance is\nlocated. Instances in the same sub-block experience lower network latency\nthan instances in the same block.\n</pre>\n\n<code>optional string subblock = 70446669;</code>\n\n@param value The subblock to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.ResourceStatusPhysicalHostTopology"
                          {:gcp.compute.v1/ResourceStatusPhysicalHostTopology
                             schema})