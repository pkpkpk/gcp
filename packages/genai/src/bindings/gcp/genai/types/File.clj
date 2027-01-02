;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.File
  {:doc "A file uploaded to the API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.File"
   :gcp.dev/certification
     {:base-seed 1798842849561
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842849561 :standard 1798842849562 :stress 1798842849563}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:09.584835863Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get instance? let long seq
                   simple-keyword? some? when])
  (:require [gcp.genai.types.FileSource :as FileSource]
            [gcp.genai.types.FileState :as FileState]
            [gcp.genai.types.FileStatus :as FileStatus]
            [gcp.global :as global])
  (:import [com.google.genai.types File File$Builder]))

(declare from-edn to-edn)

(defn ^File from-edn
  [arg]
  (global/strict! :gcp.genai.types/File arg :from-edn)
  (let [builder (File/builder)]
    (when (some? (get arg :createTime))
      (.createTime builder
                   (if (instance? java.time.Instant (get arg :createTime))
                     (get arg :createTime)
                     (.toInstant (get arg :createTime)))))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :downloadUri))
      (.downloadUri builder (get arg :downloadUri)))
    (when (some? (get arg :error))
      (.error builder (FileStatus/from-edn (get arg :error))))
    (when (some? (get arg :expirationTime))
      (.expirationTime builder
                       (if (instance? java.time.Instant
                                      (get arg :expirationTime))
                         (get arg :expirationTime)
                         (.toInstant (get arg :expirationTime)))))
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :sha256Hash))
      (.sha256Hash builder (get arg :sha256Hash)))
    (when (some? (get arg :sizeBytes))
      (.sizeBytes builder (long (get arg :sizeBytes))))
    (when (some? (get arg :source))
      (.source builder (FileSource/from-edn (get arg :source))))
    (when (some? (get arg :state))
      (.state builder (FileState/from-edn (get arg :state))))
    (when (some? (get arg :updateTime))
      (.updateTime builder
                   (if (instance? java.time.Instant (get arg :updateTime))
                     (get arg :updateTime)
                     (.toInstant (get arg :updateTime)))))
    (when (some? (get arg :uri)) (.uri builder (get arg :uri)))
    (when (seq (get arg :videoMetadata))
      (.videoMetadata builder (global/stringify-keys (get arg :videoMetadata))))
    (.build builder)))

(defn to-edn
  [^File arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.createTime arg)) (assoc :createTime
                                               (when (.isPresent (.createTime
                                                                   arg))
                                                 (.get (.createTime arg))))
              (.isPresent (.displayName arg)) (assoc :displayName
                                                (when (.isPresent (.displayName
                                                                    arg))
                                                  (.get (.displayName arg))))
              (.isPresent (.downloadUri arg)) (assoc :downloadUri
                                                (when (.isPresent (.downloadUri
                                                                    arg))
                                                  (.get (.downloadUri arg))))
              (.isPresent (.error arg)) (assoc :error
                                          (when (.isPresent (.error arg))
                                            (FileStatus/to-edn (.get (.error
                                                                       arg)))))
              (.isPresent (.expirationTime arg))
                (assoc :expirationTime
                  (when (.isPresent (.expirationTime arg))
                    (.get (.expirationTime arg))))
              (.isPresent (.mimeType arg)) (assoc :mimeType
                                             (when (.isPresent (.mimeType arg))
                                               (.get (.mimeType arg))))
              (.isPresent (.name arg))
                (assoc :name (when (.isPresent (.name arg)) (.get (.name arg))))
              (.isPresent (.sha256Hash arg)) (assoc :sha256Hash
                                               (when (.isPresent (.sha256Hash
                                                                   arg))
                                                 (.get (.sha256Hash arg))))
              (.isPresent (.sizeBytes arg))
                (assoc :sizeBytes
                  (when (.isPresent (.sizeBytes arg)) (.get (.sizeBytes arg))))
              (.isPresent (.source arg)) (assoc :source
                                           (when (.isPresent (.source arg))
                                             (FileSource/to-edn (.get (.source
                                                                        arg)))))
              (.isPresent (.state arg)) (assoc :state
                                          (when (.isPresent (.state arg))
                                            (FileState/to-edn (.get (.state
                                                                      arg)))))
              (.isPresent (.updateTime arg)) (assoc :updateTime
                                               (when (.isPresent (.updateTime
                                                                   arg))
                                                 (.get (.updateTime arg))))
              (.isPresent (.uri arg))
                (assoc :uri (when (.isPresent (.uri arg)) (.get (.uri arg))))
              (.isPresent (.videoMetadata arg))
                (assoc :videoMetadata
                  (when (.isPresent (.videoMetadata arg))
                    (global/keywordize-keys (.get (.videoMetadata arg))))))]
      (global/strict! :gcp.genai.types/File res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A file uploaded to the API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/File}
   [:createTime
    {:optional true,
     :doc
       "Setter for createTime.\n\ncreateTime: Output only. The timestamp of when the `File` was created."}
    :inst]
   [:displayName
    {:optional true,
     :doc
       "Setter for displayName.\n\ndisplayName: Optional. The human-readable display name for the `File`. The display name\nmust be no more than 512 characters in length, including spaces. Example: 'Welcome Image'"}
    [:string {:min 1, :gen/max 1}]]
   [:downloadUri
    {:optional true,
     :doc
       "Setter for downloadUri.\n\ndownloadUri: Output only. The URI of the `File`, only set for downloadable (generated)\nfiles."}
    [:string {:min 1, :gen/max 1}]]
   [:error
    {:optional true,
     :doc
       "Setter for error.\n\nerror: Output only. Error status if File processing failed."}
    :gcp.genai.types/FileStatus]
   [:expirationTime
    {:optional true,
     :doc
       "Setter for expirationTime.\n\nexpirationTime: Output only. The timestamp of when the `File` will be deleted. Only set if\nthe `File` is scheduled to expire."}
    :inst]
   [:mimeType
    {:optional true,
     :doc
       "Setter for mimeType.\n\nmimeType: Output only. MIME type of the file."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "Setter for name.\n\nname: The `File` resource name. The ID (name excluding the \"files/\" prefix) can contain up\nto 40 characters that are lowercase alphanumeric or dashes (-). The ID cannot start or end\nwith a dash. If the name is empty on create, a unique name will be generated. Example:\n`files/123-456`"}
    [:string {:min 1, :gen/max 1}]]
   [:sha256Hash
    {:optional true,
     :doc
       "Setter for sha256Hash.\n\nsha256Hash: Output only. SHA-256 hash of the uploaded bytes. The hash value is encoded in\nbase64 format."}
    [:string {:min 1, :gen/max 1}]]
   [:sizeBytes
    {:optional true,
     :doc
       "Setter for sizeBytes.\n\nsizeBytes: Output only. Size of the file in bytes."}
    :i64]
   [:source
    {:optional true,
     :doc
       "Setter for source.\n\nsource: Output only. The source of the `File`."}
    :gcp.genai.types/FileSource]
   [:state
    {:optional true,
     :doc
       "Setter for state.\n\nstate: Output only. Processing state of the File."}
    :gcp.genai.types/FileState]
   [:updateTime
    {:optional true,
     :doc
       "Setter for updateTime.\n\nupdateTime: Output only. The timestamp of when the `File` was last updated."}
    :inst]
   [:uri
    {:optional true,
     :doc "Setter for uri.\n\nuri: Output only. The URI of the `File`."}
    [:string {:min 1, :gen/max 1}]]
   [:videoMetadata
    {:optional true,
     :doc
       "Setter for videoMetadata.\n\nvideoMetadata: Output only. Metadata for a video."}
    [:map-of [:or simple-keyword? [:string {:min 1}]] :any]]])

(global/include-registry! "gcp.genai.types.File" {:gcp.genai.types/File schema})