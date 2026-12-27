;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ChunkingConfig
  {:doc "Parameters for telling the service how to chunk the file."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.ChunkingConfig"
   :gcp.dev/certification
     {:base-seed 1798405891349
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405891349 :standard 1798405891350 :stress 1798405891351}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:11:33.819234101Z"}}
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