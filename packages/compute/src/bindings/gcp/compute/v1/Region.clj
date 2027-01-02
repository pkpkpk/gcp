;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Region
  {:doc
     "Represents a Region resource.\n\nA region is a geographical area where a resource is located. For more\ninformation, readRegions\nand Zones.\n\nProtobuf type `google.cloud.compute.v1.Region`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Region"
   :gcp.dev/certification
     {:base-seed 1798842834729
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842834729 :standard 1798842834730 :stress 1798842834731}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:54.750308427Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv seq some? when])
  (:require [gcp.compute.v1.DeprecationStatus :as DeprecationStatus]
            [gcp.compute.v1.Quota :as Quota]
            [gcp.compute.v1.QuotaStatusWarning :as QuotaStatusWarning]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Region Region$Builder Region$Status]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn Status-from-edn Status-to-edn)

(def Status-schema
  [:enum
   {:closed true,
    :doc
      "[Output Only] Status of the region, either UP orDOWN.\n\nProtobuf enum `google.cloud.compute.v1.Region.Status`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Region.Status} "UNDEFINED_STATUS" "DOWN" "UP"])

(defn ^Region from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Region arg :from-edn)
  (let [builder (Region/newBuilder)]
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
    (when (some? (get arg :quotaStatusWarning))
      (.setQuotaStatusWarning builder
                              (QuotaStatusWarning/from-edn
                                (get arg :quotaStatusWarning))))
    (when (seq (get arg :quotas))
      (.addAllQuotas builder (mapv Quota/from-edn (get arg :quotas))))
    (when (some? (get arg :selfLink))
      (.setSelfLink builder (get arg :selfLink)))
    (when (some? (get arg :status)) (.setStatus builder (get arg :status)))
    (when (some? (get arg :supportsPzs))
      (.setSupportsPzs builder (get arg :supportsPzs)))
    (when (seq (get arg :zones)) (.addAllZones builder (seq (get arg :zones))))
    (.build builder)))

(defn to-edn
  [^Region arg]
  (when arg
    (let [res (cond-> {}
                (.hasCreationTimestamp arg) (assoc :creationTimestamp
                                              (.getCreationTimestamp arg))
                (.hasDeprecated arg) (assoc :deprecated
                                       (DeprecationStatus/to-edn (.getDeprecated
                                                                   arg)))
                (.hasDescription arg) (assoc :description (.getDescription arg))
                (.hasId arg) (assoc :id (.getId arg))
                (.hasKind arg) (assoc :kind (.getKind arg))
                (.hasName arg) (assoc :name (.getName arg))
                (.hasQuotaStatusWarning arg) (assoc :quotaStatusWarning
                                               (QuotaStatusWarning/to-edn
                                                 (.getQuotaStatusWarning arg)))
                (seq (.getQuotasList arg))
                  (assoc :quotas (mapv Quota/to-edn (.getQuotasList arg)))
                (.hasSelfLink arg) (assoc :selfLink (.getSelfLink arg))
                (.hasStatus arg) (assoc :status (.getStatus arg))
                (.hasSupportsPzs arg) (assoc :supportsPzs (.getSupportsPzs arg))
                (seq (.getZonesList arg)) (assoc :zones
                                            (protobuf/ProtocolStringList-to-edn
                                              (.getZonesList arg))))]
      (global/strict! :gcp.compute.v1/Region res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents a Region resource.\n\nA region is a geographical area where a resource is located. For more\ninformation, readRegions\nand Zones.\n\nProtobuf type `google.cloud.compute.v1.Region`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Region}
   [:creationTimestamp
    {:optional true,
     :doc
       "[Output Only] Creation timestamp inRFC3339\ntext format.\n\n`optional string creation_timestamp = 30525366;`"}
    [:string {:gen/max 1}]]
   [:deprecated
    {:optional true,
     :doc
       "[Output Only] The deprecation status associated with this region.\n\n`optional .google.cloud.compute.v1.DeprecationStatus deprecated = 515138995;`"}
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
       "Output only. [Output Only] Type of the resource. Always compute#region for\nregions.\n\n`optional string kind = 3292052;`"}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "[Output Only] Name of the resource.\n\n`optional string name = 3373707;`"}
    [:string {:gen/max 1}]]
   [:quotaStatusWarning
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Warning of fetching the `quotas` field for this region. This\nfield is populated only if fetching of the `quotas` field fails.\n\n`optional .google.cloud.compute.v1.QuotaStatusWarning quota_status_warning = 302941430;`"}
    :gcp.compute.v1/QuotaStatusWarning]
   [:quotas
    {:optional true,
     :doc
       "[Output Only] Quotas assigned to this region.\n\n`repeated .google.cloud.compute.v1.Quota quotas = 125341947;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Quota]]
   [:selfLink
    {:optional true,
     :doc
       "[Output Only] Server-defined URL for the resource.\n\n`optional string self_link = 456214797;`"}
    [:string {:gen/max 1}]]
   [:status
    {:optional true,
     :doc
       "[Output Only] Status of the region, either UP orDOWN.\nCheck the Status enum for the list of possible values.\n\n`optional string status = 181260274;`"}
    [:string {:gen/max 1}]]
   [:supportsPzs
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Reserved for future use.\n\n`optional bool supports_pzs = 83983214;`"}
    :boolean]
   [:zones
    {:optional true,
     :doc
       "[Output Only] A list of zones available in this region, in the form of\nresource URLs.\n\n`repeated string zones = 116085319;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.compute.v1.Region"
                          {:gcp.compute.v1/Region schema,
                           :gcp.compute.v1/Region.Status Status-schema})