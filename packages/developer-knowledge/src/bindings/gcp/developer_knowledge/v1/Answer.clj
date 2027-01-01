;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.developer-knowledge.v1.Answer
  {:doc
     "<pre>\nAn answer to a query.\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.Answer}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.developers.knowledge.v1.Answer"
   :gcp.dev/certification
     {:base-seed 1798637255300
      :manifest "048ee4b0-fd83-5119-bc12-9fa0ae8c6ef5"
      :passed-stages
        {:smoke 1798637255300 :standard 1798637255301 :stress 1798637255302}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:35.322703386Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get int let
                   mapv not= seq some->> some? when])
  (:require [gcp.developer-knowledge.v1.DocumentChunk :as DocumentChunk]
            [gcp.global :as global])
  (:import [com.google.developers.knowledge.v1 Answer Answer$AnswerCitation
            Answer$AnswerCitation$Builder Answer$AnswerReference
            Answer$AnswerReference$Builder Answer$AnswerReference$ContentCase
            Answer$Builder Answer$CitationSource Answer$CitationSource$Builder
            Answer$DocumentReference Answer$DocumentReference$Builder]))

(declare from-edn
         to-edn
         AnswerCitation-from-edn
         AnswerCitation-to-edn
         CitationSource-from-edn
         CitationSource-to-edn
         AnswerReference$ContentCase-from-edn
         AnswerReference$ContentCase-to-edn
         AnswerReference-from-edn
         AnswerReference-to-edn
         DocumentReference-from-edn
         DocumentReference-to-edn)

(defn ^Answer$AnswerCitation AnswerCitation-from-edn
  [arg]
  (let [builder (Answer$AnswerCitation/newBuilder)]
    (when (some? (get arg :endIndex))
      (.setEndIndex builder (int (get arg :endIndex))))
    (when (seq (get arg :sources))
      (.addAllSources builder
                      (mapv CitationSource-from-edn (get arg :sources))))
    (when (some? (get arg :startIndex))
      (.setStartIndex builder (int (get arg :startIndex))))
    (.build builder)))

(defn AnswerCitation-to-edn
  [^Answer$AnswerCitation arg]
  (when arg
    (cond-> {}
      (.getEndIndex arg) (assoc :endIndex (.getEndIndex arg))
      (seq (.getSourcesList arg))
        (assoc :sources (mapv CitationSource-to-edn (.getSourcesList arg)))
      (.getStartIndex arg) (assoc :startIndex (.getStartIndex arg)))))

(def AnswerCitation-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nCitation info for a segment.\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.Answer.AnswerCitation}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.developer-knowledge.v1/Answer.AnswerCitation}
   [:endIndex
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Indicates the end of the segment, measured in bytes (UTF-8\nunicode), exclusive. If there are multi-byte characters, such as\nnon-ASCII characters, the index measurement is longer than the string\nlength.\n</pre>\n\n<code>int32 end_index = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The endIndex."}
    :i32]
   [:sources
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Contains citation sources for the attributed segment.\n</pre>\n\n<code>\nrepeated .google.developers.knowledge.v1.Answer.CitationSource sources = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.developer-knowledge.v1/Answer.CitationSource]]]
   [:startIndex
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Indicates the start of the segment, measured in bytes (UTF-8\nunicode), inclusive. If there are multi-byte characters, such as\nnon-ASCII characters, the index measurement is longer than the string\nlength.\n</pre>\n\n<code>int32 start_index = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The startIndex."}
    :i32]])

(defn ^Answer$CitationSource CitationSource-from-edn
  [arg]
  (let [builder (Answer$CitationSource/newBuilder)]
    (when (some? (get arg :referenceIndex))
      (.setReferenceIndex builder (int (get arg :referenceIndex))))
    (.build builder)))

(defn CitationSource-to-edn
  [^Answer$CitationSource arg]
  (when arg
    (cond-> {}
      (.getReferenceIndex arg) (assoc :referenceIndex
                                 (.getReferenceIndex arg)))))

(def CitationSource-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nCitation source.\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.Answer.CitationSource}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.developer-knowledge.v1/Answer.CitationSource}
   [:referenceIndex
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Contains the index of the\n[Answer.AnswerReference][google.developers.knowledge.v1.Answer.AnswerReference]\nin the `references` repeated field.\n</pre>\n\n<code>int32 reference_index = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The referenceIndex."}
    :i32]])

(def AnswerReference$ContentCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.developer-knowledge.v1/Answer.AnswerReference.ContentCase}
   "DOCUMENT_REFERENCE" "CONTENT_NOT_SET"])

(defn ^Answer$AnswerReference AnswerReference-from-edn
  [arg]
  (let [builder (Answer$AnswerReference/newBuilder)]
    (cond (contains? arg :documentReference) (.setDocumentReference
                                               builder
                                               (DocumentReference-from-edn
                                                 (get arg :documentReference))))
    (.build builder)))

(defn AnswerReference-to-edn
  [^Answer$AnswerReference arg]
  (when arg
    (let [res (cond-> {})
          res (case (.name (.getContentCase arg))
                "DOCUMENT_REFERENCE" (assoc res
                                       :documentReference
                                         (DocumentReference-to-edn
                                           (.getDocumentReference arg)))
                res)]
      res)))

(def AnswerReference-schema
  [:and
   {:closed true,
    :doc
      "<pre>\nRepresents a reference to a source.\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.Answer.AnswerReference}",
    :gcp/category :nested/union-protobuf-oneof,
    :gcp/key :gcp.developer-knowledge.v1/Answer.AnswerReference}
   [:map {:closed true}
    [:documentReference
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The reference document.\n</pre>\n\n<code>\n.google.developers.knowledge.v1.Answer.DocumentReference document_reference = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The documentReference."}
     [:ref :gcp.developer-knowledge.v1/Answer.DocumentReference]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:documentReference}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:documentReference})) 1)))]])

(defn ^Answer$DocumentReference DocumentReference-from-edn
  [arg]
  (let [builder (Answer$DocumentReference/newBuilder)]
    (when (some? (get arg :documentChunk))
      (.setDocumentChunk builder
                         (DocumentChunk/from-edn (get arg :documentChunk))))
    (.build builder)))

(defn DocumentReference-to-edn
  [^Answer$DocumentReference arg]
  (when arg
    (cond-> {}
      (.hasDocumentChunk arg)
        (assoc :documentChunk (DocumentChunk/to-edn (.getDocumentChunk arg))))))

(def DocumentReference-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents a reference to a document.\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.Answer.DocumentReference}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.developer-knowledge.v1/Answer.DocumentReference}
   [:documentChunk
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Contains the document chunk. The `document_chunk.id` field\nis not set and will be empty.\n</pre>\n\n<code>\n.google.developers.knowledge.v1.DocumentChunk document_chunk = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The documentChunk."}
    :gcp.developer-knowledge.v1/DocumentChunk]])

(defn ^Answer from-edn
  [arg]
  (global/strict! :gcp.developer-knowledge.v1/Answer arg :from-edn)
  (let [builder (Answer/newBuilder)]
    (when (some? (get arg :answerText))
      (.setAnswerText builder (get arg :answerText)))
    (when (seq (get arg :citations))
      (.addAllCitations builder
                        (mapv AnswerCitation-from-edn (get arg :citations))))
    (when (seq (get arg :references))
      (.addAllReferences builder
                         (mapv AnswerReference-from-edn (get arg :references))))
    (.build builder)))

(defn to-edn
  [^Answer arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getAnswerText arg)
                         (not= ""))
                  (assoc :answerText (.getAnswerText arg))
                (seq (.getCitationsList arg)) (assoc :citations
                                                (mapv AnswerCitation-to-edn
                                                  (.getCitationsList arg)))
                (seq (.getReferencesList arg)) (assoc :references
                                                 (mapv AnswerReference-to-edn
                                                   (.getReferencesList arg))))]
      (global/strict! :gcp.developer-knowledge.v1/Answer res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nAn answer to a query.\n</pre>\n\nProtobuf type {@code google.developers.knowledge.v1.Answer}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.developer-knowledge.v1/Answer}
   [:answerText
    {:optional true,
     :getter-doc
       "<pre>\nContains the text of the answer.\n</pre>\n\n<code>string answer_text = 1;</code>\n\n@return The answerText.",
     :setter-doc
       "<pre>\nContains the text of the answer.\n</pre>\n\n<code>string answer_text = 1;</code>\n\n@param value The answerText to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:citations
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Contains citations for the answer.\n</pre>\n\n<code>\nrepeated .google.developers.knowledge.v1.Answer.AnswerCitation citations = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.developer-knowledge.v1/Answer.AnswerCitation]]]
   [:references
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Contains references for the answer.\n</pre>\n\n<code>\nrepeated .google.developers.knowledge.v1.Answer.AnswerReference references = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.developer-knowledge.v1/Answer.AnswerReference]]]])

(global/include-registry!
  "gcp.developer-knowledge.v1.Answer"
  {:gcp.developer-knowledge.v1/Answer schema,
   :gcp.developer-knowledge.v1/Answer.AnswerCitation AnswerCitation-schema,
   :gcp.developer-knowledge.v1/Answer.AnswerReference AnswerReference-schema,
   :gcp.developer-knowledge.v1/Answer.AnswerReference.ContentCase
     AnswerReference$ContentCase-schema,
   :gcp.developer-knowledge.v1/Answer.CitationSource CitationSource-schema,
   :gcp.developer-knowledge.v1/Answer.DocumentReference
     DocumentReference-schema})