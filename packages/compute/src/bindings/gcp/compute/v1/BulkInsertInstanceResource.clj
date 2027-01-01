;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.BulkInsertInstanceResource
  {:doc
     "<pre>\nA transient resource used in compute.instances.bulkInsert and\ncompute.regionInstances.bulkInsert . This resource is not persisted\nanywhere, it is used only for processing the requests.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.BulkInsertInstanceResource}"
   :file-git-sha "efb34974e8a6525d246ba6d83468498d57654404"
   :fqcn "com.google.cloud.compute.v1.BulkInsertInstanceResource"
   :gcp.dev/certification
     {:base-seed 1798810104310
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810104310 :standard 1798810104311 :stress 1798810104312}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:24.440563512Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long seq simple-keyword?
                   some? when])
  (:require [gcp.compute.v1.BulkInsertInstanceResourcePerInstanceProperties :as
             BulkInsertInstanceResourcePerInstanceProperties]
            [gcp.compute.v1.InstanceFlexibilityPolicy :as
             InstanceFlexibilityPolicy]
            [gcp.compute.v1.InstanceProperties :as InstanceProperties]
            [gcp.compute.v1.LocationPolicy :as LocationPolicy]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 BulkInsertInstanceResource
            BulkInsertInstanceResource$Builder]))

(declare from-edn to-edn)

(defn ^BulkInsertInstanceResource from-edn
  [arg]
  (global/strict! :gcp.compute.v1/BulkInsertInstanceResource arg :from-edn)
  (let [builder (BulkInsertInstanceResource/newBuilder)]
    (when (some? (get arg :count)) (.setCount builder (long (get arg :count))))
    (when (some? (get arg :instanceFlexibilityPolicy))
      (.setInstanceFlexibilityPolicy builder
                                     (InstanceFlexibilityPolicy/from-edn
                                       (get arg :instanceFlexibilityPolicy))))
    (when (some? (get arg :instanceProperties))
      (.setInstanceProperties builder
                              (InstanceProperties/from-edn
                                (get arg :instanceProperties))))
    (when (some? (get arg :locationPolicy))
      (.setLocationPolicy builder
                          (LocationPolicy/from-edn (get arg :locationPolicy))))
    (when (some? (get arg :minCount))
      (.setMinCount builder (long (get arg :minCount))))
    (when (some? (get arg :namePattern))
      (.setNamePattern builder (get arg :namePattern)))
    (when (seq (get arg :perInstanceProperties))
      (.putAllPerInstanceProperties
        builder
        (global/stringify-keys
          (get arg :perInstanceProperties)
          BulkInsertInstanceResourcePerInstanceProperties/from-edn)))
    (when (some? (get arg :sourceInstanceTemplate))
      (.setSourceInstanceTemplate builder (get arg :sourceInstanceTemplate)))
    (.build builder)))

(defn to-edn
  [^BulkInsertInstanceResource arg]
  (when arg
    (let [res (cond-> {}
                (.hasCount arg) (assoc :count (.getCount arg))
                (.hasInstanceFlexibilityPolicy arg)
                  (assoc :instanceFlexibilityPolicy
                    (InstanceFlexibilityPolicy/to-edn
                      (.getInstanceFlexibilityPolicy arg)))
                (.hasInstanceProperties arg) (assoc :instanceProperties
                                               (InstanceProperties/to-edn
                                                 (.getInstanceProperties arg)))
                (.hasLocationPolicy arg) (assoc :locationPolicy
                                           (LocationPolicy/to-edn
                                             (.getLocationPolicy arg)))
                (.hasMinCount arg) (assoc :minCount (.getMinCount arg))
                (.hasNamePattern arg) (assoc :namePattern (.getNamePattern arg))
                (seq (.getPerInstancePropertiesMap arg))
                  (assoc :perInstanceProperties
                    (global/keywordize-keys
                      (.getPerInstancePropertiesMap arg)
                      BulkInsertInstanceResourcePerInstanceProperties/to-edn))
                (.hasSourceInstanceTemplate arg) (assoc :sourceInstanceTemplate
                                                   (.getSourceInstanceTemplate
                                                     arg)))]
      (global/strict! :gcp.compute.v1/BulkInsertInstanceResource res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA transient resource used in compute.instances.bulkInsert and\ncompute.regionInstances.bulkInsert . This resource is not persisted\nanywhere, it is used only for processing the requests.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.BulkInsertInstanceResource}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/BulkInsertInstanceResource}
   [:count
    {:optional true,
     :getter-doc
       "<pre>\nThe maximum number of instances to create.\n</pre>\n\n<code>optional int64 count = 94851343;</code>\n\n@return The count.",
     :setter-doc
       "<pre>\nThe maximum number of instances to create.\n</pre>\n\n<code>optional int64 count = 94851343;</code>\n\n@param value The count to set.\n@return This builder for chaining."}
    :i64]
   [:instanceFlexibilityPolicy
    {:optional true,
     :getter-doc
       "<pre>\nA specification of alternative machine types to use when creating\ninstances. A single bulkInsert request can create instances with multiple\ndifferent machine types based on capacity and quota availability. This\nfield is supported only for regional bulkInsert requests. For more\ninformation, see About\ninstance flexibility for VMs created in bulk.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.InstanceFlexibilityPolicy instance_flexibility_policy = 26937090;\n</code>\n\n@return The instanceFlexibilityPolicy.",
     :setter-doc
       "<pre>\nA specification of alternative machine types to use when creating\ninstances. A single bulkInsert request can create instances with multiple\ndifferent machine types based on capacity and quota availability. This\nfield is supported only for regional bulkInsert requests. For more\ninformation, see About\ninstance flexibility for VMs created in bulk.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.InstanceFlexibilityPolicy instance_flexibility_policy = 26937090;\n</code>"}
    :gcp.compute.v1/InstanceFlexibilityPolicy]
   [:instanceProperties
    {:optional true,
     :getter-doc
       "<pre>\nThe instance properties defining the VM instances to be created. Required\nif sourceInstanceTemplate is not provided.\n</pre>\n\n<code>optional .google.cloud.compute.v1.InstanceProperties instance_properties = 215355165;\n</code>\n\n@return The instanceProperties.",
     :setter-doc
       "<pre>\nThe instance properties defining the VM instances to be created. Required\nif sourceInstanceTemplate is not provided.\n</pre>\n\n<code>optional .google.cloud.compute.v1.InstanceProperties instance_properties = 215355165;\n</code>"}
    :gcp.compute.v1/InstanceProperties]
   [:locationPolicy
    {:optional true,
     :getter-doc
       "<pre>\nPolicy for choosing target zone. For more information, seeCreate VMs in\nbulk.\n</pre>\n\n<code>optional .google.cloud.compute.v1.LocationPolicy location_policy = 465689852;</code>\n\n@return The locationPolicy.",
     :setter-doc
       "<pre>\nPolicy for choosing target zone. For more information, seeCreate VMs in\nbulk.\n</pre>\n\n<code>optional .google.cloud.compute.v1.LocationPolicy location_policy = 465689852;</code>"}
    :gcp.compute.v1/LocationPolicy]
   [:minCount
    {:optional true,
     :getter-doc
       "<pre>\nThe minimum number of instances to create. If no min_count is\nspecified then count is used as the default value. Ifmin_count instances cannot be created, then no instances will\nbe created and instances already created will be deleted.\n</pre>\n\n<code>optional int64 min_count = 523228386;</code>\n\n@return The minCount.",
     :setter-doc
       "<pre>\nThe minimum number of instances to create. If no min_count is\nspecified then count is used as the default value. Ifmin_count instances cannot be created, then no instances will\nbe created and instances already created will be deleted.\n</pre>\n\n<code>optional int64 min_count = 523228386;</code>\n\n@param value The minCount to set.\n@return This builder for chaining."}
    :i64]
   [:namePattern
    {:optional true,
     :getter-doc
       "<pre>\nThe string pattern used for the names of the VMs.\nEither name_pattern or per_instance_properties\nmust be set. The pattern must contain one continuous sequence of\nplaceholder hash characters (#) with each character corresponding to one\ndigit of the generated instance name. Example: a name_pattern\nof inst-#### generates instance names such asinst-0001 and inst-0002. If existing instances\nin the same project and zone have names that match the name pattern\nthen the generated instance numbers start after the biggest\nexisting number. For example, if there exists an instance with nameinst-0050, then instance names generated using the patterninst-#### begin with inst-0051. The name pattern\nplaceholder #...# can contain up to 18 characters.\n</pre>\n\n<code>optional string name_pattern = 413815260;</code>\n\n@return The namePattern.",
     :setter-doc
       "<pre>\nThe string pattern used for the names of the VMs.\nEither name_pattern or per_instance_properties\nmust be set. The pattern must contain one continuous sequence of\nplaceholder hash characters (#) with each character corresponding to one\ndigit of the generated instance name. Example: a name_pattern\nof inst-#### generates instance names such asinst-0001 and inst-0002. If existing instances\nin the same project and zone have names that match the name pattern\nthen the generated instance numbers start after the biggest\nexisting number. For example, if there exists an instance with nameinst-0050, then instance names generated using the patterninst-#### begin with inst-0051. The name pattern\nplaceholder #...# can contain up to 18 characters.\n</pre>\n\n<code>optional string name_pattern = 413815260;</code>\n\n@param value The namePattern to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:perInstanceProperties
    {:optional true,
     :getter-doc
       "<pre>\nPer-instance properties to be set on individual instances.\nKeys of this map specify requested instance names.\nCan be empty if name_pattern is used.\n</pre>\n\n<code>\nmap&lt;string, .google.cloud.compute.v1.BulkInsertInstanceResourcePerInstanceProperties&gt; per_instance_properties = 108502267;\n</code>",
     :setter-doc
       "<pre>\nPer-instance properties to be set on individual instances.\nKeys of this map specify requested instance names.\nCan be empty if name_pattern is used.\n</pre>\n\n<code>\nmap&lt;string, .google.cloud.compute.v1.BulkInsertInstanceResourcePerInstanceProperties&gt; per_instance_properties = 108502267;\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.compute.v1/BulkInsertInstanceResourcePerInstanceProperties]]
   [:sourceInstanceTemplate
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the instance template from which to create instances. You may\ncombine sourceInstanceTemplate withinstanceProperties to override specific values from an\nexisting instance template. Bulk API follows the semantics of JSON Merge\nPatch described by RFC\n7396.\n\nIt can be a full or partial URL. For example, the following are\nall valid URLs to an instance template:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/global/instanceTemplates/instanceTemplate\n- projects/project/global/instanceTemplates/instanceTemplate\n- global/instanceTemplates/instanceTemplate\n\n\n\nThis field is optional.\n</pre>\n\n<code>optional string source_instance_template = 332423616;</code>\n\n@return The sourceInstanceTemplate.",
     :setter-doc
       "<pre>\nSpecifies the instance template from which to create instances. You may\ncombine sourceInstanceTemplate withinstanceProperties to override specific values from an\nexisting instance template. Bulk API follows the semantics of JSON Merge\nPatch described by RFC\n7396.\n\nIt can be a full or partial URL. For example, the following are\nall valid URLs to an instance template:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/global/instanceTemplates/instanceTemplate\n- projects/project/global/instanceTemplates/instanceTemplate\n- global/instanceTemplates/instanceTemplate\n\n\n\nThis field is optional.\n</pre>\n\n<code>optional string source_instance_template = 332423616;</code>\n\n@param value The sourceInstanceTemplate to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.BulkInsertInstanceResource"
                          {:gcp.compute.v1/BulkInsertInstanceResource schema})