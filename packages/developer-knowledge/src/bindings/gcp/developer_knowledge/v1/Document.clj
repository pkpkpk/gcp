;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.Document
  {:doc
     "<pre>\nA Document represents a page of documentation in the Developer Knowledge\ncorpus, like the page at\nhttps://docs.cloud.google.com/storage/docs/creating-buckets.\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.Document}"
   :file-git-sha "75cb0a83529ce06f472f7e12eef70865422069a8"
   :fqcn "com.google.developers.knowledge.v1.Document"
   :gcp.dev/certification
     {:base-seed 1797169749436
      :manifest "3e3b1b62-a116-5a3d-a366-d47cf5a317c4"
      :passed-stages
        {:smoke 1797169749436 :standard 1797169749437 :stress 1797169749438}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T13:49:10.302085258Z"}}
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.developers.knowledge.v1 Document Document$Builder
            DocumentView]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^Document from-edn
  [arg]
  (global/strict! :gcp.developer-knowledge.v1/Document arg :from-edn)
  (let [builder (Document/newBuilder)]
    (when (some? (get arg :content)) (.setContent builder (get arg :content)))
    (when (some? (get arg :contentLengthBytes))
      (.setContentLengthBytes builder (int (get arg :contentLengthBytes))))
    (when (some? (get arg :dataSource))
      (.setDataSource builder (get arg :dataSource)))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :title)) (.setTitle builder (get arg :title)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder
                      (protobuf/Timestamp-from-edn (get arg :updateTime))))
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (when (some? (get arg :view))
      (.setView builder (DocumentView/valueOf (get arg :view))))
    (.build builder)))

(defn to-edn
  [^Document arg]
  {:post [(global/strict! :gcp.developer-knowledge.v1/Document % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getContent arg)
               (not= ""))
        (assoc :content (.getContent arg))
      (.getContentLengthBytes arg) (assoc :contentLengthBytes
                                     (.getContentLengthBytes arg))
      (some->> (.getDataSource arg)
               (not= ""))
        (assoc :dataSource (.getDataSource arg))
      (some->> (.getDescription arg)
               (not= ""))
        (assoc :description (.getDescription arg))
      (some->> (.getName arg)
               (not= ""))
        (assoc :name (.getName arg))
      (some->> (.getTitle arg)
               (not= ""))
        (assoc :title (.getTitle arg))
      (.hasUpdateTime arg) (assoc :updateTime
                             (protobuf/Timestamp-to-edn (.getUpdateTime arg)))
      (some->> (.getUri arg)
               (not= ""))
        (assoc :uri (.getUri arg))
      (.getView arg) (assoc :view (.name (.getView arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA Document represents a page of documentation in the Developer Knowledge\ncorpus, like the page at\nhttps://docs.cloud.google.com/storage/docs/creating-buckets.\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.Document}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.developer-knowledge.v1/Document}
   [:content
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Contains the full content of the document in Markdown format.\n</pre>\n\n<code>string content = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The content."}
    [:string {:min 1, :gen/max 1}]]
   [:contentLengthBytes
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The length of the `content` field in bytes.\n</pre>\n\n<code>int32 content_length_bytes = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The contentLengthBytes."}
    :i32]
   [:dataSource
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Specifies the data source of the document.\nExample data source: `firebase.google.com`\n</pre>\n\n<code>string data_source = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The dataSource."}
    [:string {:min 1, :gen/max 1}]]
   [:description
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Provides a description of the document.\n</pre>\n\n<code>string description = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The description."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nIdentifier. Contains the resource name of the document.\nFormat: `documents/{uri_without_scheme}`\nExample: `documents/docs.cloud.google.com/storage/docs/creating-buckets`\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IDENTIFIER];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nIdentifier. Contains the resource name of the document.\nFormat: `documents/{uri_without_scheme}`\nExample: `documents/docs.cloud.google.com/storage/docs/creating-buckets`\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = IDENTIFIER];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:title
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Provides the title of the document.\n</pre>\n\n<code>string title = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The title."}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Represents the timestamp when the content or metadata of the\ndocument was last updated.\n</pre>\n\n<code>.google.protobuf.Timestamp update_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The updateTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:uri
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Provides the URI of the content, such as\n`https://docs.cloud.google.com/storage/docs/creating-buckets`.\n</pre>\n\n<code>string uri = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The uri."}
    [:string {:min 1, :gen/max 1}]]
   [:view
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Specifies the\n[DocumentView][google.developers.knowledge.v1.DocumentView] of the\ndocument.\n</pre>\n\n<code>\n.google.developers.knowledge.v1.DocumentView view = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The view."}
    [:enum {:closed true} "DOCUMENT_VIEW_UNSPECIFIED" "DOCUMENT_VIEW_BASIC"
     "DOCUMENT_VIEW_FULL" "DOCUMENT_VIEW_CONTENT"]]])

(global/include-registry! "gcp.developer-knowledge.v1.Document"
                          {:gcp.developer-knowledge.v1/Document schema})