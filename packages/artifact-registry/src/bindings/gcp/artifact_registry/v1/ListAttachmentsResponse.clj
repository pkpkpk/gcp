;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListAttachmentsResponse
  {:doc
     "The response from listing attachments.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListAttachmentsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListAttachmentsResponse"
   :gcp.dev/certification
     {:base-seed 1798842803211
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842803211 :standard 1798842803212 :stress 1798842803213}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:23.233146400Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.artifact-registry.v1.Attachment :as Attachment]
            [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ListAttachmentsResponse
            ListAttachmentsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListAttachmentsResponse from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ListAttachmentsResponse
                  arg
                  :from-edn)
  (let [builder (ListAttachmentsResponse/newBuilder)]
    (when (seq (get arg :attachments))
      (.addAllAttachments builder
                          (mapv Attachment/from-edn (get arg :attachments))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^ListAttachmentsResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAttachmentsList arg)) (assoc :attachments
                                                  (mapv Attachment/to-edn
                                                    (.getAttachmentsList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict! :gcp.artifact-registry.v1/ListAttachmentsResponse
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The response from listing attachments.\n\nProtobuf type `google.devtools.artifactregistry.v1.ListAttachmentsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListAttachmentsResponse}
   [:attachments
    {:optional true,
     :doc
       "The attachments returned.\n\n`repeated .google.devtools.artifactregistry.v1.Attachment attachments = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Attachment]]
   [:nextPageToken
    {:optional true,
     :doc
       "The token to retrieve the next page of attachments, or empty if there are\nno more attachments to return.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListAttachmentsResponse"
                          {:gcp.artifact-registry.v1/ListAttachmentsResponse
                             schema})