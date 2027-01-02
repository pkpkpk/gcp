;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.XpnResourceId
  {:doc
     "Service resource (a.k.a service project) ID.\n\nProtobuf type `google.cloud.compute.v1.XpnResourceId`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.XpnResourceId"
   :gcp.dev/certification
     {:base-seed 1798842832174
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842832174 :standard 1798842832175 :stress 1798842832176}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:52.178707583Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 XpnResourceId XpnResourceId$Builder
            XpnResourceId$Type]))

(declare from-edn to-edn Type-from-edn Type-to-edn)

(def Type-schema
  [:enum
   {:closed true,
    :doc
      "The type of the service resource.\n\nProtobuf enum `google.cloud.compute.v1.XpnResourceId.Type`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/XpnResourceId.Type} "UNDEFINED_TYPE" "PROJECT"
   "XPN_RESOURCE_TYPE_UNSPECIFIED"])

(defn ^XpnResourceId from-edn
  [arg]
  (global/strict! :gcp.compute.v1/XpnResourceId arg :from-edn)
  (let [builder (XpnResourceId/newBuilder)]
    (when (some? (get arg :id)) (.setId builder (get arg :id)))
    (when (some? (get arg :type)) (.setType builder (get arg :type)))
    (.build builder)))

(defn to-edn
  [^XpnResourceId arg]
  (when arg
    (let [res (cond-> {}
                (.hasId arg) (assoc :id (.getId arg))
                (.hasType arg) (assoc :type (.getType arg)))]
      (global/strict! :gcp.compute.v1/XpnResourceId res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Service resource (a.k.a service project) ID.\n\nProtobuf type `google.cloud.compute.v1.XpnResourceId`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/XpnResourceId}
   [:id
    {:optional true,
     :doc
       "The ID of the service resource. In the case of projects, this field\nsupports project id (e.g., my-project-123) and project number\n(e.g. 12345678).\n\n`optional string id = 3355;`"}
    [:string {:gen/max 1}]]
   [:type
    {:optional true,
     :doc
       "The type of the service resource.\nCheck the Type enum for the list of possible values.\n\n`optional string type = 3575610;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.XpnResourceId"
                          {:gcp.compute.v1/XpnResourceId schema,
                           :gcp.compute.v1/XpnResourceId.Type Type-schema})