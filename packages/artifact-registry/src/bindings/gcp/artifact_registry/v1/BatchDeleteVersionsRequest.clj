;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.BatchDeleteVersionsRequest
  {:doc
     "<pre>\nThe request to delete multiple versions across a repository.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.BatchDeleteVersionsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.BatchDeleteVersionsRequest"
   :gcp.dev/certification
     {:base-seed 1798404351388
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404351388 :standard 1798404351389 :stress 1798404351390}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:45:52.903648899Z"}}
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
  {:post [(global/strict! :gcp.artifact-registry.v1/BatchDeleteVersionsRequest
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:names (protobuf/ProtocolStringList-to-edn (.getNamesList arg))}
      (some->> (.getParent arg)
               (not= ""))
        (assoc :parent (.getParent arg))
      (.getValidateOnly arg) (assoc :validateOnly (.getValidateOnly arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to delete multiple versions across a repository.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.BatchDeleteVersionsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/BatchDeleteVersionsRequest}
   [:names
    {:getter-doc
       "<pre>\nRequired. The names of the versions to delete.\nThe maximum number of versions deleted per batch is determined by the\nservice and is dependent on the available resources in the region.\n</pre>\n\n<code>\nrepeated string names = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return A list containing the names.",
     :setter-doc
       "<pre>\nRequired. The names of the versions to delete.\nThe maximum number of versions deleted per batch is determined by the\nservice and is dependent on the available resources in the region.\n</pre>\n\n<code>\nrepeated string names = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param values The names to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:parent
    {:optional true,
     :getter-doc
       "<pre>\nThe name of the repository holding all requested versions.\n</pre>\n\n<code>string parent = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nThe name of the repository holding all requested versions.\n</pre>\n\n<code>string parent = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nIf true, the request is performed without deleting data, following AIP-163.\n</pre>\n\n<code>bool validate_only = 3;</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nIf true, the request is performed without deleting data, following AIP-163.\n</pre>\n\n<code>bool validate_only = 3;</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.artifact-registry.v1.BatchDeleteVersionsRequest"
                          {:gcp.artifact-registry.v1/BatchDeleteVersionsRequest
                             schema})