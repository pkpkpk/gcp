;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Zone
  {:doc
     "Represents a Zone resource.\n\nA zone is a deployment area. These deployment areas are subsets of a region.\nFor example the zone us-east1-b is located in theus-east1 region. For more information, readRegions and\nZones.\n\nProtobuf type `google.cloud.compute.v1.Zone`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Zone"
   :gcp.dev/certification
     {:base-seed 1798842828560
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842828560 :standard 1798842828561 :stress 1798842828562}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:48.581163789Z"}}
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
      "[Output Only] Status of the zone, either UP orDOWN.\n\nProtobuf enum `google.cloud.compute.v1.Zone.Status`",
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
      "Represents a Zone resource.\n\nA zone is a deployment area. These deployment areas are subsets of a region.\nFor example the zone us-east1-b is located in theus-east1 region. For more information, readRegions and\nZones.\n\nProtobuf type `google.cloud.compute.v1.Zone`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Zone}
   [:availableCpuPlatforms
    {:optional true,
     :doc
       "[Output Only] Available cpu/platform selections for the zone.\n\n`repeated string available_cpu_platforms = 175536531;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:creationTimestamp
    {:optional true,
     :doc
       "[Output Only] Creation timestamp inRFC3339\ntext format.\n\n`optional string creation_timestamp = 30525366;`"}
    [:string {:gen/max 1}]]
   [:deprecated
    {:optional true,
     :doc
       "[Output Only] The deprecation status associated with this zone.\n\n`optional .google.cloud.compute.v1.DeprecationStatus deprecated = 515138995;`"}
    :gcp.compute.v1/DeprecationStatus]
   [:description
    {:optional true,
     :doc
       "[Output Only] Textual description of the resource.\n\n`optional string description = 422937596;`"}
    [:string {:gen/max 1}]]
   [:id
    {:optional true,
     :doc
       "[Output Only] The unique identifier for the resource. This identifier is\ndefined by the server.\n\n`optional uint64 id = 3355;`"}
    :i64]
   [:kind
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Type of the resource. Always compute#zone for\nzones.\n\n`optional string kind = 3292052;`"}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "[Output Only] Name of the resource.\n\n`optional string name = 3373707;`"}
    [:string {:gen/max 1}]]
   [:region
    {:optional true,
     :doc
       "[Output Only] Full URL reference to the region which hosts the zone.\n\n`optional string region = 138946292;`"}
    [:string {:gen/max 1}]]
   [:resourceStatus
    {:optional true,
     :doc
       "`optional .google.cloud.compute.v1.ZoneResourceStatus resource_status = 249429315;`"}
    :gcp.compute.v1/ZoneResourceStatus]
   [:selfLink
    {:optional true,
     :doc
       "[Output Only] Server-defined URL for the resource.\n\n`optional string self_link = 456214797;`"}
    [:string {:gen/max 1}]]
   [:status
    {:optional true,
     :doc
       "[Output Only] Status of the zone, either UP orDOWN.\nCheck the Status enum for the list of possible values.\n\n`optional string status = 181260274;`"}
    [:string {:gen/max 1}]]
   [:supportsPzs
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Reserved for future use.\n\n`optional bool supports_pzs = 83983214;`"}
    :boolean]])

(global/include-registry! "gcp.compute.v1.Zone"
                          {:gcp.compute.v1/Zone schema,
                           :gcp.compute.v1/Zone.Status Status-schema})