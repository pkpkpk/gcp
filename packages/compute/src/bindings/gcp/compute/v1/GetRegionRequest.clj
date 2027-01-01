;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetRegionRequest
  {:doc
     "<pre>\nA request message for Regions.Get. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GetRegionRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.GetRegionRequest"
   :gcp.dev/certification
     {:base-seed 1798810106516
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810106516 :standard 1798810106517 :stress 1798810106518}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:26.519859771Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetRegionRequest
            GetRegionRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetRegionRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetRegionRequest arg :from-edn)
  (let [builder (GetRegionRequest/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :region)) (.setRegion builder (get arg :region)))
    (.build builder)))

(defn to-edn
  [^GetRegionRequest arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg), :region (.getRegion arg)})]
      (global/strict! :gcp.compute.v1/GetRegionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA request message for Regions.Get. See the method description for details.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GetRegionRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetRegionRequest}
   [:project
    {:getter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>string project = 227560217 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The project.",
     :setter-doc
       "<pre>\nProject ID for this request.\n</pre>\n\n<code>string project = 227560217 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The project to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:region
    {:getter-doc
       "<pre>\nName of the region resource to return.\n</pre>\n\n<code>string region = 138946292 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The region.",
     :setter-doc
       "<pre>\nName of the region resource to return.\n</pre>\n\n<code>string region = 138946292 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The region to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.GetRegionRequest"
                          {:gcp.compute.v1/GetRegionRequest schema})