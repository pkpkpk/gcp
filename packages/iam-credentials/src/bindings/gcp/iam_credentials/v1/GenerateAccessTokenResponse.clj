;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-credentials.v1.GenerateAccessTokenResponse
  {:doc
     "Protobuf type {@code google.iam.credentials.v1.GenerateAccessTokenResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.iam.credentials.v1.GenerateAccessTokenResponse"
   :gcp.dev/certification
     {:base-seed 1798113310280
      :manifest "21899321-1b05-5410-81cc-6cf12d289606"
      :passed-stages
        {:smoke 1798113310280 :standard 1798113310281 :stress 1798113310282}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T11:55:11.090207226Z"}}
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.iam.credentials.v1 GenerateAccessTokenResponse
            GenerateAccessTokenResponse$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^GenerateAccessTokenResponse from-edn
  [arg]
  (global/strict! :gcp.iam-credentials.v1/GenerateAccessTokenResponse
                  arg
                  :from-edn)
  (let [builder (GenerateAccessTokenResponse/newBuilder)]
    (when (some? (get arg :accessToken))
      (.setAccessToken builder (get arg :accessToken)))
    (when (some? (get arg :expireTime))
      (.setExpireTime builder
                      (protobuf/Timestamp-from-edn (get arg :expireTime))))
    (.build builder)))

(defn to-edn
  [^GenerateAccessTokenResponse arg]
  {:post [(global/strict! :gcp.iam-credentials.v1/GenerateAccessTokenResponse
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getAccessToken arg)
               (not= ""))
        (assoc :accessToken (.getAccessToken arg))
      (.hasExpireTime arg)
        (assoc :expireTime (protobuf/Timestamp-to-edn (.getExpireTime arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type {@code google.iam.credentials.v1.GenerateAccessTokenResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-credentials.v1/GenerateAccessTokenResponse}
   [:accessToken
    {:optional true,
     :getter-doc
       "<pre>\nThe OAuth 2.0 access token.\n</pre>\n\n<code>string access_token = 1;</code>\n\n@return The accessToken.",
     :setter-doc
       "<pre>\nThe OAuth 2.0 access token.\n</pre>\n\n<code>string access_token = 1;</code>\n\n@param value The accessToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:expireTime
    {:optional true,
     :getter-doc
       "<pre>\nToken expiration time.\nThe expiration time is always set.\n</pre>\n\n<code>.google.protobuf.Timestamp expire_time = 3;</code>\n\n@return The expireTime.",
     :setter-doc
       "<pre>\nToken expiration time.\nThe expiration time is always set.\n</pre>\n\n<code>.google.protobuf.Timestamp expire_time = 3;</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.iam-credentials.v1.GenerateAccessTokenResponse"
                          {:gcp.iam-credentials.v1/GenerateAccessTokenResponse
                             schema})