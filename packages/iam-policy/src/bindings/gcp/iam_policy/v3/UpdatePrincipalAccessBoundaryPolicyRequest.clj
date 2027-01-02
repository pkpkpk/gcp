;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.UpdatePrincipalAccessBoundaryPolicyRequest
  {:doc
     "Request message for UpdatePrincipalAccessBoundaryPolicy method.\n\nProtobuf type `google.iam.v3.UpdatePrincipalAccessBoundaryPolicyRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.UpdatePrincipalAccessBoundaryPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798842875727
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842875727 :standard 1798842875728 :stress 1798842875729}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:35.749629123Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.iam-policy.v3.PrincipalAccessBoundaryPolicy :as
             PrincipalAccessBoundaryPolicy])
  (:import [com.google.iam.v3 UpdatePrincipalAccessBoundaryPolicyRequest
            UpdatePrincipalAccessBoundaryPolicyRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdatePrincipalAccessBoundaryPolicyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/UpdatePrincipalAccessBoundaryPolicyRequest
                  arg
                  :from-edn)
  (let [builder (UpdatePrincipalAccessBoundaryPolicyRequest/newBuilder)]
    (when (some? (get arg :principalAccessBoundaryPolicy))
      (.setPrincipalAccessBoundaryPolicy
        builder
        (PrincipalAccessBoundaryPolicy/from-edn
          (get arg :principalAccessBoundaryPolicy))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^UpdatePrincipalAccessBoundaryPolicyRequest arg]
  (when arg
    (let [res (cond-> {:principalAccessBoundaryPolicy
                         (PrincipalAccessBoundaryPolicy/to-edn
                           (.getPrincipalAccessBoundaryPolicy arg))}
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg)))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict!
        :gcp.iam-policy.v3/UpdatePrincipalAccessBoundaryPolicyRequest
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for UpdatePrincipalAccessBoundaryPolicy method.\n\nProtobuf type `google.iam.v3.UpdatePrincipalAccessBoundaryPolicyRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/UpdatePrincipalAccessBoundaryPolicyRequest}
   [:principalAccessBoundaryPolicy
    {:doc
       "Required. The principal access boundary policy to update.\n\nThe principal access boundary policy's `name` field is used to identify the\npolicy to update.\n\n`.google.iam.v3.PrincipalAccessBoundaryPolicy principal_access_boundary_policy = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy]
   [:updateMask
    {:optional true,
     :doc
       "Optional. The list of fields to update\n\n`.google.protobuf.FieldMask update_mask = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/FieldMask]
   [:validateOnly
    {:optional true,
     :doc
       "Optional. If set, validate the request and preview the update, but do not\nactually post it.\n\n`bool validate_only = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]])

(global/include-registry!
  "gcp.iam-policy.v3.UpdatePrincipalAccessBoundaryPolicyRequest"
  {:gcp.iam-policy.v3/UpdatePrincipalAccessBoundaryPolicyRequest schema})