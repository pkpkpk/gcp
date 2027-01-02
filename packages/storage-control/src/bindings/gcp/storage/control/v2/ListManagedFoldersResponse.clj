;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListManagedFoldersResponse
  {:doc
     "Response message for ListManagedFolders.\n\nProtobuf type `google.storage.control.v2.ListManagedFoldersResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListManagedFoldersResponse"
   :gcp.dev/certification
     {:base-seed 1798842901796
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842901796 :standard 1798842901797 :stress 1798842901798}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:01.806749981Z"}}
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
      "Response message for ListManagedFolders.\n\nProtobuf type `google.storage.control.v2.ListManagedFoldersResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListManagedFoldersResponse}
   [:managedFolders
    {:optional true,
     :doc
       "The list of matching managed folders\n\n`repeated .google.storage.control.v2.ManagedFolder managed_folders = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.storage.control.v2/ManagedFolder]]
   [:nextPageToken
    {:optional true,
     :doc
       "The continuation token, used to page through large result sets. Provide\nthis value in a subsequent request to return the next page of results.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ListManagedFoldersResponse"
                          {:gcp.storage.control.v2/ListManagedFoldersResponse
                             schema})