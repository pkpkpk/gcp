;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.PolicyOperationMetadata
  {:doc
     "<pre>\nMetadata for long-running `Policy` operations.\n</pre>\n\nProtobuf type {@code google.iam.v2.PolicyOperationMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.PolicyOperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798145918066
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798145918066 :standard 1798145918067 :stress 1798145918068}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T20:58:39.194735985Z"}}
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