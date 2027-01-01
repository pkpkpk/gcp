;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DeleteZoneOperationRequest
  {:doc
     "<pre>\nA request message for ZoneOperations.Delete. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DeleteZoneOperationRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DeleteZoneOperationRequest"
   :gcp.dev/certification
     {:base-seed 1798810106619
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810106619 :standard 1798810106620 :stress 1798810106621}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:26.622806206Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DeleteZoneOperationRequest
            DeleteZoneOperationRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteZoneOperationRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DeleteZoneOperationRequest arg :from-edn)
  (let [builder (DeleteZoneOperationRequest/newBuilder)]
    (when (some? (get arg :operation))
      (.setOperation builder (get arg :operation)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^DeleteZoneOperationRequest arg]
  (when arg
    (let [res (cond-> {:operation (.getOperation arg),
                       :project (.getProject arg),
                       :zone (.getZone arg)})]
      (global/strict! :gcp.compute.v1/DeleteZoneOperationRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA request message for ZoneOperations.Delete. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DeleteZoneOperationRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DeleteZoneOperationRequest}
   [:operation
    {:getter-doc
       "<pre>\nName of the Operations resource to delete, or its unique numeric\nidentifier.\n</pre>\n\n<code>string operation = 52090215 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The operation.",
     :setter-doc
       "<pre>\nName of the Operations resource to delete, or its unique numeric\nidentifier.\n</pre>\n\n<code>string operation = 52090215 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The operation to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:project
    {:getter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>string project = 227560217 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The project.",
     :setter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>string project = 227560217 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The project to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:zone
    {:getter-doc
       "<pre>\nName of the zone for this request.\n</pre>\n\n<code>string zone = 3744684 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The zone.",
     :setter-doc
       "<pre>\nName of the zone for this request.\n</pre>\n\n<code>string zone = 3744684 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The zone to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.DeleteZoneOperationRequest"
                          {:gcp.compute.v1/DeleteZoneOperationRequest schema})