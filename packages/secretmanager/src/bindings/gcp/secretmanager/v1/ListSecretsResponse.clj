;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.ListSecretsResponse
  {:doc
     "Response message for\n[SecretManagerService.ListSecrets][google.cloud.secretmanager.v1.SecretManagerService.ListSecrets].\n\nProtobuf type `google.cloud.secretmanager.v1.ListSecretsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.ListSecretsResponse"
   :gcp.dev/certification
     {:base-seed 1798842896167
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842896167 :standard 1798842896168 :stress 1798842896169}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:56.244504004Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv not= seq some->>
                   some? when])
  (:require [gcp.global :as global]
            [gcp.secretmanager.v1.Secret :as Secret])
  (:import [com.google.cloud.secretmanager.v1 ListSecretsResponse
            ListSecretsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListSecretsResponse from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/ListSecretsResponse arg :from-edn)
  (let [builder (ListSecretsResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :secrets))
      (.addAllSecrets builder (mapv Secret/from-edn (get arg :secrets))))
    (when (some? (get arg :totalSize))
      (.setTotalSize builder (int (get arg :totalSize))))
    (.build builder)))

(defn to-edn
  [^ListSecretsResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getSecretsList arg))
                  (assoc :secrets (mapv Secret/to-edn (.getSecretsList arg)))
                (.getTotalSize arg) (assoc :totalSize (.getTotalSize arg)))]
      (global/strict! :gcp.secretmanager.v1/ListSecretsResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message for\n[SecretManagerService.ListSecrets][google.cloud.secretmanager.v1.SecretManagerService.ListSecrets].\n\nProtobuf type `google.cloud.secretmanager.v1.ListSecretsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/ListSecretsResponse}
   [:nextPageToken
    {:optional true,
     :doc
       "A token to retrieve the next page of results. Pass this value in\n[ListSecretsRequest.page_token][google.cloud.secretmanager.v1.ListSecretsRequest.page_token]\nto retrieve the next page.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:secrets
    {:optional true,
     :doc
       "The list of [Secrets][google.cloud.secretmanager.v1.Secret] sorted in\nreverse by create_time (newest first).\n\n`repeated .google.cloud.secretmanager.v1.Secret secrets = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.secretmanager.v1/Secret]]
   [:totalSize
    {:optional true,
     :doc
       "The total number of [Secrets][google.cloud.secretmanager.v1.Secret] but 0\nwhen the\n[ListSecretsRequest.filter][google.cloud.secretmanager.v1.ListSecretsRequest.filter]\nfield is set.\n\n`int32 total_size = 3;`"}
    :i32]])

(global/include-registry! "gcp.secretmanager.v1.ListSecretsResponse"
                          {:gcp.secretmanager.v1/ListSecretsResponse schema})