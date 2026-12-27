;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.ListServiceAccountKeysResponse
  {:doc
     "<pre>\nThe service account keys list response.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.ListServiceAccountKeysResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.ListServiceAccountKeysResponse"
   :gcp.dev/certification
     {:base-seed 1798407179534
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798407179534 :standard 1798407179535 :stress 1798407179536}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:33:02.021793883Z"}}
  (:require [gcp.global :as global]
            [gcp.iam-admin.v1.ServiceAccountKey :as ServiceAccountKey])
  (:import [com.google.iam.admin.v1 ListServiceAccountKeysResponse
            ListServiceAccountKeysResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListServiceAccountKeysResponse from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/ListServiceAccountKeysResponse
                  arg
                  :from-edn)
  (let [builder (ListServiceAccountKeysResponse/newBuilder)]
    (when (seq (get arg :keys))
      (.addAllKeys builder (mapv ServiceAccountKey/from-edn (get arg :keys))))
    (.build builder)))

(defn to-edn
  [^ListServiceAccountKeysResponse arg]
  {:post [(global/strict! :gcp.iam-admin.v1/ListServiceAccountKeysResponse
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getKeysList arg))
        (assoc :keys (mapv ServiceAccountKey/to-edn (.getKeysList arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe service account keys list response.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.ListServiceAccountKeysResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/ListServiceAccountKeysResponse}
   [:keys
    {:optional true,
     :getter-doc
       "<pre>\nThe public keys for the service account.\n</pre>\n\n<code>repeated .google.iam.admin.v1.ServiceAccountKey keys = 1;</code>",
     :setter-doc
       "<pre>\nThe public keys for the service account.\n</pre>\n\n<code>repeated .google.iam.admin.v1.ServiceAccountKey keys = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-admin.v1/ServiceAccountKey]]])

(global/include-registry! "gcp.iam-admin.v1.ListServiceAccountKeysResponse"
                          {:gcp.iam-admin.v1/ListServiceAccountKeysResponse
                             schema})