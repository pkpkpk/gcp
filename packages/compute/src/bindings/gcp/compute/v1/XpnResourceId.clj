;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.XpnResourceId
  {:doc
     "<pre>\nService resource (a.k.a service project) ID.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.XpnResourceId}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.XpnResourceId"
   :gcp.dev/certification
     {:base-seed 1798810105295
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810105295 :standard 1798810105296 :stress 1798810105297}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:25.298925432Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 XpnResourceId XpnResourceId$Builder
            XpnResourceId$Type]))

(declare from-edn to-edn Type-from-edn Type-to-edn)

(def Type-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe type of the service resource.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.XpnResourceId.Type}",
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
      "<pre>\nService resource (a.k.a service project) ID.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.XpnResourceId}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/XpnResourceId}
   [:id
    {:optional true,
     :getter-doc
       "<pre>\nThe ID of the service resource. In the case of projects, this field\nsupports project id (e.g., my-project-123) and project number\n(e.g. 12345678).\n</pre>\n\n<code>optional string id = 3355;</code>\n\n@return The id.",
     :setter-doc
       "<pre>\nThe ID of the service resource. In the case of projects, this field\nsupports project id (e.g., my-project-123) and project number\n(e.g. 12345678).\n</pre>\n\n<code>optional string id = 3355;</code>\n\n@param value The id to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:type
    {:optional true,
     :getter-doc
       "<pre>\nThe type of the service resource.\nCheck the Type enum for the list of possible values.\n</pre>\n\n<code>optional string type = 3575610;</code>\n\n@return The type.",
     :setter-doc
       "<pre>\nThe type of the service resource.\nCheck the Type enum for the list of possible values.\n</pre>\n\n<code>optional string type = 3575610;</code>\n\n@param value The type to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.XpnResourceId"
                          {:gcp.compute.v1/XpnResourceId schema,
                           :gcp.compute.v1/XpnResourceId.Type Type-schema})