;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.UpdateBitbucketServerConfigRequest
  {:doc
     "RPC request object accepted by the UpdateBitbucketServerConfig RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.UpdateBitbucketServerConfigRequest`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.UpdateBitbucketServerConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798854189731
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854189731 :standard 1798854189732 :stress 1798854189733}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:09.745975760Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.cloudbuild.v1.BitbucketServerConfig :as BitbucketServerConfig]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 UpdateBitbucketServerConfigRequest
            UpdateBitbucketServerConfigRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateBitbucketServerConfigRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/UpdateBitbucketServerConfigRequest
                  arg
                  :from-edn)
  (let [builder (UpdateBitbucketServerConfigRequest/newBuilder)]
    (when (some? (get arg :bitbucketServerConfig))
      (.setBitbucketServerConfig builder
                                 (BitbucketServerConfig/from-edn
                                   (get arg :bitbucketServerConfig))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateBitbucketServerConfigRequest arg]
  (when arg
    (let [res (cond-> {:bitbucketServerConfig (BitbucketServerConfig/to-edn
                                                (.getBitbucketServerConfig
                                                  arg))}
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg))))]
      (global/strict! :gcp.cloudbuild.v1/UpdateBitbucketServerConfigRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "RPC request object accepted by the UpdateBitbucketServerConfig RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.UpdateBitbucketServerConfigRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/UpdateBitbucketServerConfigRequest}
   [:bitbucketServerConfig
    {:doc
       "Required. The config to update. Name is used to identify the config to\nupdate.\n\n`.google.devtools.cloudbuild.v1.BitbucketServerConfig bitbucket_server_config = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v1/BitbucketServerConfig]
   [:updateMask
    {:optional true,
     :doc
       "Update mask for the resource. If this is set, the server will only update\nthe fields specified in the field mask. Otherwise, a full update of the\nmutable resource fields will be performed.\n\n`.google.protobuf.FieldMask update_mask = 2;`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.cloudbuild.v1.UpdateBitbucketServerConfigRequest"
                          {:gcp.cloudbuild.v1/UpdateBitbucketServerConfigRequest
                             schema})