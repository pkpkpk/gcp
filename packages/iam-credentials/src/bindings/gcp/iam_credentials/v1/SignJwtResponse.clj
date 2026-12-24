;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-credentials.v1.SignJwtResponse
  {:doc "Protobuf type {@code google.iam.credentials.v1.SignJwtResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.iam.credentials.v1.SignJwtResponse"
   :gcp.dev/certification
     {:base-seed 1798113315166
      :manifest "21899321-1b05-5410-81cc-6cf12d289606"
      :passed-stages
        {:smoke 1798113315166 :standard 1798113315167 :stress 1798113315168}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T11:55:15.960462606Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.iam.credentials.v1 SignJwtResponse
            SignJwtResponse$Builder]))

(declare from-edn to-edn)

(defn ^SignJwtResponse from-edn
  [arg]
  (global/strict! :gcp.iam-credentials.v1/SignJwtResponse arg :from-edn)
  (let [builder (SignJwtResponse/newBuilder)]
    (when (some? (get arg :keyId)) (.setKeyId builder (get arg :keyId)))
    (when (some? (get arg :signedJwt))
      (.setSignedJwt builder (get arg :signedJwt)))
    (.build builder)))

(defn to-edn
  [^SignJwtResponse arg]
  {:post [(global/strict! :gcp.iam-credentials.v1/SignJwtResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getKeyId arg)
               (not= ""))
        (assoc :keyId (.getKeyId arg))
      (some->> (.getSignedJwt arg)
               (not= ""))
        (assoc :signedJwt (.getSignedJwt arg)))))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type {@code google.iam.credentials.v1.SignJwtResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-credentials.v1/SignJwtResponse}
   [:keyId
    {:optional true,
     :getter-doc
       "<pre>\nThe ID of the key used to sign the JWT.\n</pre>\n\n<code>string key_id = 1;</code>\n\n@return The keyId.",
     :setter-doc
       "<pre>\nThe ID of the key used to sign the JWT.\n</pre>\n\n<code>string key_id = 1;</code>\n\n@param value The keyId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:signedJwt
    {:optional true,
     :getter-doc
       "<pre>\nThe signed JWT.\n</pre>\n\n<code>string signed_jwt = 2;</code>\n\n@return The signedJwt.",
     :setter-doc
       "<pre>\nThe signed JWT.\n</pre>\n\n<code>string signed_jwt = 2;</code>\n\n@param value The signedJwt to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-credentials.v1.SignJwtResponse"
                          {:gcp.iam-credentials.v1/SignJwtResponse schema})