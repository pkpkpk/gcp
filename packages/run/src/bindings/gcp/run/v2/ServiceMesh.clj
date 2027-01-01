;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ServiceMesh
  {:doc
     "<pre>\nSettings for Cloud Service Mesh. For more information see\nhttps://cloud.google.com/service-mesh/docs/overview.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ServiceMesh}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ServiceMesh"
   :gcp.dev/certification
     {:base-seed 1798637207279
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637207279 :standard 1798637207280 :stress 1798637207281}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:47.282340461Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 ServiceMesh ServiceMesh$Builder]))

(declare from-edn to-edn)

(defn ^ServiceMesh from-edn
  [arg]
  (global/strict! :gcp.run.v2/ServiceMesh arg :from-edn)
  (let [builder (ServiceMesh/newBuilder)]
    (when (some? (get arg :mesh)) (.setMesh builder (get arg :mesh)))
    (.build builder)))

(defn to-edn
  [^ServiceMesh arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getMesh arg)
                         (not= ""))
                  (assoc :mesh (.getMesh arg)))]
      (global/strict! :gcp.run.v2/ServiceMesh res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nSettings for Cloud Service Mesh. For more information see\nhttps://cloud.google.com/service-mesh/docs/overview.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ServiceMesh}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ServiceMesh}
   [:mesh
    {:optional true,
     :getter-doc
       "<pre>\nThe Mesh resource name. Format:\n`projects/{project}/locations/global/meshes/{mesh}`, where `{project}` can\nbe project id or number.\n</pre>\n\n<code>string mesh = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@return The mesh.",
     :setter-doc
       "<pre>\nThe Mesh resource name. Format:\n`projects/{project}/locations/global/meshes/{mesh}`, where `{project}` can\nbe project id or number.\n</pre>\n\n<code>string mesh = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The mesh to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.ServiceMesh"
                          {:gcp.run.v2/ServiceMesh schema})