;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ProjectsEnableXpnResourceRequest
  {:doc "Protobuf type `google.cloud.compute.v1.ProjectsEnableXpnResourceRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ProjectsEnableXpnResourceRequest"
   :gcp.dev/certification
     {:base-seed 1798842832761
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842832761 :standard 1798842832762 :stress 1798842832763}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:52.764957938Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.XpnResourceId :as XpnResourceId]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ProjectsEnableXpnResourceRequest
            ProjectsEnableXpnResourceRequest$Builder]))

(declare from-edn to-edn)

(defn ^ProjectsEnableXpnResourceRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ProjectsEnableXpnResourceRequest
                  arg
                  :from-edn)
  (let [builder (ProjectsEnableXpnResourceRequest/newBuilder)]
    (when (some? (get arg :xpnResource))
      (.setXpnResource builder (XpnResourceId/from-edn (get arg :xpnResource))))
    (.build builder)))

(defn to-edn
  [^ProjectsEnableXpnResourceRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasXpnResource arg) (assoc :xpnResource
                                        (XpnResourceId/to-edn (.getXpnResource
                                                                arg))))]
      (global/strict! :gcp.compute.v1/ProjectsEnableXpnResourceRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type `google.cloud.compute.v1.ProjectsEnableXpnResourceRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ProjectsEnableXpnResourceRequest}
   [:xpnResource
    {:optional true,
     :doc
       "Service resource (a.k.a service project) ID.\n\n`optional .google.cloud.compute.v1.XpnResourceId xpn_resource = 133384631;`"}
    :gcp.compute.v1/XpnResourceId]])

(global/include-registry! "gcp.compute.v1.ProjectsEnableXpnResourceRequest"
                          {:gcp.compute.v1/ProjectsEnableXpnResourceRequest
                             schema})