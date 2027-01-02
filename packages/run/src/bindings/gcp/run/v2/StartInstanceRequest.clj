;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.StartInstanceRequest
  {:doc
     "Request message for starting an Instance.\n\nProtobuf type `google.cloud.run.v2.StartInstanceRequest`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.StartInstanceRequest"
   :gcp.dev/certification
     {:base-seed 1798842888795
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842888795 :standard 1798842888796 :stress 1798842888797}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:48.799470596Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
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
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.run.v2/StartInstanceRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for starting an Instance.\n\nProtobuf type `google.cloud.run.v2.StartInstanceRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/StartInstanceRequest}
   [:etag
    {:optional true,
     :doc
       "Optional. A system-generated fingerprint for this version of the resource.\nThis may be used to detect modification conflict during updates.\n\n`string etag = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:doc
       "Required. The name of the Instance to start.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :doc
       "Optional. Indicates that the request should be validated without actually\nstopping any resources.\n\n`bool validate_only = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]])

(global/include-registry! "gcp.run.v2.StartInstanceRequest"
                          {:gcp.run.v2/StartInstanceRequest schema})