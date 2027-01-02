;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.PrincipalAccessBoundaryPolicy
  {:doc
     "An IAM principal access boundary policy resource.\n\nProtobuf type `google.iam.v3.PrincipalAccessBoundaryPolicy`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.PrincipalAccessBoundaryPolicy"
   :gcp.dev/certification
     {:base-seed 1798842873301
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842873301 :standard 1798842873302 :stress 1798842873303}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:33.327700989Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.iam-policy.v3.PrincipalAccessBoundaryPolicyDetails :as
             PrincipalAccessBoundaryPolicyDetails])
  (:import [com.google.iam.v3 PrincipalAccessBoundaryPolicy
            PrincipalAccessBoundaryPolicy$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^PrincipalAccessBoundaryPolicy from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy
                  arg
                  :from-edn)
  (let [builder (PrincipalAccessBoundaryPolicy/newBuilder)]
    (when (seq (get arg :annotations))
      (.putAllAnnotations builder
                          (global/stringify-keys (get arg :annotations))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :details))
      (.setDetails builder
                   (PrincipalAccessBoundaryPolicyDetails/from-edn
                     (get arg :details))))
    (when (some? (get arg :displayName))
      (.setDisplayName builder (get arg :displayName)))
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :uid)) (.setUid builder (get arg :uid)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (.build builder)))

(defn to-edn
  [^PrincipalAccessBoundaryPolicy arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAnnotationsMap arg)) (assoc :annotations
                                                 (global/keywordize-keys
                                                   (.getAnnotationsMap arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (.hasDetails arg) (assoc :details
                                    (PrincipalAccessBoundaryPolicyDetails/to-edn
                                      (.getDetails arg)))
                (some->> (.getDisplayName arg)
                         (not= ""))
                  (assoc :displayName (.getDisplayName arg))
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getUid arg)
                         (not= ""))
                  (assoc :uid (.getUid arg))
                (.hasUpdateTime arg) (assoc :updateTime
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg))))]
      (global/strict! :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "An IAM principal access boundary policy resource.\n\nProtobuf type `google.iam.v3.PrincipalAccessBoundaryPolicy`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy}
   [:annotations
    {:optional true,
     :doc
       "Optional. User defined annotations. See\nhttps://google.aip.dev/148#annotations for more details such as format and\nsize limitations\n\n`map<string, string> annotations = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:createTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time when the principal access boundary policy was\ncreated.\n\n`.google.protobuf.Timestamp create_time = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:details
    {:optional true,
     :doc
       "Optional. The details for the principal access boundary policy.\n\n`.google.iam.v3.PrincipalAccessBoundaryPolicyDetails details = 8 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyDetails]
   [:displayName
    {:optional true,
     :doc
       "Optional. The description of the principal access boundary policy. Must be\nless than or equal to 63 characters.\n\n`string display_name = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:etag
    {:optional true,
     :doc
       "Optional. The etag for the principal access boundary.\nIf this is provided on update, it must match the server's etag.\n\n`string etag = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "Identifier. The resource name of the principal access boundary policy.\n\nThe following format is supported:\n`organizations/{organization_id}/locations/{location}/principalAccessBoundaryPolicies/{policy_id}`\n\n`string name = 1 [(.google.api.field_behavior) = IDENTIFIER];`"}
    [:string {:min 1, :gen/max 1}]]
   [:uid
    {:optional true,
     :read-only true,
     :doc
       "Output only. The globally unique ID of the principal access boundary\npolicy.\n\n`string uid = 2 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time when the principal access boundary policy was most\nrecently updated.\n\n`.google.protobuf.Timestamp update_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.iam-policy.v3.PrincipalAccessBoundaryPolicy"
                          {:gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy
                             schema})