;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Zone
  {:doc
     "<pre>\nRepresents a Zone resource.\n\nA zone is a deployment area. These deployment areas are subsets of a region.\nFor example the zone us-east1-b is located in theus-east1 region. For more information, readRegions and\nZones.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Zone}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Zone"
   :gcp.dev/certification
     {:base-seed 1798810102046
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810102046 :standard 1798810102047 :stress 1798810102048}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:22.068623253Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long seq some? when])
  (:require [gcp.compute.v1.DeprecationStatus :as DeprecationStatus]
            [gcp.compute.v1.ZoneResourceStatus :as ZoneResourceStatus]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Zone Zone$Builder Zone$Status]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn Status-from-edn Status-to-edn)

(def Status-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\n[Output Only] Status of the zone, either UP orDOWN.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Zone.Status}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Zone.Status} "UNDEFINED_STATUS" "DOWN" "UP"])

(defn ^Zone from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Zone arg :from-edn)
  (let [builder (Zone/newBuilder)]
    (when (seq (get arg :availableCpuPlatforms))
      (.addAllAvailableCpuPlatforms builder
                                    (seq (get arg :availableCpuPlatforms))))
    (when (some? (get arg :creationTimestamp))
      (.setCreationTimestamp builder (get arg :creationTimestamp)))
    (when (some? (get arg :deprecated))
      (.setDeprecated builder
                      (DeprecationStatus/from-edn (get arg :deprecated))))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :id)) (.setId builder (long (get arg :id))))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :region)) (.setRegion builder (get arg :region)))
    (when (some? (get arg :resourceStatus))
      (.setResourceStatus builder
                          (ZoneResourceStatus/from-edn (get arg
                                                            :resourceStatus))))
    (when (some? (get arg :selfLink))
      (.setSelfLink builder (get arg :selfLink)))
    (when (some? (get arg :status)) (.setStatus builder (get arg :status)))
    (when (some? (get arg :supportsPzs))
      (.setSupportsPzs builder (get arg :supportsPzs)))
    (.build builder)))

(defn to-edn
  [^Zone arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAvailableCpuPlatformsList arg))
                  (assoc :availableCpuPlatforms
                    (protobuf/ProtocolStringList-to-edn
                      (.getAvailableCpuPlatformsList arg)))
                (.hasCreationTimestamp arg) (assoc :creationTimestamp
                                              (.getCreationTimestamp arg))
                (.hasDeprecated arg) (assoc :deprecated
                                       (DeprecationStatus/to-edn (.getDeprecated
                                                                   arg)))
                (.hasDescription arg) (assoc :description (.getDescription arg))
                (.hasId arg) (assoc :id (.getId arg))
                (.hasKind arg) (assoc :kind (.getKind arg))
                (.hasName arg) (assoc :name (.getName arg))
                (.hasRegion arg) (assoc :region (.getRegion arg))
                (.hasResourceStatus arg) (assoc :resourceStatus
                                           (ZoneResourceStatus/to-edn
                                             (.getResourceStatus arg)))
                (.hasSelfLink arg) (assoc :selfLink (.getSelfLink arg))
                (.hasStatus arg) (assoc :status (.getStatus arg))
                (.hasSupportsPzs arg) (assoc :supportsPzs
                                        (.getSupportsPzs arg)))]
      (global/strict! :gcp.compute.v1/Zone res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents a Zone resource.\n\nA zone is a deployment area. These deployment areas are subsets of a region.\nFor example the zone us-east1-b is located in theus-east1 region. For more information, readRegions and\nZones.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Zone}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Zone}
   [:availableCpuPlatforms
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Available cpu/platform selections for the zone.\n</pre>\n\n<code>repeated string available_cpu_platforms = 175536531;</code>\n\n@return A list containing the availableCpuPlatforms.",
     :setter-doc
       "<pre>\n[Output Only] Available cpu/platform selections for the zone.\n</pre>\n\n<code>repeated string available_cpu_platforms = 175536531;</code>\n\n@param values The availableCpuPlatforms to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:creationTimestamp
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Creation timestamp inRFC3339\ntext format.\n</pre>\n\n<code>optional string creation_timestamp = 30525366;</code>\n\n@return The creationTimestamp.",
     :setter-doc
       "<pre>\n[Output Only] Creation timestamp inRFC3339\ntext format.\n</pre>\n\n<code>optional string creation_timestamp = 30525366;</code>\n\n@param value The creationTimestamp to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:deprecated
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The deprecation status associated with this zone.\n</pre>\n\n<code>optional .google.cloud.compute.v1.DeprecationStatus deprecated = 515138995;</code>\n\n@return The deprecated.",
     :setter-doc
       "<pre>\n[Output Only] The deprecation status associated with this zone.\n</pre>\n\n<code>optional .google.cloud.compute.v1.DeprecationStatus deprecated = 515138995;</code>"}
    :gcp.compute.v1/DeprecationStatus]
   [:description
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Textual description of the resource.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@return The description.",
     :setter-doc
       "<pre>\n[Output Only] Textual description of the resource.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:id
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The unique identifier for the resource. This identifier is\ndefined by the server.\n</pre>\n\n<code>optional uint64 id = 3355;</code>\n\n@return The id.",
     :setter-doc
       "<pre>\n[Output Only] The unique identifier for the resource. This identifier is\ndefined by the server.\n</pre>\n\n<code>optional uint64 id = 3355;</code>\n\n@param value The id to set.\n@return This builder for chaining."}
    :i64]
   [:kind
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Type of the resource. Always compute#zone for\nzones.\n</pre>\n\n<code>optional string kind = 3292052;</code>\n\n@return The kind."}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Name of the resource.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\n[Output Only] Name of the resource.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:region
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Full URL reference to the region which hosts the zone.\n</pre>\n\n<code>optional string region = 138946292;</code>\n\n@return The region.",
     :setter-doc
       "<pre>\n[Output Only] Full URL reference to the region which hosts the zone.\n</pre>\n\n<code>optional string region = 138946292;</code>\n\n@param value The region to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:resourceStatus
    {:optional true,
     :getter-doc
       "<code>optional .google.cloud.compute.v1.ZoneResourceStatus resource_status = 249429315;</code>\n\n@return The resourceStatus.",
     :setter-doc
       "<code>optional .google.cloud.compute.v1.ZoneResourceStatus resource_status = 249429315;\n</code>"}
    :gcp.compute.v1/ZoneResourceStatus]
   [:selfLink
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Server-defined URL for the resource.\n</pre>\n\n<code>optional string self_link = 456214797;</code>\n\n@return The selfLink.",
     :setter-doc
       "<pre>\n[Output Only] Server-defined URL for the resource.\n</pre>\n\n<code>optional string self_link = 456214797;</code>\n\n@param value The selfLink to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:status
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Status of the zone, either UP orDOWN.\nCheck the Status enum for the list of possible values.\n</pre>\n\n<code>optional string status = 181260274;</code>\n\n@return The status.",
     :setter-doc
       "<pre>\n[Output Only] Status of the zone, either UP orDOWN.\nCheck the Status enum for the list of possible values.\n</pre>\n\n<code>optional string status = 181260274;</code>\n\n@param value The status to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:supportsPzs
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Reserved for future use.\n</pre>\n\n<code>optional bool supports_pzs = 83983214;</code>\n\n@return The supportsPzs."}
    :boolean]])

(global/include-registry! "gcp.compute.v1.Zone"
                          {:gcp.compute.v1/Zone schema,
                           :gcp.compute.v1/Zone.Status Status-schema})