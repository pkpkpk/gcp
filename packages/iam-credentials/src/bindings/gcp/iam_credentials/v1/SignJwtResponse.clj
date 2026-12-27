;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-credentials.v1.SignJwtResponse
  {:doc "Protobuf type {@code google.iam.credentials.v1.SignJwtResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.iam.credentials.v1.SignJwtResponse"
   :gcp.dev/certification
     {:base-seed 1798407270172
      :manifest "21899321-1b05-5410-81cc-6cf12d289606"
      :passed-stages
        {:smoke 1798407270172 :standard 1798407270173 :stress 1798407270174}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:34:32.564002741Z"}}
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