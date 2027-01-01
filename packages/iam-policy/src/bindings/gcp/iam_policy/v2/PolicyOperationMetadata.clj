;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.PolicyOperationMetadata
  {:doc
     "<pre>\nMetadata for long-running `Policy` operations.\n</pre>\n\nProtobuf type {@code google.iam.v2.PolicyOperationMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.PolicyOperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798637261157
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637261157 :standard 1798637261158 :stress 1798637261159}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:41.160563027Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.iam.v2 PolicyOperationMetadata
            PolicyOperationMetadata$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^PolicyOperationMetadata from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v2/PolicyOperationMetadata arg :from-edn)
  (let [builder (PolicyOperationMetadata/newBuilder)]
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (.build builder)))

(defn to-edn
  [^PolicyOperationMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg))))]
      (global/strict! :gcp.iam-policy.v2/PolicyOperationMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nMetadata for long-running `Policy` operations.\n</pre>\n\nProtobuf type {@code google.iam.v2.PolicyOperationMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v2/PolicyOperationMetadata}
   [:createTime
    {:optional true,
     :getter-doc
       "<pre>\nTimestamp when the `google.longrunning.Operation` was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 1;</code>\n\n@return The createTime.",
     :setter-doc
       "<pre>\nTimestamp when the `google.longrunning.Operation` was created.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 1;</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.iam-policy.v2.PolicyOperationMetadata"
                          {:gcp.iam-policy.v2/PolicyOperationMetadata schema})