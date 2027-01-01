;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.ListSecretVersionsResponse
  {:doc
     "<pre>\nResponse message for\n[SecretManagerService.ListSecretVersions][google.cloud.secretmanager.v1.SecretManagerService.ListSecretVersions].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.ListSecretVersionsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.ListSecretVersionsResponse"
   :gcp.dev/certification
     {:base-seed 1798637266904
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637266904 :standard 1798637266905 :stress 1798637266906}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:46.936363370Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv not= seq some->>
                   some? when])
  (:require [gcp.global :as global]
            [gcp.secretmanager.v1.SecretVersion :as SecretVersion])
  (:import [com.google.cloud.secretmanager.v1 ListSecretVersionsResponse
            ListSecretVersionsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListSecretVersionsResponse from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/ListSecretVersionsResponse
                  arg
                  :from-edn)
  (let [builder (ListSecretVersionsResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (some? (get arg :totalSize))
      (.setTotalSize builder (int (get arg :totalSize))))
    (when (seq (get arg :versions))
      (.addAllVersions builder
                       (mapv SecretVersion/from-edn (get arg :versions))))
    (.build builder)))

(defn to-edn
  [^ListSecretVersionsResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (.getTotalSize arg) (assoc :totalSize (.getTotalSize arg))
                (seq (.getVersionsList arg)) (assoc :versions
                                               (mapv SecretVersion/to-edn
                                                 (.getVersionsList arg))))]
      (global/strict! :gcp.secretmanager.v1/ListSecretVersionsResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for\n[SecretManagerService.ListSecretVersions][google.cloud.secretmanager.v1.SecretManagerService.ListSecretVersions].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.ListSecretVersionsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/ListSecretVersionsResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token to retrieve the next page of results. Pass this value in\n[ListSecretVersionsRequest.page_token][google.cloud.secretmanager.v1.ListSecretVersionsRequest.page_token]\nto retrieve the next page.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nA token to retrieve the next page of results. Pass this value in\n[ListSecretVersionsRequest.page_token][google.cloud.secretmanager.v1.ListSecretVersionsRequest.page_token]\nto retrieve the next page.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:totalSize
    {:optional true,
     :getter-doc
       "<pre>\nThe total number of\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion] but 0 when\nthe\n[ListSecretsRequest.filter][google.cloud.secretmanager.v1.ListSecretsRequest.filter]\nfield is set.\n</pre>\n\n<code>int32 total_size = 3;</code>\n\n@return The totalSize.",
     :setter-doc
       "<pre>\nThe total number of\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion] but 0 when\nthe\n[ListSecretsRequest.filter][google.cloud.secretmanager.v1.ListSecretsRequest.filter]\nfield is set.\n</pre>\n\n<code>int32 total_size = 3;</code>\n\n@param value The totalSize to set.\n@return This builder for chaining."}
    :i32]
   [:versions
    {:optional true,
     :getter-doc
       "<pre>\nThe list of [SecretVersions][google.cloud.secretmanager.v1.SecretVersion]\nsorted in reverse by create_time (newest first).\n</pre>\n\n<code>repeated .google.cloud.secretmanager.v1.SecretVersion versions = 1;</code>",
     :setter-doc
       "<pre>\nThe list of [SecretVersions][google.cloud.secretmanager.v1.SecretVersion]\nsorted in reverse by create_time (newest first).\n</pre>\n\n<code>repeated .google.cloud.secretmanager.v1.SecretVersion versions = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.secretmanager.v1/SecretVersion]]])

(global/include-registry! "gcp.secretmanager.v1.ListSecretVersionsResponse"
                          {:gcp.secretmanager.v1/ListSecretVersionsResponse
                             schema})