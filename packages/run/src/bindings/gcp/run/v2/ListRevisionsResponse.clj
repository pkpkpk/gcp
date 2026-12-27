;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ListRevisionsResponse
  {:doc
     "<pre>\nResponse message containing a list of Revisions.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ListRevisionsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ListRevisionsResponse"
   :gcp.dev/certification
     {:base-seed 1798408601689
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408601689 :standard 1798408601690 :stress 1798408601691}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:56:44.693307589Z"}}
  (:require [gcp.global :as global]
            [gcp.run.v2.Revision :as Revision])
  (:import [com.google.cloud.run.v2 ListRevisionsResponse
            ListRevisionsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListRevisionsResponse from-edn
  [arg]
  (global/strict! :gcp.run.v2/ListRevisionsResponse arg :from-edn)
  (let [builder (ListRevisionsResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :revisions))
      (.addAllRevisions builder (mapv Revision/from-edn (get arg :revisions))))
    (.build builder)))

(defn to-edn
  [^ListRevisionsResponse arg]
  {:post [(global/strict! :gcp.run.v2/ListRevisionsResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getNextPageToken arg)
               (not= ""))
        (assoc :nextPageToken (.getNextPageToken arg))
      (seq (.getRevisionsList arg))
        (assoc :revisions (mapv Revision/to-edn (.getRevisionsList arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message containing a list of Revisions.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ListRevisionsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ListRevisionsResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token indicating there are more items than page_size. Use it in the next\nListRevisions request to continue.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nA token indicating there are more items than page_size. Use it in the next\nListRevisions request to continue.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:revisions
    {:optional true,
     :getter-doc
       "<pre>\nThe resulting list of Revisions.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Revision revisions = 1;</code>",
     :setter-doc
       "<pre>\nThe resulting list of Revisions.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Revision revisions = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Revision]]])

(global/include-registry! "gcp.run.v2.ListRevisionsResponse"
                          {:gcp.run.v2/ListRevisionsResponse schema})