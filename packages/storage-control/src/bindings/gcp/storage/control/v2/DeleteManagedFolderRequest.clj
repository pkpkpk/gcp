;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.DeleteManagedFolderRequest
  {:doc
     "<pre>\nDeleteManagedFolder RPC request message.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.DeleteManagedFolderRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.DeleteManagedFolderRequest"
   :gcp.dev/certification
     {:base-seed 1798410775442
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798410775442 :standard 1798410775443 :stress 1798410775444}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:32:59.190084897Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 DeleteManagedFolderRequest
            DeleteManagedFolderRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteManagedFolderRequest from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/DeleteManagedFolderRequest
                  arg
                  :from-edn)
  (let [builder (DeleteManagedFolderRequest/newBuilder)]
    (when (some? (get arg :allowNonEmpty))
      (.setAllowNonEmpty builder (get arg :allowNonEmpty)))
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
  [^DeleteManagedFolderRequest arg]
  {:post [(global/strict! :gcp.storage.control.v2/DeleteManagedFolderRequest
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:name (.getName arg)}
      (.getAllowNonEmpty arg) (assoc :allowNonEmpty (.getAllowNonEmpty arg))
      (.hasIfMetagenerationMatch arg) (assoc :ifMetagenerationMatch
                                        (.getIfMetagenerationMatch arg))
      (.hasIfMetagenerationNotMatch arg) (assoc :ifMetagenerationNotMatch
                                           (.getIfMetagenerationNotMatch arg))
      (some->> (.getRequestId arg)
               (not= ""))
        (assoc :requestId (.getRequestId arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDeleteManagedFolder RPC request message.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.DeleteManagedFolderRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/DeleteManagedFolderRequest}
   [:allowNonEmpty
    {:optional true,
     :getter-doc
       "<pre>\nAllows deletion of a managed folder even if it is not empty.\nA managed folder is empty if it manages no child managed folders or\nobjects. Caller must have permission for\nstorage.managedFolders.setIamPolicy.\n</pre>\n\n<code>bool allow_non_empty = 5;</code>\n\n@return The allowNonEmpty.",
     :setter-doc
       "<pre>\nAllows deletion of a managed folder even if it is not empty.\nA managed folder is empty if it manages no child managed folders or\nobjects. Caller must have permission for\nstorage.managedFolders.setIamPolicy.\n</pre>\n\n<code>bool allow_non_empty = 5;</code>\n\n@param value The allowNonEmpty to set.\n@return This builder for chaining."}
    :boolean]
   [:ifMetagenerationMatch
    {:optional true,
     :getter-doc
       "<pre>\nThe operation succeeds conditional on the managed folder's current\nmetageneration matching the value here specified.\n</pre>\n\n<code>optional int64 if_metageneration_match = 3;</code>\n\n@return The ifMetagenerationMatch.",
     :setter-doc
       "<pre>\nThe operation succeeds conditional on the managed folder's current\nmetageneration matching the value here specified.\n</pre>\n\n<code>optional int64 if_metageneration_match = 3;</code>\n\n@param value The ifMetagenerationMatch to set.\n@return This builder for chaining."}
    :i64]
   [:ifMetagenerationNotMatch
    {:optional true,
     :getter-doc
       "<pre>\nThe operation succeeds conditional on the managed folder's current\nmetageneration NOT matching the value here specified.\n</pre>\n\n<code>optional int64 if_metageneration_not_match = 4;</code>\n\n@return The ifMetagenerationNotMatch.",
     :setter-doc
       "<pre>\nThe operation succeeds conditional on the managed folder's current\nmetageneration NOT matching the value here specified.\n</pre>\n\n<code>optional int64 if_metageneration_not_match = 4;</code>\n\n@param value The ifMetagenerationNotMatch to set.\n@return This builder for chaining."}
    :i64]
   [:name
    {:getter-doc
       "<pre>\nRequired. Name of the managed folder.\nFormat:\n`projects/{project}/buckets/{bucket}/managedFolders/{managedFolder}`\n</pre>\n\n<code>\nstring name = 7 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. Name of the managed folder.\nFormat:\n`projects/{project}/buckets/{bucket}/managedFolders/{managedFolder}`\n</pre>\n\n<code>\nstring name = 7 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 6 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n</pre>\n\n<code>\nstring request_id = 6 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.DeleteManagedFolderRequest"
                          {:gcp.storage.control.v2/DeleteManagedFolderRequest
                             schema})