;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.StartInstanceRequest
  {:doc
     "<pre>\nRequest message for starting an Instance.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.StartInstanceRequest}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.StartInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798408505869
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408505869 :standard 1798408505870 :stress 1798408505871}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:55:08.531035611Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 StartInstanceRequest
            StartInstanceRequest$Builder]))

(declare from-edn to-edn)

(defn ^StartInstanceRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/StartInstanceRequest arg :from-edn)
  (let [builder (StartInstanceRequest/newBuilder)]
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^StartInstanceRequest arg]
  {:post [(global/strict! :gcp.run.v2/StartInstanceRequest % :to-edn)]}
  (when arg
    (cond-> {:name (.getName arg)}
      (some->> (.getEtag arg)
               (not= ""))
        (assoc :etag (.getEtag arg))
      (.getValidateOnly arg) (assoc :validateOnly (.getValidateOnly arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for starting an Instance.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.StartInstanceRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/StartInstanceRequest}
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A system-generated fingerprint for this version of the resource.\nThis may be used to detect modification conflict during updates.\n</pre>\n\n<code>string etag = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nOptional. A system-generated fingerprint for this version of the resource.\nThis may be used to detect modification conflict during updates.\n</pre>\n\n<code>string etag = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the Instance to start.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the Instance to start.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Indicates that the request should be validated without actually\nstopping any resources.\n</pre>\n\n<code>bool validate_only = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nOptional. Indicates that the request should be validated without actually\nstopping any resources.\n</pre>\n\n<code>bool validate_only = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.run.v2.StartInstanceRequest"
                          {:gcp.run.v2/StartInstanceRequest schema})