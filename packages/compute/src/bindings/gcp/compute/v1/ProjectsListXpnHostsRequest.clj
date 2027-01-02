;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ProjectsListXpnHostsRequest
  {:doc "Protobuf type `google.cloud.compute.v1.ProjectsListXpnHostsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ProjectsListXpnHostsRequest"
   :gcp.dev/certification
     {:base-seed 1798842825320
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842825320 :standard 1798842825321 :stress 1798842825322}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:45.323523752Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ProjectsListXpnHostsRequest
            ProjectsListXpnHostsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ProjectsListXpnHostsRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ProjectsListXpnHostsRequest arg :from-edn)
  (let [builder (ProjectsListXpnHostsRequest/newBuilder)]
    (when (some? (get arg :organization))
      (.setOrganization builder (get arg :organization)))
    (.build builder)))

(defn to-edn
  [^ProjectsListXpnHostsRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasOrganization arg) (assoc :organization
                                         (.getOrganization arg)))]
      (global/strict! :gcp.compute.v1/ProjectsListXpnHostsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.ProjectsListXpnHostsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ProjectsListXpnHostsRequest}
   [:organization
    {:optional true,
     :doc
       "Optional organization ID managed by Cloud Resource Manager, for which to\nlist shared VPC host projects. If not specified, the organization will be\ninferred from the project.\n\n`optional string organization = 105180467;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.ProjectsListXpnHostsRequest"
                          {:gcp.compute.v1/ProjectsListXpnHostsRequest schema})