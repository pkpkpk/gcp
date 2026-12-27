;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.PolicyOperationMetadata
  {:doc
     "<pre>\nMetadata for long-running `Policy` operations.\n</pre>\n\nProtobuf type {@code google.iam.v2.PolicyOperationMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.PolicyOperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798407324256
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798407324256 :standard 1798407324257 :stress 1798407324258}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:35:26.664120774Z"}}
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
  {:post
     [(global/strict! :gcp.iam-policy.v2/PolicyOperationMetadata % :to-edn)]}
  (when arg
    (cond-> {}
      (.hasCreateTime arg)
        (assoc :createTime (protobuf/Timestamp-to-edn (.getCreateTime arg))))))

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