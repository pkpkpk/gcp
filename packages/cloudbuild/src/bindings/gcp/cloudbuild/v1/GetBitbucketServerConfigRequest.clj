;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.GetBitbucketServerConfigRequest
  {:doc
     "RPC request object accepted by the GetBitbucketServerConfig RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.GetBitbucketServerConfigRequest`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.GetBitbucketServerConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798854186614
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854186614 :standard 1798854186615 :stress 1798854186616}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:06.618141580Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 GetBitbucketServerConfigRequest
            GetBitbucketServerConfigRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetBitbucketServerConfigRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/GetBitbucketServerConfigRequest
                  arg
                  :from-edn)
  (let [builder (GetBitbucketServerConfigRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetBitbucketServerConfigRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.cloudbuild.v1/GetBitbucketServerConfigRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "RPC request object accepted by the GetBitbucketServerConfig RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.GetBitbucketServerConfigRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/GetBitbucketServerConfigRequest}
   [:name
    {:doc
       "Required. The config resource name.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.GetBitbucketServerConfigRequest"
                          {:gcp.cloudbuild.v1/GetBitbucketServerConfigRequest
                             schema})