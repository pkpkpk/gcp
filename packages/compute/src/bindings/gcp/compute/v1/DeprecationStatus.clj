;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DeprecationStatus
  {:doc
     "<pre>\nDeprecation status for a public resource.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DeprecationStatus}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DeprecationStatus"
   :gcp.dev/certification
     {:base-seed 1798810096335
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810096335 :standard 1798810096336 :stress 1798810096337}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:16.339855353Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DeprecationStatus
            DeprecationStatus$Builder DeprecationStatus$State]))

(declare from-edn to-edn State-from-edn State-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe deprecation state of this resource. This can be ACTIVE,DEPRECATED, OBSOLETE, or DELETED.\nOperations which communicate the end of life date for an image, can useACTIVE. Operations which create a new resource using aDEPRECATED resource will return successfully, but with a\nwarning indicating the deprecated resource and recommending its\nreplacement. Operations which use OBSOLETE orDELETED resources will be rejected and result in an error.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.DeprecationStatus.State}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/DeprecationStatus.State} "UNDEFINED_STATE" "ACTIVE"
   "DELETED" "DEPRECATED" "OBSOLETE"])

(defn ^DeprecationStatus from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DeprecationStatus arg :from-edn)
  (let [builder (DeprecationStatus/newBuilder)]
    (when (some? (get arg :deleted)) (.setDeleted builder (get arg :deleted)))
    (when (some? (get arg :deprecated))
      (.setDeprecated builder (get arg :deprecated)))
    (when (some? (get arg :obsolete))
      (.setObsolete builder (get arg :obsolete)))
    (when (some? (get arg :replacement))
      (.setReplacement builder (get arg :replacement)))
    (when (some? (get arg :state)) (.setState builder (get arg :state)))
    (.build builder)))

(defn to-edn
  [^DeprecationStatus arg]
  (when arg
    (let [res (cond-> {}
                (.hasDeleted arg) (assoc :deleted (.getDeleted arg))
                (.hasDeprecated arg) (assoc :deprecated (.getDeprecated arg))
                (.hasObsolete arg) (assoc :obsolete (.getObsolete arg))
                (.hasReplacement arg) (assoc :replacement (.getReplacement arg))
                (.hasState arg) (assoc :state (.getState arg)))]
      (global/strict! :gcp.compute.v1/DeprecationStatus res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDeprecation status for a public resource.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DeprecationStatus}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DeprecationStatus}
   [:deleted
    {:optional true,
     :getter-doc
       "<pre>\nAn optional RFC3339 timestamp on or after which the state of this\nresource is intended to change to DELETED. This is only\ninformational and the status will not change unless the client explicitly\nchanges it.\n</pre>\n\n<code>optional string deleted = 476721177;</code>\n\n@return The deleted.",
     :setter-doc
       "<pre>\nAn optional RFC3339 timestamp on or after which the state of this\nresource is intended to change to DELETED. This is only\ninformational and the status will not change unless the client explicitly\nchanges it.\n</pre>\n\n<code>optional string deleted = 476721177;</code>\n\n@param value The deleted to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:deprecated
    {:optional true,
     :getter-doc
       "<pre>\nAn optional RFC3339 timestamp on or after which the state of this\nresource is intended to change to DEPRECATED. This is only\ninformational and the status will not change unless the client explicitly\nchanges it.\n</pre>\n\n<code>optional string deprecated = 515138995;</code>\n\n@return The deprecated.",
     :setter-doc
       "<pre>\nAn optional RFC3339 timestamp on or after which the state of this\nresource is intended to change to DEPRECATED. This is only\ninformational and the status will not change unless the client explicitly\nchanges it.\n</pre>\n\n<code>optional string deprecated = 515138995;</code>\n\n@param value The deprecated to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:obsolete
    {:optional true,
     :getter-doc
       "<pre>\nAn optional RFC3339 timestamp on or after which the state of this\nresource is intended to change to OBSOLETE. This is only\ninformational and the status will not change unless the client explicitly\nchanges it.\n</pre>\n\n<code>optional string obsolete = 357647769;</code>\n\n@return The obsolete.",
     :setter-doc
       "<pre>\nAn optional RFC3339 timestamp on or after which the state of this\nresource is intended to change to OBSOLETE. This is only\ninformational and the status will not change unless the client explicitly\nchanges it.\n</pre>\n\n<code>optional string obsolete = 357647769;</code>\n\n@param value The obsolete to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:replacement
    {:optional true,
     :getter-doc
       "<pre>\nThe URL of the suggested replacement for a deprecated resource.\nThe suggested replacement resource must be the same kind of resource as the\ndeprecated resource.\n</pre>\n\n<code>optional string replacement = 430919186;</code>\n\n@return The replacement.",
     :setter-doc
       "<pre>\nThe URL of the suggested replacement for a deprecated resource.\nThe suggested replacement resource must be the same kind of resource as the\ndeprecated resource.\n</pre>\n\n<code>optional string replacement = 430919186;</code>\n\n@param value The replacement to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:state
    {:optional true,
     :getter-doc
       "<pre>\nThe deprecation state of this resource. This can be ACTIVE,DEPRECATED, OBSOLETE, or DELETED.\nOperations which communicate the end of life date for an image, can useACTIVE. Operations which create a new resource using aDEPRECATED resource will return successfully, but with a\nwarning indicating the deprecated resource and recommending its\nreplacement. Operations which use OBSOLETE orDELETED resources will be rejected and result in an error.\nCheck the State enum for the list of possible values.\n</pre>\n\n<code>optional string state = 109757585;</code>\n\n@return The state.",
     :setter-doc
       "<pre>\nThe deprecation state of this resource. This can be ACTIVE,DEPRECATED, OBSOLETE, or DELETED.\nOperations which communicate the end of life date for an image, can useACTIVE. Operations which create a new resource using aDEPRECATED resource will return successfully, but with a\nwarning indicating the deprecated resource and recommending its\nreplacement. Operations which use OBSOLETE orDELETED resources will be rejected and result in an error.\nCheck the State enum for the list of possible values.\n</pre>\n\n<code>optional string state = 109757585;</code>\n\n@param value The state to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.DeprecationStatus"
                          {:gcp.compute.v1/DeprecationStatus schema,
                           :gcp.compute.v1/DeprecationStatus.State
                             State-schema})