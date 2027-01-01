;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImportFileConfig
  {:doc "Optional parameters for importing a file."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.ImportFileConfig"
   :gcp.dev/certification
     {:base-seed 1798637229822
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637229822 :standard 1798637229823 :stress 1798637229824}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:09.852204826Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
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
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg))))))]
      (global/strict! :gcp.genai.types/ImportFileConfig res :to-edn)
      res)))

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