;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetZoneRequest
  {:doc
     "<pre>\nA request message for Zones.Get. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GetZoneRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetZoneRequest"
   :gcp.dev/certification
     {:base-seed 1798810107312
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810107312 :standard 1798810107313 :stress 1798810107314}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:27.315898843Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetZoneRequest GetZoneRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetZoneRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetZoneRequest arg :from-edn)
  (let [builder (GetZoneRequest/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^GetZoneRequest arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg), :zone (.getZone arg)})]
      (global/strict! :gcp.compute.v1/GetZoneRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA request message for Zones.Get. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GetZoneRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetZoneRequest}
   [:project
    {:getter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>string project = 227560217 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The project.",
     :setter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>string project = 227560217 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The project to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:zone
    {:getter-doc
       "<pre>\nName of the zone resource to return.\n</pre>\n\n<code>string zone = 3744684 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The zone.",
     :setter-doc
       "<pre>\nName of the zone resource to return.\n</pre>\n\n<code>string zone = 3744684 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The zone to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GetZoneRequest"
                          {:gcp.compute.v1/GetZoneRequest schema})