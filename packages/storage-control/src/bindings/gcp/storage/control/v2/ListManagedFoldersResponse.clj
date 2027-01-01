;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListManagedFoldersResponse
  {:doc
     "<pre>\nResponse message for ListManagedFolders.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListManagedFoldersResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListManagedFoldersResponse"
   :gcp.dev/certification
     {:base-seed 1798637270521
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637270521 :standard 1798637270522 :stress 1798637270523}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:50.531577374Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.ManagedFolder :as ManagedFolder])
  (:import [com.google.storage.control.v2 ListManagedFoldersResponse
            ListManagedFoldersResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListManagedFoldersResponse from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/ListManagedFoldersResponse
                  arg
                  :from-edn)
  (let [builder (ListManagedFoldersResponse/newBuilder)]
    (when (seq (get arg :managedFolders))
      (.addAllManagedFolders builder
                             (mapv ManagedFolder/from-edn
                               (get arg :managedFolders))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^ListManagedFoldersResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getManagedFoldersList arg))
                  (assoc :managedFolders
                    (mapv ManagedFolder/to-edn (.getManagedFoldersList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict! :gcp.storage.control.v2/ListManagedFoldersResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for ListManagedFolders.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListManagedFoldersResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListManagedFoldersResponse}
   [:managedFolders
    {:optional true,
     :getter-doc
       "<pre>\nThe list of matching managed folders\n</pre>\n\n<code>repeated .google.storage.control.v2.ManagedFolder managed_folders = 1;</code>",
     :setter-doc
       "<pre>\nThe list of matching managed folders\n</pre>\n\n<code>repeated .google.storage.control.v2.ManagedFolder managed_folders = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.storage.control.v2/ManagedFolder]]
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe continuation token, used to page through large result sets. Provide\nthis value in a subsequent request to return the next page of results.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nThe continuation token, used to page through large result sets. Provide\nthis value in a subsequent request to return the next page of results.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ListManagedFoldersResponse"
                          {:gcp.storage.control.v2/ListManagedFoldersResponse
                             schema})