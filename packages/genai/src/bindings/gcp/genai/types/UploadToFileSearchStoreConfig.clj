;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.UploadToFileSearchStoreConfig
  {:doc "Optional parameters for uploading a file to a FileSearchStore."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.UploadToFileSearchStoreConfig"
   :gcp.dev/certification
     {:base-seed 1798637247075
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637247075 :standard 1798637247076 :stress 1798637247077}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:27.108551695Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.genai.types.ChunkingConfig :as ChunkingConfig]
            [gcp.genai.types.CustomMetadata :as CustomMetadata]
            [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types UploadToFileSearchStoreConfig
            UploadToFileSearchStoreConfig$Builder]))

(declare from-edn to-edn)

(defn ^UploadToFileSearchStoreConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/UploadToFileSearchStoreConfig arg :from-edn)
  (let [builder (UploadToFileSearchStoreConfig/builder)]
    (when (some? (get arg :chunkingConfig))
      (.chunkingConfig builder
                       (ChunkingConfig/from-edn (get arg :chunkingConfig))))
    (when (seq (get arg :customMetadata))
      (.customMetadata builder
                       (mapv CustomMetadata/from-edn
                         (get arg :customMetadata))))
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (when (some? (get arg :shouldReturnHttpResponse))
      (.shouldReturnHttpResponse builder (get arg :shouldReturnHttpResponse)))
    (.build builder)))

(defn to-edn
  [^UploadToFileSearchStoreConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.chunkingConfig arg))
                  (assoc :chunkingConfig
                    (when (.isPresent (.chunkingConfig arg))
                      (ChunkingConfig/to-edn (.get (.chunkingConfig arg)))))
                (.isPresent (.customMetadata arg))
                  (assoc :customMetadata
                    (when (.isPresent (.customMetadata arg))
                      (mapv CustomMetadata/to-edn
                        (.get (.customMetadata arg)))))
                (.isPresent (.displayName arg)) (assoc :displayName
                                                  (when (.isPresent
                                                          (.displayName arg))
                                                    (.get (.displayName arg))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg)))))
                (.isPresent (.mimeType arg))
                  (assoc :mimeType
                    (when (.isPresent (.mimeType arg)) (.get (.mimeType arg))))
                (.isPresent (.shouldReturnHttpResponse arg))
                  (assoc :shouldReturnHttpResponse
                    (when (.isPresent (.shouldReturnHttpResponse arg))
                      (.get (.shouldReturnHttpResponse arg)))))]
      (global/strict! :gcp.genai.types/UploadToFileSearchStoreConfig
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters for uploading a file to a FileSearchStore.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/UploadToFileSearchStoreConfig}
   [:chunkingConfig
    {:optional true,
     :getter-doc "Config for telling the service how to chunk the file.",
     :setter-doc
       "Setter for chunkingConfig.\n\n<p>chunkingConfig: Config for telling the service how to chunk the file."}
    :gcp.genai.types/ChunkingConfig]
   [:customMetadata
    {:optional true,
     :getter-doc
       "User provided custom metadata stored as key-value pairs used for querying.",
     :setter-doc
       "Setter for customMetadata.\n\n<p>customMetadata: User provided custom metadata stored as key-value pairs used for querying."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/CustomMetadata]]
   [:displayName
    {:optional true,
     :getter-doc "Display name of the created document.",
     :setter-doc
       "Setter for displayName.\n\n<p>displayName: Display name of the created document."}
    [:string {:min 1, :gen/max 1}]]
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:mimeType
    {:optional true,
     :getter-doc
       "MIME type of the file to be uploaded. If not provided, it will be inferred from the file\nextension.",
     :setter-doc
       "Setter for mimeType.\n\n<p>mimeType: MIME type of the file to be uploaded. If not provided, it will be inferred from\nthe file extension."}
    [:string {:min 1, :gen/max 1}]]
   [:shouldReturnHttpResponse
    {:optional true,
     :getter-doc
       "If true, the raw HTTP response will be returned in the 'sdk_http_response' field.",
     :setter-doc
       "Setter for shouldReturnHttpResponse.\n\n<p>shouldReturnHttpResponse: If true, the raw HTTP response will be returned in the\n'sdk_http_response' field."}
    :boolean]])

(global/include-registry! "gcp.genai.types.UploadToFileSearchStoreConfig"
                          {:gcp.genai.types/UploadToFileSearchStoreConfig
                             schema})