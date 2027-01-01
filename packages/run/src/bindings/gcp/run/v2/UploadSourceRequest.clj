;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.UploadSourceRequest
  {:doc
     "<pre>\nThe request message for the UploadSource method.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.UploadSourceRequest}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.UploadSourceRequest"
   :gcp.dev/certification
     {:base-seed 1798637214057
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637214057 :standard 1798637214058 :stress 1798637214059}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:54.075614447Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 UploadSourceRequest
            UploadSourceRequest$Builder UploadSourceRequest$TargetCase]))

(declare from-edn to-edn TargetCase-from-edn TargetCase-to-edn)

(def TargetCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/UploadSourceRequest.TargetCase} "SERVICE"
   "TARGET_NOT_SET"])

(defn ^UploadSourceRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/UploadSourceRequest arg :from-edn)
  (let [builder (UploadSourceRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (cond (contains? arg :service) (.setService builder (get arg :service)))
    (.build builder)))

(defn to-edn
  [^UploadSourceRequest arg]
  (when arg
    (let [res (let [res (cond-> {:parent (.getParent arg)})
                    res (case (.name (.getTargetCase arg))
                          "SERVICE" (assoc res :service (.getService arg))
                          res)]
                res)]
      (global/strict! :gcp.run.v2/UploadSourceRequest res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nThe request message for the UploadSource method.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.UploadSourceRequest}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.run.v2/UploadSourceRequest}
   [:map {:closed true}
    [:parent
     {:getter-doc
        "<pre>\nRequired. The project and location in which the source archive should be\nuploaded to, specified in the format `projects/&#42;&#47;locations/&#42;`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
      :setter-doc
        "<pre>\nRequired. The project and location in which the source archive should be\nuploaded to, specified in the format `projects/&#42;&#47;locations/&#42;`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:service
     {:optional true,
      :getter-doc
        "<pre>\nThe name of Cloud Run Service upload source archive will be used for.\n</pre>\n\n<code>string service = 2 [(.google.api.resource_reference) = { ... }</code>\n\n@return The service.",
      :setter-doc
        "<pre>\nThe name of Cloud Run Service upload source archive will be used for.\n</pre>\n\n<code>string service = 2 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The service to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]]
   [:fn {:error/message "Only one of these keys may be present: #{:service}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:service})) 1)))]])

(global/include-registry! "gcp.run.v2.UploadSourceRequest"
                          {:gcp.run.v2/UploadSourceRequest schema,
                           :gcp.run.v2/UploadSourceRequest.TargetCase
                             TargetCase-schema})