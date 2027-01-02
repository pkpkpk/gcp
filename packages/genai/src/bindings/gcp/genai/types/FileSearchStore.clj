;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.FileSearchStore
  {:doc "A collection of Documents."
   :file-git-sha "d4b0867de323902cad5e8c7e4085a937f6c4aa25"
   :fqcn "com.google.genai.types.FileSearchStore"
   :gcp.dev/certification
     {:base-seed 1798842868564
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842868564 :standard 1798842868565 :stress 1798842868566}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:28.572164980Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get instance? let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.types FileSearchStore FileSearchStore$Builder]))

(declare from-edn to-edn)

(defn ^FileSearchStore from-edn
  [arg]
  (global/strict! :gcp.genai.types/FileSearchStore arg :from-edn)
  (let [builder (FileSearchStore/builder)]
    (when (some? (get arg :activeDocumentsCount))
      (.activeDocumentsCount builder (long (get arg :activeDocumentsCount))))
    (when (some? (get arg :createTime))
      (.createTime builder
                   (if (instance? java.time.Instant (get arg :createTime))
                     (get arg :createTime)
                     (.toInstant (get arg :createTime)))))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :embeddingModel))
      (.embeddingModel builder (get arg :embeddingModel)))
    (when (some? (get arg :failedDocumentsCount))
      (.failedDocumentsCount builder (long (get arg :failedDocumentsCount))))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :pendingDocumentsCount))
      (.pendingDocumentsCount builder (long (get arg :pendingDocumentsCount))))
    (when (some? (get arg :sizeBytes))
      (.sizeBytes builder (long (get arg :sizeBytes))))
    (when (some? (get arg :updateTime))
      (.updateTime builder
                   (if (instance? java.time.Instant (get arg :updateTime))
                     (get arg :updateTime)
                     (.toInstant (get arg :updateTime)))))
    (.build builder)))

(defn to-edn
  [^FileSearchStore arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.activeDocumentsCount arg))
                (assoc :activeDocumentsCount
                  (when (.isPresent (.activeDocumentsCount arg))
                    (.get (.activeDocumentsCount arg))))
              (.isPresent (.createTime arg)) (assoc :createTime
                                               (when (.isPresent (.createTime
                                                                   arg))
                                                 (.get (.createTime arg))))
              (.isPresent (.displayName arg)) (assoc :displayName
                                                (when (.isPresent (.displayName
                                                                    arg))
                                                  (.get (.displayName arg))))
              (.isPresent (.embeddingModel arg))
                (assoc :embeddingModel
                  (when (.isPresent (.embeddingModel arg))
                    (.get (.embeddingModel arg))))
              (.isPresent (.failedDocumentsCount arg))
                (assoc :failedDocumentsCount
                  (when (.isPresent (.failedDocumentsCount arg))
                    (.get (.failedDocumentsCount arg))))
              (.isPresent (.name arg))
                (assoc :name (when (.isPresent (.name arg)) (.get (.name arg))))
              (.isPresent (.pendingDocumentsCount arg))
                (assoc :pendingDocumentsCount
                  (when (.isPresent (.pendingDocumentsCount arg))
                    (.get (.pendingDocumentsCount arg))))
              (.isPresent (.sizeBytes arg))
                (assoc :sizeBytes
                  (when (.isPresent (.sizeBytes arg)) (.get (.sizeBytes arg))))
              (.isPresent (.updateTime arg)) (assoc :updateTime
                                               (when (.isPresent (.updateTime
                                                                   arg))
                                                 (.get (.updateTime arg)))))]
      (global/strict! :gcp.genai.types/FileSearchStore res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A collection of Documents.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/FileSearchStore}
   [:activeDocumentsCount
    {:optional true,
     :doc
       "Setter for activeDocumentsCount.\n\nactiveDocumentsCount: Output only. The number of documents in the `FileSearchStore` that\nare active and ready for retrieval."}
    :i64]
   [:createTime
    {:optional true,
     :doc
       "Setter for createTime.\n\ncreateTime: Output only. The Timestamp of when the `FileSearchStore` was created."}
    :inst]
   [:displayName
    {:optional true,
     :doc
       "Setter for displayName.\n\ndisplayName: Optional. The human-readable display name for the `FileSearchStore`. The\ndisplay name must be no more than 512 characters in length, including spaces. Example: \"Docs\non Semantic Retriever\"."}
    [:string {:min 1, :gen/max 1}]]
   [:embeddingModel
    {:optional true,
     :doc
       "Setter for embeddingModel.\n\nembeddingModel: The embedding model used by the FileSearchStore."}
    [:string {:min 1, :gen/max 1}]]
   [:failedDocumentsCount
    {:optional true,
     :doc
       "Setter for failedDocumentsCount.\n\nfailedDocumentsCount: Output only. The number of documents in the `FileSearchStore` that\nhave failed processing."}
    :i64]
   [:name
    {:optional true,
     :doc
       "Setter for name.\n\nname: Output only. Immutable. Identifier. The `FileSearchStore` resource name. It is an ID\n(name excluding the \"fileSearchStores/\" prefix) that can contain up to 40 characters that are\nlowercase alphanumeric or dashes (-). It is output only. The unique name will be derived from\n`display_name` along with a 12 character random suffix. Example:\n`fileSearchStores/my-awesome-file-search-store-123a456b789c` If `display_name` is not\nprovided, the name will be randomly generated."}
    [:string {:min 1, :gen/max 1}]]
   [:pendingDocumentsCount
    {:optional true,
     :doc
       "Setter for pendingDocumentsCount.\n\npendingDocumentsCount: Output only. The number of documents in the `FileSearchStore` that\nare being processed."}
    :i64]
   [:sizeBytes
    {:optional true,
     :doc
       "Setter for sizeBytes.\n\nsizeBytes: Output only. The size of raw bytes ingested into the `FileSearchStore`. This is\nthe total size of all the documents in the `FileSearchStore`."}
    :i64]
   [:updateTime
    {:optional true,
     :doc
       "Setter for updateTime.\n\nupdateTime: Output only. The Timestamp of when the `FileSearchStore` was last updated."}
    :inst]])

(global/include-registry! "gcp.genai.types.FileSearchStore"
                          {:gcp.genai.types/FileSearchStore schema})