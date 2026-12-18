;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImportFileConfig
  {:doc "Optional parameters for importing a file."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ImportFileConfig"
   :gcp.dev/certification
     {:base-seed 1797534514522
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534514522 :standard 1797534514523 :stress 1797534514524}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:08:35.683723248Z"}}
  (:require [gcp.genai.types.ChunkingConfig :as ChunkingConfig]
            [gcp.genai.types.CustomMetadata :as CustomMetadata]
            [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types ImportFileConfig ImportFileConfig$Builder]))

(declare from-edn to-edn)

(defn ^ImportFileConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImportFileConfig arg :from-edn)
  (let [builder (ImportFileConfig/builder)]
    (when (some? (get arg :chunkingConfig))
      (.chunkingConfig builder
                       (ChunkingConfig/from-edn (get arg :chunkingConfig))))
    (when (seq (get arg :customMetadata))
      (.customMetadata builder
                       (mapv CustomMetadata/from-edn
                         (get arg :customMetadata))))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (.build builder)))

(defn to-edn
  [^ImportFileConfig arg]
  {:post [(global/strict! :gcp.genai.types/ImportFileConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.chunkingConfig arg))
        (assoc :chunkingConfig
          (when (.isPresent (.chunkingConfig arg))
            (ChunkingConfig/to-edn (.get (.chunkingConfig arg)))))
      (.isPresent (.customMetadata arg))
        (assoc :customMetadata
          (when (.isPresent (.customMetadata arg))
            (mapv CustomMetadata/to-edn (.get (.customMetadata arg)))))
      (.isPresent (.httpOptions arg)) (assoc :httpOptions
                                        (when (.isPresent (.httpOptions arg))
                                          (HttpOptions/to-edn
                                            (.get (.httpOptions arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters for importing a file.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ImportFileConfig}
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
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]])

(global/include-registry! "gcp.genai.types.ImportFileConfig"
                          {:gcp.genai.types/ImportFileConfig schema})