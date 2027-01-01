;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ChunkingConfig
  {:doc "Parameters for telling the service how to chunk the file."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.ChunkingConfig"
   :gcp.dev/certification
     {:base-seed 1798637229709
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637229709 :standard 1798637229710 :stress 1798637229711}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:09.712566579Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.whiteSpaceConfig arg))
                  (assoc :whiteSpaceConfig
                    (when (.isPresent (.whiteSpaceConfig arg))
                      (WhiteSpaceConfig/to-edn (.get (.whiteSpaceConfig
                                                       arg))))))]
      (global/strict! :gcp.genai.types/ChunkingConfig res :to-edn)
      res)))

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