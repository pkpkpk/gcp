;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ProjectsSetDefaultNetworkTierRequest
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ProjectsSetDefaultNetworkTierRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ProjectsSetDefaultNetworkTierRequest"
   :gcp.dev/certification
     {:base-seed 1798810100108
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810100108 :standard 1798810100109 :stress 1798810100110}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:20.110910689Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ProjectsSetDefaultNetworkTierRequest
            ProjectsSetDefaultNetworkTierRequest$Builder
            ProjectsSetDefaultNetworkTierRequest$NetworkTier]))

(declare from-edn to-edn NetworkTier-from-edn NetworkTier-to-edn)

(def NetworkTier-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nDefault network tier to be set.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.ProjectsSetDefaultNetworkTierRequest.NetworkTier}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/ProjectsSetDefaultNetworkTierRequest.NetworkTier}
   "UNDEFINED_NETWORK_TIER" "FIXED_STANDARD" "PREMIUM" "STANDARD"
   "STANDARD_OVERRIDES_FIXED_STANDARD"])

(defn ^ProjectsSetDefaultNetworkTierRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ProjectsSetDefaultNetworkTierRequest
                  arg
                  :from-edn)
  (let [builder (ProjectsSetDefaultNetworkTierRequest/newBuilder)]
    (when (some? (get arg :networkTier))
      (.setNetworkTier builder (get arg :networkTier)))
    (.build builder)))

(defn to-edn
  [^ProjectsSetDefaultNetworkTierRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasNetworkTier arg) (assoc :networkTier
                                        (.getNetworkTier arg)))]
      (global/strict! :gcp.compute.v1/ProjectsSetDefaultNetworkTierRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ProjectsSetDefaultNetworkTierRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ProjectsSetDefaultNetworkTierRequest}
   [:networkTier
    {:optional true,
     :getter-doc
       "<pre>\nDefault network tier to be set.\nCheck the NetworkTier enum for the list of possible values.\n</pre>\n\n<code>optional string network_tier = 517397843;</code>\n\n@return The networkTier.",
     :setter-doc
       "<pre>\nDefault network tier to be set.\nCheck the NetworkTier enum for the list of possible values.\n</pre>\n\n<code>optional string network_tier = 517397843;</code>\n\n@param value The networkTier to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.ProjectsSetDefaultNetworkTierRequest"
  {:gcp.compute.v1/ProjectsSetDefaultNetworkTierRequest schema,
   :gcp.compute.v1/ProjectsSetDefaultNetworkTierRequest.NetworkTier
     NetworkTier-schema})