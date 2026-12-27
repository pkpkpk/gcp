;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.ListSecretsResponse
  {:doc
     "<pre>\nResponse message for\n[SecretManagerService.ListSecrets][google.cloud.secretmanager.v1.SecretManagerService.ListSecrets].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.ListSecretsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.ListSecretsResponse"
   :gcp.dev/certification
     {:base-seed 1798408985101
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798408985101 :standard 1798408985102 :stress 1798408985103}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:03:08.008851958Z"}}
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
  {:post [(global/strict! :gcp.secretmanager.v1/ListSecretsResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getNextPageToken arg)
               (not= ""))
        (assoc :nextPageToken (.getNextPageToken arg))
      (seq (.getSecretsList arg)) (assoc :secrets
                                    (mapv Secret/to-edn (.getSecretsList arg)))
      (.getTotalSize arg) (assoc :totalSize (.getTotalSize arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for\n[SecretManagerService.ListSecrets][google.cloud.secretmanager.v1.SecretManagerService.ListSecrets].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.ListSecretsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/ListSecretsResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token to retrieve the next page of results. Pass this value in\n[ListSecretsRequest.page_token][google.cloud.secretmanager.v1.ListSecretsRequest.page_token]\nto retrieve the next page.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nA token to retrieve the next page of results. Pass this value in\n[ListSecretsRequest.page_token][google.cloud.secretmanager.v1.ListSecretsRequest.page_token]\nto retrieve the next page.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:secrets
    {:optional true,
     :getter-doc
       "<pre>\nThe list of [Secrets][google.cloud.secretmanager.v1.Secret] sorted in\nreverse by create_time (newest first).\n</pre>\n\n<code>repeated .google.cloud.secretmanager.v1.Secret secrets = 1;</code>",
     :setter-doc
       "<pre>\nThe list of [Secrets][google.cloud.secretmanager.v1.Secret] sorted in\nreverse by create_time (newest first).\n</pre>\n\n<code>repeated .google.cloud.secretmanager.v1.Secret secrets = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.secretmanager.v1/Secret]]
   [:totalSize
    {:optional true,
     :getter-doc
       "<pre>\nThe total number of [Secrets][google.cloud.secretmanager.v1.Secret] but 0\nwhen the\n[ListSecretsRequest.filter][google.cloud.secretmanager.v1.ListSecretsRequest.filter]\nfield is set.\n</pre>\n\n<code>int32 total_size = 3;</code>\n\n@return The totalSize.",
     :setter-doc
       "<pre>\nThe total number of [Secrets][google.cloud.secretmanager.v1.Secret] but 0\nwhen the\n[ListSecretsRequest.filter][google.cloud.secretmanager.v1.ListSecretsRequest.filter]\nfield is set.\n</pre>\n\n<code>int32 total_size = 3;</code>\n\n@param value The totalSize to set.\n@return This builder for chaining."}
    :i32]])

(global/include-registry! "gcp.secretmanager.v1.ListSecretsResponse"
                          {:gcp.secretmanager.v1/ListSecretsResponse schema})