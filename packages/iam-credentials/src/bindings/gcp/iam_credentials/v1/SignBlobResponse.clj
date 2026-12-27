;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-credentials.v1.SignBlobResponse
  {:doc "Protobuf type {@code google.iam.credentials.v1.SignBlobResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.iam.credentials.v1.SignBlobResponse"
   :gcp.dev/certification
     {:base-seed 1798407259976
      :manifest "21899321-1b05-5410-81cc-6cf12d289606"
      :passed-stages
        {:smoke 1798407259976 :standard 1798407259977 :stress 1798407259978}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:34:22.436309858Z"}}
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.iam.credentials.v1 SignBlobResponse
            SignBlobResponse$Builder]
           [com.google.protobuf ByteString]))

(declare from-edn to-edn)

(defn ^SignBlobResponse from-edn
  [arg]
  (global/strict! :gcp.iam-credentials.v1/SignBlobResponse arg :from-edn)
  (let [builder (SignBlobResponse/newBuilder)]
    (when (some? (get arg :keyId)) (.setKeyId builder (get arg :keyId)))
    (when (some? (get arg :signedBlob))
      (.setSignedBlob builder
                      (protobuf/ByteString-from-edn (get arg :signedBlob))))
    (.build builder)))

(defn to-edn
  [^SignBlobResponse arg]
  {:post [(global/strict! :gcp.iam-credentials.v1/SignBlobResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getKeyId arg)
               (not= ""))
        (assoc :keyId (.getKeyId arg))
      (.getSignedBlob arg)
        (assoc :signedBlob (protobuf/ByteString-to-edn (.getSignedBlob arg))))))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type {@code google.iam.credentials.v1.SignBlobResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-credentials.v1/SignBlobResponse}
   [:keyId
    {:optional true,
     :getter-doc
       "<pre>\nThe ID of the key used to sign the blob.\n</pre>\n\n<code>string key_id = 1;</code>\n\n@return The keyId.",
     :setter-doc
       "<pre>\nThe ID of the key used to sign the blob.\n</pre>\n\n<code>string key_id = 1;</code>\n\n@param value The keyId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:signedBlob
    {:optional true,
     :getter-doc
       "<pre>\nThe signed blob.\n</pre>\n\n<code>bytes signed_blob = 4;</code>\n\n@return The signedBlob.",
     :setter-doc
       "<pre>\nThe signed blob.\n</pre>\n\n<code>bytes signed_blob = 4;</code>\n\n@param value The signedBlob to set.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ByteString]])

(global/include-registry! "gcp.iam-credentials.v1.SignBlobResponse"
                          {:gcp.iam-credentials.v1/SignBlobResponse schema})