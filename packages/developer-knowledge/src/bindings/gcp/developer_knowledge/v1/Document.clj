;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.Document
  {:doc
     "A Document represents a page of documentation in the Developer Knowledge\ncorpus, like the page at\nhttps://docs.cloud.google.com/storage/docs/creating-buckets.\n\nProtobuf type `google.developers.knowledge.v1.Document`"
   :file-git-sha "75cb0a83529ce06f472f7e12eef70865422069a8"
   :fqcn "com.google.developers.knowledge.v1.Document"
   :gcp.dev/certification
     {:base-seed 1798842835683
      :manifest "048ee4b0-fd83-5119-bc12-9fa0ae8c6ef5"
      :passed-stages
        {:smoke 1798842835683 :standard 1798842835684 :stress 1798842835685}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:55.691707055Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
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
  (when arg
    (let [res (cond-> {}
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
                                       (protobuf/Timestamp-to-edn
                                         (.getUpdateTime arg)))
                (some->> (.getUri arg)
                         (not= ""))
                  (assoc :uri (.getUri arg))
                (.getView arg) (assoc :view (.name (.getView arg))))]
      (global/strict! :gcp.developer-knowledge.v1/Document res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A Document represents a page of documentation in the Developer Knowledge\ncorpus, like the page at\nhttps://docs.cloud.google.com/storage/docs/creating-buckets.\n\nProtobuf type `google.developers.knowledge.v1.Document`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.developer-knowledge.v1/Document}
   [:content
    {:optional true,
     :read-only true,
     :doc
       "Output only. Contains the full content of the document in Markdown format.\n\n`string content = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:contentLengthBytes
    {:optional true,
     :read-only true,
     :doc
       "Output only. The length of the `content` field in bytes.\n\n`int32 content_length_bytes = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i32]
   [:dataSource
    {:optional true,
     :read-only true,
     :doc
       "Output only. Specifies the data source of the document.\nExample data source: `firebase.google.com`\n\n`string data_source = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:description
    {:optional true,
     :read-only true,
     :doc
       "Output only. Provides a description of the document.\n\n`string description = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "Identifier. Contains the resource name of the document.\nFormat: `documents/{uri_without_scheme}`\nExample: `documents/docs.cloud.google.com/storage/docs/creating-buckets`\n\n`string name = 1 [(.google.api.field_behavior) = IDENTIFIER];`"}
    [:string {:min 1, :gen/max 1}]]
   [:title
    {:optional true,
     :read-only true,
     :doc
       "Output only. Provides the title of the document.\n\n`string title = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. Represents the timestamp when the content or metadata of the\ndocument was last updated.\n\n`.google.protobuf.Timestamp update_time = 7 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:uri
    {:optional true,
     :read-only true,
     :doc
       "Output only. Provides the URI of the content, such as\n`https://docs.cloud.google.com/storage/docs/creating-buckets`.\n\n`string uri = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:view
    {:optional true,
     :read-only true,
     :doc
       "Output only. Specifies the\n[DocumentView][google.developers.knowledge.v1.DocumentView] of the\ndocument.\n\n`.google.developers.knowledge.v1.DocumentView view = 8 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:enum {:closed true} "DOCUMENT_VIEW_UNSPECIFIED" "DOCUMENT_VIEW_BASIC"
     "DOCUMENT_VIEW_FULL" "DOCUMENT_VIEW_CONTENT"]]])

(global/include-registry! "gcp.developer-knowledge.v1.Document"
                          {:gcp.developer-knowledge.v1/Document schema})