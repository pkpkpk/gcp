;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Region
  {:doc
     "<pre>\nRepresents a Region resource.\n\nA region is a geographical area where a resource is located. For more\ninformation, readRegions\nand Zones.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Region}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Region"
   :gcp.dev/certification
     {:base-seed 1798810107554
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810107554 :standard 1798810107555 :stress 1798810107556}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:27.573857708Z"}}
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
      "<pre>\n[Output Only] Status of the region, either UP orDOWN.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Region.Status}",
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
      "<pre>\nRepresents a Region resource.\n\nA region is a geographical area where a resource is located. For more\ninformation, readRegions\nand Zones.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Region}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Region}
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
       "<pre>\n[Output Only] The deprecation status associated with this region.\n</pre>\n\n<code>optional .google.cloud.compute.v1.DeprecationStatus deprecated = 515138995;</code>\n\n@return The deprecated.",
     :setter-doc
       "<pre>\n[Output Only] The deprecation status associated with this region.\n</pre>\n\n<code>optional .google.cloud.compute.v1.DeprecationStatus deprecated = 515138995;</code>"}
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
       "<pre>\nOutput only. [Output Only] Type of the resource. Always compute#region for\nregions.\n</pre>\n\n<code>optional string kind = 3292052;</code>\n\n@return The kind."}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Name of the resource.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\n[Output Only] Name of the resource.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:quotaStatusWarning
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Warning of fetching the `quotas` field for this region. This\nfield is populated only if fetching of the `quotas` field fails.\n</pre>\n\n<code>optional .google.cloud.compute.v1.QuotaStatusWarning quota_status_warning = 302941430;\n</code>\n\n@return The quotaStatusWarning."}
    :gcp.compute.v1/QuotaStatusWarning]
   [:quotas
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Quotas assigned to this region.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Quota quotas = 125341947;</code>",
     :setter-doc
       "<pre>\n[Output Only] Quotas assigned to this region.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Quota quotas = 125341947;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Quota]]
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
       "<pre>\n[Output Only] Status of the region, either UP orDOWN.\nCheck the Status enum for the list of possible values.\n</pre>\n\n<code>optional string status = 181260274;</code>\n\n@return The status.",
     :setter-doc
       "<pre>\n[Output Only] Status of the region, either UP orDOWN.\nCheck the Status enum for the list of possible values.\n</pre>\n\n<code>optional string status = 181260274;</code>\n\n@param value The status to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:supportsPzs
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Reserved for future use.\n</pre>\n\n<code>optional bool supports_pzs = 83983214;</code>\n\n@return The supportsPzs."}
    :boolean]
   [:zones
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] A list of zones available in this region, in the form of\nresource URLs.\n</pre>\n\n<code>repeated string zones = 116085319;</code>\n\n@return A list containing the zones.",
     :setter-doc
       "<pre>\n[Output Only] A list of zones available in this region, in the form of\nresource URLs.\n</pre>\n\n<code>repeated string zones = 116085319;</code>\n\n@param values The zones to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.compute.v1.Region"
                          {:gcp.compute.v1/Region schema,
                           :gcp.compute.v1/Region.Status Status-schema})