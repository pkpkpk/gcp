;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ProjectsSetDefaultNetworkTierRequest
  {:doc
     "Protobuf type `google.cloud.compute.v1.ProjectsSetDefaultNetworkTierRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ProjectsSetDefaultNetworkTierRequest"
   :gcp.dev/certification
     {:base-seed 1798842826545
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842826545 :standard 1798842826546 :stress 1798842826547}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:46.548601872Z"}}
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
      "Default network tier to be set.\n\nProtobuf enum `google.cloud.compute.v1.ProjectsSetDefaultNetworkTierRequest.NetworkTier`",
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
      "Protobuf type `google.cloud.compute.v1.ProjectsSetDefaultNetworkTierRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ProjectsSetDefaultNetworkTierRequest}
   [:networkTier
    {:optional true,
     :doc
       "Default network tier to be set.\nCheck the NetworkTier enum for the list of possible values.\n\n`optional string network_tier = 517397843;`"}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.ProjectsSetDefaultNetworkTierRequest"
  {:gcp.compute.v1/ProjectsSetDefaultNetworkTierRequest schema,
   :gcp.compute.v1/ProjectsSetDefaultNetworkTierRequest.NetworkTier
     NetworkTier-schema})