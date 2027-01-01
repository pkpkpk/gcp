;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ProjectsListXpnHostsRequest
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ProjectsListXpnHostsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ProjectsListXpnHostsRequest"
   :gcp.dev/certification
     {:base-seed 1798810098991
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810098991 :standard 1798810098992 :stress 1798810098993}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:18.994145659Z"}}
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
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ProjectsListXpnHostsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ProjectsListXpnHostsRequest}
   [:organization
    {:optional true,
     :getter-doc
       "<pre>\nOptional organization ID managed by Cloud Resource Manager, for which to\nlist shared VPC host projects. If not specified, the organization will be\ninferred from the project.\n</pre>\n\n<code>optional string organization = 105180467;</code>\n\n@return The organization.",
     :setter-doc
       "<pre>\nOptional organization ID managed by Cloud Resource Manager, for which to\nlist shared VPC host projects. If not specified, the organization will be\ninferred from the project.\n</pre>\n\n<code>optional string organization = 105180467;</code>\n\n@param value The organization to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.ProjectsListXpnHostsRequest"
                          {:gcp.compute.v1/ProjectsListXpnHostsRequest schema})