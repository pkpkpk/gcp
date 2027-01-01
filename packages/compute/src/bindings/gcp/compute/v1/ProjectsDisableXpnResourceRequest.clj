;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ProjectsDisableXpnResourceRequest
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ProjectsDisableXpnResourceRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ProjectsDisableXpnResourceRequest"
   :gcp.dev/certification
     {:base-seed 1798810105324
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810105324 :standard 1798810105325 :stress 1798810105326}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:25.327815876Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.XpnResourceId :as XpnResourceId]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ProjectsDisableXpnResourceRequest
            ProjectsDisableXpnResourceRequest$Builder]))

(declare from-edn to-edn)

(defn ^ProjectsDisableXpnResourceRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ProjectsDisableXpnResourceRequest
                  arg
                  :from-edn)
  (let [builder (ProjectsDisableXpnResourceRequest/newBuilder)]
    (when (some? (get arg :xpnResource))
      (.setXpnResource builder (XpnResourceId/from-edn (get arg :xpnResource))))
    (.build builder)))

(defn to-edn
  [^ProjectsDisableXpnResourceRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasXpnResource arg) (assoc :xpnResource
                                        (XpnResourceId/to-edn (.getXpnResource
                                                                arg))))]
      (global/strict! :gcp.compute.v1/ProjectsDisableXpnResourceRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ProjectsDisableXpnResourceRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ProjectsDisableXpnResourceRequest}
   [:xpnResource
    {:optional true,
     :getter-doc
       "<pre>\nService resource (a.k.a service project) ID.\n</pre>\n\n<code>optional .google.cloud.compute.v1.XpnResourceId xpn_resource = 133384631;</code>\n\n@return The xpnResource.",
     :setter-doc
       "<pre>\nService resource (a.k.a service project) ID.\n</pre>\n\n<code>optional .google.cloud.compute.v1.XpnResourceId xpn_resource = 133384631;</code>"}
    :gcp.compute.v1/XpnResourceId]])

(global/include-registry! "gcp.compute.v1.ProjectsDisableXpnResourceRequest"
                          {:gcp.compute.v1/ProjectsDisableXpnResourceRequest
                             schema})