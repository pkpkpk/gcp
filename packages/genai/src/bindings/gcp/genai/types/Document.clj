;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Document
  {:doc "A Document is a collection of Chunks."
   :file-git-sha "6c352493d503fb98e7738af3ea88ad7556b19a10"
   :fqcn "com.google.genai.types.Document"
   :gcp.dev/certification
     {:base-seed 1798842868265
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842868265 :standard 1798842868266 :stress 1798842868267}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:28.298371346Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get instance? let long mapv seq
                   some? when])
  (:require [gcp.genai.types.CustomMetadata :as CustomMetadata]
            [gcp.genai.types.DocumentState :as DocumentState]
            [gcp.global :as global])
  (:import [com.google.genai.types Document Document$Builder]))

(declare from-edn to-edn)

(defn ^Document from-edn
  [arg]
  (global/strict! :gcp.genai.types/Document arg :from-edn)
  (let [builder (Document/builder)]
    (when (some? (get arg :createTime))
      (.createTime builder
                   (if (instance? java.time.Instant (get arg :createTime))
                     (get arg :createTime)
                     (.toInstant (get arg :createTime)))))
    (when (seq (get arg :customMetadata))
      (.customMetadata builder
                       (mapv CustomMetadata/from-edn
                         (get arg :customMetadata))))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :sizeBytes))
      (.sizeBytes builder (long (get arg :sizeBytes))))
    (when (some? (get arg :state))
      (.state builder (DocumentState/from-edn (get arg :state))))
    (when (some? (get arg :updateTime))
      (.updateTime builder
                   (if (instance? java.time.Instant (get arg :updateTime))
                     (get arg :updateTime)
                     (.toInstant (get arg :updateTime)))))
    (.build builder)))

(defn to-edn
  [^Document arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.createTime arg)) (assoc :createTime
                                               (when (.isPresent (.createTime
                                                                   arg))
                                                 (.get (.createTime arg))))
              (.isPresent (.customMetadata arg))
                (assoc :customMetadata
                  (when (.isPresent (.customMetadata arg))
                    (mapv CustomMetadata/to-edn (.get (.customMetadata arg)))))
              (.isPresent (.displayName arg)) (assoc :displayName
                                                (when (.isPresent (.displayName
                                                                    arg))
                                                  (.get (.displayName arg))))
              (.isPresent (.mimeType arg)) (assoc :mimeType
                                             (when (.isPresent (.mimeType arg))
                                               (.get (.mimeType arg))))
              (.isPresent (.name arg))
                (assoc :name (when (.isPresent (.name arg)) (.get (.name arg))))
              (.isPresent (.sizeBytes arg))
                (assoc :sizeBytes
                  (when (.isPresent (.sizeBytes arg)) (.get (.sizeBytes arg))))
              (.isPresent (.state arg)) (assoc :state
                                          (when (.isPresent (.state arg))
                                            (DocumentState/to-edn
                                              (.get (.state arg)))))
              (.isPresent (.updateTime arg)) (assoc :updateTime
                                               (when (.isPresent (.updateTime
                                                                   arg))
                                                 (.get (.updateTime arg)))))]
      (global/strict! :gcp.genai.types/Document res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A Document is a collection of Chunks.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Document}
   [:createTime
    {:optional true,
     :doc
       "Setter for createTime.\n\ncreateTime: Output only. The Timestamp of when the `Document` was created."}
    :inst]
   [:customMetadata
    {:optional true,
     :doc
       "Setter for customMetadata.\n\ncustomMetadata: Optional. User provided custom metadata stored as key-value pairs used for\nquerying. A `Document` can have a maximum of 20 `CustomMetadata`."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/CustomMetadata]]
   [:displayName
    {:optional true,
     :doc
       "Setter for displayName.\n\ndisplayName: Optional. The human-readable display name for the `Document`. The display\nname must be no more than 512 characters in length, including spaces. Example: \"Semantic\nRetriever Documentation\"."}
    [:string {:min 1, :gen/max 1}]]
   [:mimeType
    {:optional true,
     :doc
       "Setter for mimeType.\n\nmimeType: Output only. The mime type of the Document."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "Setter for name.\n\nname: Immutable. Identifier. The `Document` resource name. The ID (name excluding the\n\"fileSearchStores/*/documents/\" prefix) can contain up to 40 characters that are\nlowercase alphanumeric or dashes (-). The ID cannot start or end with a dash. If the name is\nempty on create, a unique name will be derived from `display_name` along with a 12 character\nrandom suffix. Example:\n`fileSearchStores/{file_search_store_id}/documents/my-awesome-doc-123a456b789c`"}
    [:string {:min 1, :gen/max 1}]]
   [:sizeBytes
    {:optional true,
     :doc
       "Setter for sizeBytes.\n\nsizeBytes: Output only. The size of raw bytes ingested into the Document."}
    :i64]
   [:state
    {:optional true,
     :doc
       "Setter for state.\n\nstate: Output only. Current state of the `Document`."}
    :gcp.genai.types/DocumentState]
   [:updateTime
    {:optional true,
     :doc
       "Setter for updateTime.\n\nupdateTime: Output only. The Timestamp of when the `Document` was last updated."}
    :inst]])

(global/include-registry! "gcp.genai.types.Document"
                          {:gcp.genai.types/Document schema})