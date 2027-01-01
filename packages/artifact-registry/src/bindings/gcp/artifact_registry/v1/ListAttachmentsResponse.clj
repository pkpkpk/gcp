;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ListAttachmentsResponse
  {:doc
     "<pre>\nThe response from listing attachments.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListAttachmentsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ListAttachmentsResponse"
   :gcp.dev/certification
     {:base-seed 1798637253814
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798637253814 :standard 1798637253815 :stress 1798637253816}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:33.835461203Z"}}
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
      "<pre>\nThe response from listing attachments.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ListAttachmentsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ListAttachmentsResponse}
   [:attachments
    {:optional true,
     :getter-doc
       "<pre>\nThe attachments returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.Attachment attachments = 1;</code>",
     :setter-doc
       "<pre>\nThe attachments returned.\n</pre>\n\n<code>repeated .google.devtools.artifactregistry.v1.Attachment attachments = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.artifact-registry.v1/Attachment]]
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nThe token to retrieve the next page of attachments, or empty if there are\nno more attachments to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nThe token to retrieve the next page of attachments, or empty if there are\nno more attachments to return.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.artifact-registry.v1.ListAttachmentsResponse"
                          {:gcp.artifact-registry.v1/ListAttachmentsResponse
                             schema})