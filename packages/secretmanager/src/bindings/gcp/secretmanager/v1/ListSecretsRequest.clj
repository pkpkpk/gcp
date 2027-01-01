;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.ListSecretsRequest
  {:doc
     "<pre>\nRequest message for\n[SecretManagerService.ListSecrets][google.cloud.secretmanager.v1.SecretManagerService.ListSecrets].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.ListSecretsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.ListSecretsRequest"
   :gcp.dev/certification
     {:base-seed 1798637266404
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637266404 :standard 1798637266405 :stress 1798637266406}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:46.408255643Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 ListSecretsRequest
            ListSecretsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListSecretsRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/ListSecretsRequest arg :from-edn)
  (let [builder (ListSecretsRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListSecretsRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (some->> (.getFilter arg)
                         (not= ""))
                  (assoc :filter (.getFilter arg))
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.secretmanager.v1/ListSecretsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[SecretManagerService.ListSecrets][google.cloud.secretmanager.v1.SecretManagerService.ListSecrets].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.ListSecretsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/ListSecretsRequest}
   [:filter
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Filter string, adhering to the rules in\n[List-operation\nfiltering](https://cloud.google.com/secret-manager/docs/filtering). List\nonly secrets matching the filter. If filter is empty, all secrets are\nlisted.\n</pre>\n\n<code>string filter = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The filter.",
     :setter-doc
       "<pre>\nOptional. Filter string, adhering to the rules in\n[List-operation\nfiltering](https://cloud.google.com/secret-manager/docs/filtering). List\nonly secrets matching the filter. If filter is empty, all secrets are\nlisted.\n</pre>\n\n<code>string filter = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The filter to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The maximum number of results to be returned in a single page. If\nset to 0, the server decides the number of results to return. If the\nnumber is greater than 25000, it is capped at 25000.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nOptional. The maximum number of results to be returned in a single page. If\nset to 0, the server decides the number of results to return. If the\nnumber is greater than 25000, it is capped at 25000.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Pagination token, returned earlier via\n[ListSecretsResponse.next_page_token][google.cloud.secretmanager.v1.ListSecretsResponse.next_page_token].\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nOptional. Pagination token, returned earlier via\n[ListSecretsResponse.next_page_token][google.cloud.secretmanager.v1.ListSecretsResponse.next_page_token].\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The resource name of the project associated with the\n[Secrets][google.cloud.secretmanager.v1.Secret], in the format `projects/&#42;`\nor `projects/&#42;&#47;locations/&#42;`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The resource name of the project associated with the\n[Secrets][google.cloud.secretmanager.v1.Secret], in the format `projects/&#42;`\nor `projects/&#42;&#47;locations/&#42;`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.ListSecretsRequest"
                          {:gcp.secretmanager.v1/ListSecretsRequest schema})