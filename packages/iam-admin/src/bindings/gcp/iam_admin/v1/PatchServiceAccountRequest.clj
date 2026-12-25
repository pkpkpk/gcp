;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.PatchServiceAccountRequest
  {:doc
     "<pre>\nThe service account patch request.\n\nYou can patch only the `display_name` and `description` fields. You must use\nthe `update_mask` field to specify which of these fields you want to patch.\n\nOnly the fields specified in the request are guaranteed to be returned in\nthe response. Other fields may be empty in the response.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.PatchServiceAccountRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.PatchServiceAccountRequest"
   :gcp.dev/certification
     {:base-seed 1798147428690
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798147428690 :standard 1798147428691 :stress 1798147428692}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T21:23:50.216283552Z"}}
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
  {:post
     [(global/strict! :gcp.iam-admin.v1/PatchServiceAccountRequest % :to-edn)]}
  (when arg
    (cond-> {}
      (.hasServiceAccount arg)
        (assoc :serviceAccount (ServiceAccount/to-edn (.getServiceAccount arg)))
      (.hasUpdateMask arg)
        (assoc :updateMask (protobuf/FieldMask-to-edn (.getUpdateMask arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe service account patch request.\n\nYou can patch only the `display_name` and `description` fields. You must use\nthe `update_mask` field to specify which of these fields you want to patch.\n\nOnly the fields specified in the request are guaranteed to be returned in\nthe response. Other fields may be empty in the response.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.PatchServiceAccountRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/PatchServiceAccountRequest}
   [:serviceAccount
    {:optional true,
     :getter-doc
       "<code>.google.iam.admin.v1.ServiceAccount service_account = 1;</code>\n\n@return The serviceAccount.",
     :setter-doc
       "<code>.google.iam.admin.v1.ServiceAccount service_account = 1;</code>"}
    :gcp.iam-admin.v1/ServiceAccount]
   [:updateMask
    {:optional true,
     :getter-doc
       "<code>.google.protobuf.FieldMask update_mask = 2;</code>\n\n@return The updateMask.",
     :setter-doc "<code>.google.protobuf.FieldMask update_mask = 2;</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.iam-admin.v1.PatchServiceAccountRequest"
                          {:gcp.iam-admin.v1/PatchServiceAccountRequest schema})