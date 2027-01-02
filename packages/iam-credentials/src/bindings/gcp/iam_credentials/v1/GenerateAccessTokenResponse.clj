;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-credentials.v1.GenerateAccessTokenResponse
  {:doc "Protobuf type `google.iam.credentials.v1.GenerateAccessTokenResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.iam.credentials.v1.GenerateAccessTokenResponse"
   :gcp.dev/certification
     {:base-seed 1798842872891
      :manifest "21899321-1b05-5410-81cc-6cf12d289606"
      :passed-stages
        {:smoke 1798842872891 :standard 1798842872892 :stress 1798842872893}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:32.896213959Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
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
  (when arg
    (let [res (cond-> {}
                (some->> (.getAccessToken arg)
                         (not= ""))
                  (assoc :accessToken (.getAccessToken arg))
                (.hasExpireTime arg) (assoc :expireTime
                                       (protobuf/Timestamp-to-edn
                                         (.getExpireTime arg))))]
      (global/strict! :gcp.iam-credentials.v1/GenerateAccessTokenResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type `google.iam.credentials.v1.GenerateAccessTokenResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-credentials.v1/GenerateAccessTokenResponse}
   [:accessToken
    {:optional true,
     :doc "The OAuth 2.0 access token.\n\n`string access_token = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:expireTime
    {:optional true,
     :doc
       "Token expiration time.\nThe expiration time is always set.\n\n`.google.protobuf.Timestamp expire_time = 3;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.iam-credentials.v1.GenerateAccessTokenResponse"
                          {:gcp.iam-credentials.v1/GenerateAccessTokenResponse
                             schema})