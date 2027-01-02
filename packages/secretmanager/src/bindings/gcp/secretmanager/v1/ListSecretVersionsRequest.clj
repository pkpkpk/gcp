;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.ListSecretVersionsRequest
  {:doc
     "Request message for\n[SecretManagerService.ListSecretVersions][google.cloud.secretmanager.v1.SecretManagerService.ListSecretVersions].\n\nProtobuf type `google.cloud.secretmanager.v1.ListSecretVersionsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.ListSecretVersionsRequest"
   :gcp.dev/certification
     {:base-seed 1798842895314
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842895314 :standard 1798842895315 :stress 1798842895316}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:55.319195578Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 ListSecretVersionsRequest
            ListSecretVersionsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListSecretVersionsRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/ListSecretVersionsRequest arg :from-edn)
  (let [builder (ListSecretVersionsRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListSecretVersionsRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (some->> (.getFilter arg)
                         (not= ""))
                  (assoc :filter (.getFilter arg))
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.secretmanager.v1/ListSecretVersionsRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[SecretManagerService.ListSecretVersions][google.cloud.secretmanager.v1.SecretManagerService.ListSecretVersions].\n\nProtobuf type `google.cloud.secretmanager.v1.ListSecretVersionsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/ListSecretVersionsRequest}
   [:filter
    {:optional true,
     :doc
       "Optional. Filter string, adhering to the rules in\n[List-operation\nfiltering](https://cloud.google.com/secret-manager/docs/filtering). List\nonly secret versions matching the filter. If filter is empty, all secret\nversions are listed.\n\n`string filter = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc
       "Optional. The maximum number of results to be returned in a single page. If\nset to 0, the server decides the number of results to return. If the\nnumber is greater than 25000, it is capped at 25000.\n\n`int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "Optional. Pagination token, returned earlier via\nListSecretVersionsResponse.next_page_token][].\n\n`string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret] associated with the\n[SecretVersions][google.cloud.secretmanager.v1.SecretVersion] to list, in\nthe format `projects/*/secrets/*` or `projects/*/locations/*/secrets/*`.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.ListSecretVersionsRequest"
                          {:gcp.secretmanager.v1/ListSecretVersionsRequest
                             schema})