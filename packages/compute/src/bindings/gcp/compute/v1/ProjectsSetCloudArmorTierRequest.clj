;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ProjectsSetCloudArmorTierRequest
  {:doc "Protobuf type `google.cloud.compute.v1.ProjectsSetCloudArmorTierRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ProjectsSetCloudArmorTierRequest"
   :gcp.dev/certification
     {:base-seed 1798842825466
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842825466 :standard 1798842825467 :stress 1798842825468}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:45.469195840Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ProjectsSetCloudArmorTierRequest
            ProjectsSetCloudArmorTierRequest$Builder
            ProjectsSetCloudArmorTierRequest$CloudArmorTier]))

(declare from-edn to-edn CloudArmorTier-from-edn CloudArmorTier-to-edn)

(def CloudArmorTier-schema
  [:enum
   {:closed true,
    :doc
      "Managed protection tier to be set.\n\nProtobuf enum `google.cloud.compute.v1.ProjectsSetCloudArmorTierRequest.CloudArmorTier`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/ProjectsSetCloudArmorTierRequest.CloudArmorTier}
   "UNDEFINED_CLOUD_ARMOR_TIER" "CA_ENTERPRISE_ANNUAL" "CA_ENTERPRISE_PAYGO"
   "CA_STANDARD"])

(defn ^ProjectsSetCloudArmorTierRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ProjectsSetCloudArmorTierRequest
                  arg
                  :from-edn)
  (let [builder (ProjectsSetCloudArmorTierRequest/newBuilder)]
    (when (some? (get arg :cloudArmorTier))
      (.setCloudArmorTier builder (get arg :cloudArmorTier)))
    (.build builder)))

(defn to-edn
  [^ProjectsSetCloudArmorTierRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasCloudArmorTier arg) (assoc :cloudArmorTier
                                           (.getCloudArmorTier arg)))]
      (global/strict! :gcp.compute.v1/ProjectsSetCloudArmorTierRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type `google.cloud.compute.v1.ProjectsSetCloudArmorTierRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ProjectsSetCloudArmorTierRequest}
   [:cloudArmorTier
    {:optional true,
     :doc
       "Managed protection tier to be set.\nCheck the CloudArmorTier enum for the list of possible values.\n\n`optional string cloud_armor_tier = 4427052;`"}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.ProjectsSetCloudArmorTierRequest"
  {:gcp.compute.v1/ProjectsSetCloudArmorTierRequest schema,
   :gcp.compute.v1/ProjectsSetCloudArmorTierRequest.CloudArmorTier
     CloudArmorTier-schema})