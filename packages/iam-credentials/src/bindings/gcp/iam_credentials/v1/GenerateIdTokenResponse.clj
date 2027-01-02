;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-credentials.v1.GenerateIdTokenResponse
  {:doc "Protobuf type `google.iam.credentials.v1.GenerateIdTokenResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.iam.credentials.v1.GenerateIdTokenResponse"
   :gcp.dev/certification
     {:base-seed 1798842872856
      :manifest "21899321-1b05-5410-81cc-6cf12d289606"
      :passed-stages
        {:smoke 1798842872856 :standard 1798842872857 :stress 1798842872858}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:32.859099824Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.iam.credentials.v1 GenerateIdTokenResponse
            GenerateIdTokenResponse$Builder]))

(declare from-edn to-edn)

(defn ^GenerateIdTokenResponse from-edn
  [arg]
  (global/strict! :gcp.iam-credentials.v1/GenerateIdTokenResponse arg :from-edn)
  (let [builder (GenerateIdTokenResponse/newBuilder)]
    (when (some? (get arg :token)) (.setToken builder (get arg :token)))
    (.build builder)))

(defn to-edn
  [^GenerateIdTokenResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getToken arg)
                         (not= ""))
                  (assoc :token (.getToken arg)))]
      (global/strict! :gcp.iam-credentials.v1/GenerateIdTokenResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.iam.credentials.v1.GenerateIdTokenResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-credentials.v1/GenerateIdTokenResponse}
   [:token
    {:optional true, :doc "The OpenId Connect ID token.\n\n`string token = 1;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-credentials.v1.GenerateIdTokenResponse"
                          {:gcp.iam-credentials.v1/GenerateIdTokenResponse
                             schema})