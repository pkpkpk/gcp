;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.UserCredential
  {:doc
     "Represents a personal access token that authorized the Connection,\nand associated metadata.\n\nProtobuf type `google.devtools.cloudbuild.v2.UserCredential`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.UserCredential"
   :gcp.dev/certification
     {:base-seed 1798854182942
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854182942 :standard 1798854182943 :stress 1798854182944}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:02.946167435Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 UserCredential UserCredential$Builder]))

(declare from-edn to-edn)

(defn ^UserCredential from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/UserCredential arg :from-edn)
  (let [builder (UserCredential/newBuilder)]
    (when (some? (get arg :userTokenSecretVersion))
      (.setUserTokenSecretVersion builder (get arg :userTokenSecretVersion)))
    (when (some? (get arg :username))
      (.setUsername builder (get arg :username)))
    (.build builder)))

(defn to-edn
  [^UserCredential arg]
  (when arg
    (let [res (cond-> {:userTokenSecretVersion (.getUserTokenSecretVersion arg)}
                (some->> (.getUsername arg)
                         (not= ""))
                  (assoc :username (.getUsername arg)))]
      (global/strict! :gcp.cloudbuild.v2/UserCredential res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents a personal access token that authorized the Connection,\nand associated metadata.\n\nProtobuf type `google.devtools.cloudbuild.v2.UserCredential`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/UserCredential}
   [:userTokenSecretVersion
    {:doc
       "Required. A SecretManager resource containing the user token that\nauthorizes the Cloud Build connection. Format:\n`projects/*/secrets/*/versions/*`.\n\n`string user_token_secret_version = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:username
    {:optional true,
     :read-only true,
     :doc
       "Output only. The username associated to this token.\n\n`string username = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.UserCredential"
                          {:gcp.cloudbuild.v2/UserCredential schema})