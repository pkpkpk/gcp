;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListFoldersResponse
  {:doc
     "Response message for ListFolders.\n\nProtobuf type `google.storage.control.v2.ListFoldersResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListFoldersResponse"
   :gcp.dev/certification
     {:base-seed 1798842902033
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842902033 :standard 1798842902034 :stress 1798842902035}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:02.041627394Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.storage.control.v2.Folder :as Folder])
  (:import [com.google.storage.control.v2 ListFoldersResponse
            ListFoldersResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListFoldersResponse from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/ListFoldersResponse arg :from-edn)
  (let [builder (ListFoldersResponse/newBuilder)]
    (when (seq (get arg :folders))
      (.addAllFolders builder (mapv Folder/from-edn (get arg :folders))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^ListFoldersResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getFoldersList arg))
                  (assoc :folders (mapv Folder/to-edn (.getFoldersList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict! :gcp.storage.control.v2/ListFoldersResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message for ListFolders.\n\nProtobuf type `google.storage.control.v2.ListFoldersResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListFoldersResponse}
   [:folders
    {:optional true,
     :doc
       "The list of child folders\n\n`repeated .google.storage.control.v2.Folder folders = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.storage.control.v2/Folder]]
   [:nextPageToken
    {:optional true,
     :doc
       "The continuation token, used to page through large result sets. Provide\nthis value in a subsequent request to return the next page of results.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ListFoldersResponse"
                          {:gcp.storage.control.v2/ListFoldersResponse schema})