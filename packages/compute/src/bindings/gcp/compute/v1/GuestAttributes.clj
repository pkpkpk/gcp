;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GuestAttributes
  {:doc
     "<pre>\nA guest attributes entry.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GuestAttributes}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GuestAttributes"
   :gcp.dev/certification
     {:base-seed 1798810103224
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810103224 :standard 1798810103225 :stress 1798810103226}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:23.231649458Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.GuestAttributesValue :as GuestAttributesValue]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GuestAttributes
            GuestAttributes$Builder]))

(declare from-edn to-edn)

(defn ^GuestAttributes from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GuestAttributes arg :from-edn)
  (let [builder (GuestAttributes/newBuilder)]
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :queryPath))
      (.setQueryPath builder (get arg :queryPath)))
    (when (some? (get arg :queryValue))
      (.setQueryValue builder
                      (GuestAttributesValue/from-edn (get arg :queryValue))))
    (when (some? (get arg :selfLink))
      (.setSelfLink builder (get arg :selfLink)))
    (when (some? (get arg :variableKey))
      (.setVariableKey builder (get arg :variableKey)))
    (when (some? (get arg :variableValue))
      (.setVariableValue builder (get arg :variableValue)))
    (.build builder)))

(defn to-edn
  [^GuestAttributes arg]
  (when arg
    (let [res (cond-> {}
                (.hasKind arg) (assoc :kind (.getKind arg))
                (.hasQueryPath arg) (assoc :queryPath (.getQueryPath arg))
                (.hasQueryValue arg) (assoc :queryValue
                                       (GuestAttributesValue/to-edn
                                         (.getQueryValue arg)))
                (.hasSelfLink arg) (assoc :selfLink (.getSelfLink arg))
                (.hasVariableKey arg) (assoc :variableKey (.getVariableKey arg))
                (.hasVariableValue arg) (assoc :variableValue
                                          (.getVariableValue arg)))]
      (global/strict! :gcp.compute.v1/GuestAttributes res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA guest attributes entry.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GuestAttributes}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GuestAttributes}
   [:kind
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Type of the resource. Alwayscompute#guestAttributes for guest attributes entry.\n</pre>\n\n<code>optional string kind = 3292052;</code>\n\n@return The kind."}
    [:string {:gen/max 1}]]
   [:queryPath
    {:optional true,
     :getter-doc
       "<pre>\nThe path to be queried. This can be the default namespace ('') or a\nnested namespace ('&#92;/') or a specified key\n('&#92;/&#92;').\n</pre>\n\n<code>optional string query_path = 368591164;</code>\n\n@return The queryPath.",
     :setter-doc
       "<pre>\nThe path to be queried. This can be the default namespace ('') or a\nnested namespace ('&#92;/') or a specified key\n('&#92;/&#92;').\n</pre>\n\n<code>optional string query_path = 368591164;</code>\n\n@param value The queryPath to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:queryValue
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The value of the requested queried path.\n</pre>\n\n<code>optional .google.cloud.compute.v1.GuestAttributesValue query_value = 157570874;</code>\n\n@return The queryValue."}
    :gcp.compute.v1/GuestAttributesValue]
   [:selfLink
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Server-defined URL for this resource.\n</pre>\n\n<code>optional string self_link = 456214797;</code>\n\n@return The selfLink."}
    [:string {:gen/max 1}]]
   [:variableKey
    {:optional true,
     :getter-doc
       "<pre>\nThe key to search for.\n</pre>\n\n<code>optional string variable_key = 164364828;</code>\n\n@return The variableKey.",
     :setter-doc
       "<pre>\nThe key to search for.\n</pre>\n\n<code>optional string variable_key = 164364828;</code>\n\n@param value The variableKey to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:variableValue
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The value found for the requested key.\n</pre>\n\n<code>optional string variable_value = 124582382;</code>\n\n@return The variableValue."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GuestAttributes"
                          {:gcp.compute.v1/GuestAttributes schema})