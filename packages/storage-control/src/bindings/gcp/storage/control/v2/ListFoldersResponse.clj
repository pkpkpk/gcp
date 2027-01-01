;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ListFoldersResponse
  {:doc
     "<pre>\nResponse message for ListFolders.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListFoldersResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.storage.control.v2.ListFoldersResponse"
   :gcp.dev/certification
     {:base-seed 1798637270703
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637270703 :standard 1798637270704 :stress 1798637270705}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:50.711165472Z"}}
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
      "<pre>\nResponse message for ListFolders.\n</pre>\n\nProtobuf type {@code google.storage.control.v2.ListFoldersResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.storage.control.v2/ListFoldersResponse}
   [:folders
    {:optional true,
     :getter-doc
       "<pre>\nThe list of child folders\n</pre>\n\n<code>repeated .google.storage.control.v2.Folder folders = 1;</code>",
     :setter-doc
       "<pre>\nThe list of child folders\n</pre>\n\n<code>repeated .google.storage.control.v2.Folder folders = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.storage.control.v2/Folder]]
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe continuation token, used to page through large result sets. Provide\nthis value in a subsequent request to return the next page of results.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nThe continuation token, used to page through large result sets. Provide\nthis value in a subsequent request to return the next page of results.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ListFoldersResponse"
                          {:gcp.storage.control.v2/ListFoldersResponse schema})