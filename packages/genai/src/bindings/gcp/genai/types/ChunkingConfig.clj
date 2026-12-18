;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ChunkingConfig
  {:doc "Parameters for telling the service how to chunk the file."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.ChunkingConfig"
   :gcp.dev/certification
     {:base-seed 1797599972151
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599972151 :standard 1797599972152 :stress 1797599972153}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:19:33.085127474Z"}}
  (:require [gcp.genai.types.WhiteSpaceConfig :as WhiteSpaceConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types ChunkingConfig ChunkingConfig$Builder]))

(declare from-edn to-edn)

(defn ^ChunkingConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/ChunkingConfig arg :from-edn)
  (let [builder (ChunkingConfig/builder)]
    (when (some? (get arg :whiteSpaceConfig))
      (.whiteSpaceConfig builder
                         (WhiteSpaceConfig/from-edn (get arg
                                                         :whiteSpaceConfig))))
    (.build builder)))

(defn to-edn
  [^ChunkingConfig arg]
  {:post [(global/strict! :gcp.genai.types/ChunkingConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.whiteSpaceConfig arg))
        (assoc :whiteSpaceConfig
          (when (.isPresent (.whiteSpaceConfig arg))
            (WhiteSpaceConfig/to-edn (.get (.whiteSpaceConfig arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Parameters for telling the service how to chunk the file.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ChunkingConfig}
   [:whiteSpaceConfig
    {:optional true,
     :getter-doc "White space chunking configuration.",
     :setter-doc
       "Setter for whiteSpaceConfig.\n\n<p>whiteSpaceConfig: White space chunking configuration."}
    :gcp.genai.types/WhiteSpaceConfig]])

(global/include-registry! "gcp.genai.types.ChunkingConfig"
                          {:gcp.genai.types/ChunkingConfig schema})