;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-credentials.v1.GenerateIdTokenResponse
  {:doc "Protobuf type {@code google.iam.credentials.v1.GenerateIdTokenResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.iam.credentials.v1.GenerateIdTokenResponse"
   :gcp.dev/certification
     {:base-seed 1798637258854
      :manifest "21899321-1b05-5410-81cc-6cf12d289606"
      :passed-stages
        {:smoke 1798637258854 :standard 1798637258855 :stress 1798637258856}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:38.857133633Z"}}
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
    :doc
      "Protobuf type {@code google.iam.credentials.v1.GenerateIdTokenResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-credentials.v1/GenerateIdTokenResponse}
   [:token
    {:optional true,
     :getter-doc
       "<pre>\nThe OpenId Connect ID token.\n</pre>\n\n<code>string token = 1;</code>\n\n@return The token.",
     :setter-doc
       "<pre>\nThe OpenId Connect ID token.\n</pre>\n\n<code>string token = 1;</code>\n\n@param value The token to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-credentials.v1.GenerateIdTokenResponse"
                          {:gcp.iam-credentials.v1/GenerateIdTokenResponse
                             schema})