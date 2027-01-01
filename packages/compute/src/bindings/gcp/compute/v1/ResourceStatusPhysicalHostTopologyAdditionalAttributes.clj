;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ResourceStatusPhysicalHostTopologyAdditionalAttributes
  {:doc
     "<pre>\nAdditional location information of the running instance.\n</pre>\n\nProtobuf type {@code\ngoogle.cloud.compute.v1.ResourceStatusPhysicalHostTopologyAdditionalAttributes}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn
     "com.google.cloud.compute.v1.ResourceStatusPhysicalHostTopologyAdditionalAttributes"
   :gcp.dev/certification
     {:base-seed 1798810097112
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810097112 :standard 1798810097113 :stress 1798810097114}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:17.120431578Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1
            ResourceStatusPhysicalHostTopologyAdditionalAttributes
            ResourceStatusPhysicalHostTopologyAdditionalAttributes$Builder]))

(declare from-edn to-edn)

(defn ^ResourceStatusPhysicalHostTopologyAdditionalAttributes from-edn
  [arg]
  (global/strict!
    :gcp.compute.v1/ResourceStatusPhysicalHostTopologyAdditionalAttributes
    arg
    :from-edn)
  (let [builder
          (ResourceStatusPhysicalHostTopologyAdditionalAttributes/newBuilder)]
    (when (seq (get arg :acceleratorTopologyIds))
      (.putAllAcceleratorTopologyIds builder
                                     (global/stringify-keys
                                       (get arg :acceleratorTopologyIds))))
    (.build builder)))

(defn to-edn
  [^ResourceStatusPhysicalHostTopologyAdditionalAttributes arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAcceleratorTopologyIdsMap arg))
                  (assoc :acceleratorTopologyIds
                    (global/keywordize-keys (.getAcceleratorTopologyIdsMap
                                              arg))))]
      (global/strict!
        :gcp.compute.v1/ResourceStatusPhysicalHostTopologyAdditionalAttributes
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nAdditional location information of the running instance.\n</pre>\n\nProtobuf type {@code\ngoogle.cloud.compute.v1.ResourceStatusPhysicalHostTopologyAdditionalAttributes}",
    :gcp/category :protobuf-message,
    :gcp/key
      :gcp.compute.v1/ResourceStatusPhysicalHostTopologyAdditionalAttributes}
   [:acceleratorTopologyIds
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The IDs of the accelerator topologies the instance belongs to. For\nexample\nThe key will be topologies like \"4x4\", \"2x2x2\" and the value will be\nthe location ID of the topologies.\n</pre>\n\n<code>map&lt;string, string&gt; accelerator_topology_ids = 338216508;</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry!
  "gcp.compute.v1.ResourceStatusPhysicalHostTopologyAdditionalAttributes"
  {:gcp.compute.v1/ResourceStatusPhysicalHostTopologyAdditionalAttributes
     schema})