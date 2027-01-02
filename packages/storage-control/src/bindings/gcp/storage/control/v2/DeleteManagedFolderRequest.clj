;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.DeleteManagedFolderRequest
  {:doc
     "DeleteManagedFolder RPC request message.\n\nProtobuf type `google.storage.control.v2.DeleteManagedFolderRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.DeleteManagedFolderRequest"
   :gcp.dev/certification
     {:base-seed 1798842901591
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842901591 :standard 1798842901592 :stress 1798842901593}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:01.596053788Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long not= some->> some?
                   when])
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
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (.getAllowNonEmpty arg) (assoc :allowNonEmpty
                                          (.getAllowNonEmpty arg))
                (.hasIfMetagenerationMatch arg)
                  (assoc :ifMetagenerationMatch (.getIfMetagenerationMatch arg))
                (.hasIfMetagenerationNotMatch arg)
                  (assoc :ifMetagenerationNotMatch
                    (.getIfMetagenerationNotMatch arg))
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.storage.control.v2/DeleteManagedFolderRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "DeleteManagedFolder RPC request message.\n\nProtobuf type `google.storage.control.v2.DeleteManagedFolderRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/DeleteManagedFolderRequest}
   [:allowNonEmpty
    {:optional true,
     :doc
       "Allows deletion of a managed folder even if it is not empty.\nA managed folder is empty if it manages no child managed folders or\nobjects. Caller must have permission for\nstorage.managedFolders.setIamPolicy.\n\n`bool allow_non_empty = 5;`"}
    :boolean]
   [:ifMetagenerationMatch
    {:optional true,
     :doc
       "The operation succeeds conditional on the managed folder's current\nmetageneration matching the value here specified.\n\n`optional int64 if_metageneration_match = 3;`"}
    :i64]
   [:ifMetagenerationNotMatch
    {:optional true,
     :doc
       "The operation succeeds conditional on the managed folder's current\nmetageneration NOT matching the value here specified.\n\n`optional int64 if_metageneration_not_match = 4;`"}
    :i64]
   [:name
    {:doc
       "Required. Name of the managed folder.\nFormat:\n`projects/{project}/buckets/{bucket}/managedFolders/{managedFolder}`\n\n`string name = 7 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :doc
       "Optional. A unique identifier for this request. UUID is the recommended\nformat, but other formats are still accepted.\n\n`string request_id = 6 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.DeleteManagedFolderRequest"
                          {:gcp.storage.control.v2/DeleteManagedFolderRequest
                             schema})