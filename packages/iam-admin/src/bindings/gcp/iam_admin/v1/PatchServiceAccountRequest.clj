;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.PatchServiceAccountRequest
  {:doc
     "The service account patch request.\n\nYou can patch only the `display_name` and `description` fields. You must use\nthe `update_mask` field to specify which of these fields you want to patch.\n\nOnly the fields specified in the request are guaranteed to be returned in\nthe response. Other fields may be empty in the response.\n\nProtobuf type `google.iam.admin.v1.PatchServiceAccountRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.PatchServiceAccountRequest"
   :gcp.dev/certification
     {:base-seed 1798842872565
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842872565 :standard 1798842872566 :stress 1798842872567}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:32.572091420Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.iam-admin.v1.ServiceAccount :as ServiceAccount])
  (:import [com.google.iam.admin.v1 PatchServiceAccountRequest
            PatchServiceAccountRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^PatchServiceAccountRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/PatchServiceAccountRequest arg :from-edn)
  (let [builder (PatchServiceAccountRequest/newBuilder)]
    (when (some? (get arg :serviceAccount))
      (.setServiceAccount builder
                          (ServiceAccount/from-edn (get arg :serviceAccount))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^PatchServiceAccountRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasServiceAccount arg) (assoc :serviceAccount
                                           (ServiceAccount/to-edn
                                             (.getServiceAccount arg)))
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg))))]
      (global/strict! :gcp.iam-admin.v1/PatchServiceAccountRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The service account patch request.\n\nYou can patch only the `display_name` and `description` fields. You must use\nthe `update_mask` field to specify which of these fields you want to patch.\n\nOnly the fields specified in the request are guaranteed to be returned in\nthe response. Other fields may be empty in the response.\n\nProtobuf type `google.iam.admin.v1.PatchServiceAccountRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/PatchServiceAccountRequest}
   [:serviceAccount
    {:optional true,
     :doc "`.google.iam.admin.v1.ServiceAccount service_account = 1;`"}
    :gcp.iam-admin.v1/ServiceAccount]
   [:updateMask
    {:optional true, :doc "`.google.protobuf.FieldMask update_mask = 2;`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.iam-admin.v1.PatchServiceAccountRequest"
                          {:gcp.iam-admin.v1/PatchServiceAccountRequest schema})