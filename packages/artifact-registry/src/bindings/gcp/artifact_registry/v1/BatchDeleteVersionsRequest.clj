;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.BatchDeleteVersionsRequest
  {:doc
     "The request to delete multiple versions across a repository.\n\nProtobuf type `google.devtools.artifactregistry.v1.BatchDeleteVersionsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.BatchDeleteVersionsRequest"
   :gcp.dev/certification
     {:base-seed 1798842802763
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842802763 :standard 1798842802764 :stress 1798842802765}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:22.777824400Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 BatchDeleteVersionsRequest
            BatchDeleteVersionsRequest$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^BatchDeleteVersionsRequest from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/BatchDeleteVersionsRequest
                  arg
                  :from-edn)
  (let [builder (BatchDeleteVersionsRequest/newBuilder)]
    (when (seq (get arg :names)) (.addAllNames builder (seq (get arg :names))))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^BatchDeleteVersionsRequest arg]
  (when arg
    (let [res (cond-> {:names (protobuf/ProtocolStringList-to-edn (.getNamesList
                                                                    arg))}
                (some->> (.getParent arg)
                         (not= ""))
                  (assoc :parent (.getParent arg))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.artifact-registry.v1/BatchDeleteVersionsRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The request to delete multiple versions across a repository.\n\nProtobuf type `google.devtools.artifactregistry.v1.BatchDeleteVersionsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/BatchDeleteVersionsRequest}
   [:names
    {:doc
       "Required. The names of the versions to delete.\nThe maximum number of versions deleted per batch is determined by the\nservice and is dependent on the available resources in the region.\n\n`repeated string names = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:parent
    {:optional true,
     :doc
       "The name of the repository holding all requested versions.\n\n`string parent = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :doc
       "If true, the request is performed without deleting data, following AIP-163.\n\n`bool validate_only = 3;`"}
    :boolean]])

(global/include-registry! "gcp.artifact-registry.v1.BatchDeleteVersionsRequest"
                          {:gcp.artifact-registry.v1/BatchDeleteVersionsRequest
                             schema})