;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.DeleteFolderRecursiveRequest
  {:doc
     "Request message for DeleteFolderRecursive.\n\nProtobuf type `google.storage.control.v2.DeleteFolderRecursiveRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.DeleteFolderRecursiveRequest"
   :gcp.dev/certification
     {:base-seed 1798842902636
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842902636 :standard 1798842902637 :stress 1798842902638}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:02.642572389Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 DeleteFolderRecursiveRequest
            DeleteFolderRecursiveRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteFolderRecursiveRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/DeleteFolderRecursiveRequest
                  arg
                  :from-edn)
  (let [builder (DeleteFolderRecursiveRequest/newBuilder)]
    (when (some? (get arg :ifMetagenerationMatch))
      (.setIfMetagenerationMatch builder
                                 (long (get arg :ifMetagenerationMatch))))
    (when (some? (get arg :ifMetagenerationNotMatch))
      (.setIfMetagenerationNotMatch builder
                                    (long (get arg :ifMetagenerationNotMatch))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^DeleteFolderRecursiveRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (.hasIfMetagenerationMatch arg)
                  (assoc :ifMetagenerationMatch (.getIfMetagenerationMatch arg))
                (.hasIfMetagenerationNotMatch arg)
                  (assoc :ifMetagenerationNotMatch
                    (.getIfMetagenerationNotMatch arg))
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/DeleteFolderRecursiveRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for DeleteFolderRecursive.\n\nProtobuf type `google.storage.control.v2.DeleteFolderRecursiveRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/DeleteFolderRecursiveRequest}
   [:ifMetagenerationMatch
    {:optional true,
     :doc
       "Optional. Makes the operation only succeed conditional on whether the root\nfolder's current metageneration matches the given value.\n\n`optional int64 if_metageneration_match = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i64]
   [:ifMetagenerationNotMatch
    {:optional true,
     :doc
       "Optional. Makes the operation only succeed conditional on whether the root\nfolder's current metageneration does not match the given value.\n\n`optional int64 if_metageneration_not_match = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i64]
   [:name
    {:doc
       "Required. Name of the folder being deleted, however all of its contents\nwill be deleted too. Format:\n`projects/{project}/buckets/{bucket}/folders/{folder}`\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :doc
       "Optional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n\n`string request_id = 4 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.DeleteFolderRecursiveRequest"
                          {:gcp.storage.control.v2/DeleteFolderRecursiveRequest
                             schema})